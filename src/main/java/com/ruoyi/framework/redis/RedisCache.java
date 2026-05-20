package com.ruoyi.framework.redis;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.BoundSetOperations;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Component;

/**
 * Redis helper with a local in-memory fallback for dev environments
 * where Redis is not running yet.
 *
 * @author ruoyi
 **/
@SuppressWarnings(value = { "unchecked", "rawtypes" })
@Component
public class RedisCache
{
    private static final Logger log = LoggerFactory.getLogger(RedisCache.class);

    private static final long NEVER_EXPIRE = -1L;

    private final Map<String, LocalCacheEntry> localCache = new ConcurrentHashMap<>();

    @Autowired
    public RedisTemplate redisTemplate;

    public <T> void setCacheObject(final String key, final T value)
    {
        try
        {
            redisTemplate.opsForValue().set(key, value);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            localCache.put(key, new LocalCacheEntry(value, NEVER_EXPIRE));
        }
    }

    public <T> void setCacheObject(final String key, final T value, final Integer timeout, final TimeUnit timeUnit)
    {
        try
        {
            redisTemplate.opsForValue().set(key, value, timeout, timeUnit);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            localCache.put(key, new LocalCacheEntry(value, expireAt(timeout.longValue(), timeUnit)));
        }
    }

    public boolean expire(final String key, final long timeout)
    {
        return expire(key, timeout, TimeUnit.SECONDS);
    }

    public boolean expire(final String key, final long timeout, final TimeUnit unit)
    {
        try
        {
            return redisTemplate.expire(key, timeout, unit);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            LocalCacheEntry entry = getLocalEntry(key);
            if (entry == null)
            {
                return false;
            }
            entry.expireAt = expireAt(timeout, unit);
            return true;
        }
    }

    public long getExpire(final String key)
    {
        try
        {
            return redisTemplate.getExpire(key);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            LocalCacheEntry entry = getLocalEntry(key);
            if (entry == null)
            {
                return 0L;
            }
            if (entry.expireAt == NEVER_EXPIRE)
            {
                return NEVER_EXPIRE;
            }
            long ttl = entry.expireAt - System.currentTimeMillis();
            return Math.max(ttl / 1000, 0L);
        }
    }

    public Boolean hasKey(String key)
    {
        try
        {
            return redisTemplate.hasKey(key);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            return getLocalEntry(key) != null;
        }
    }

    public <T> T getCacheObject(final String key)
    {
        try
        {
            ValueOperations<String, T> operation = redisTemplate.opsForValue();
            return operation.get(key);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            LocalCacheEntry entry = getLocalEntry(key);
            return entry == null ? null : (T) entry.value;
        }
    }

    public boolean deleteObject(final String key)
    {
        try
        {
            return redisTemplate.delete(key);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            return localCache.remove(key) != null;
        }
    }

    public boolean deleteObject(final Collection collection)
    {
        try
        {
            return redisTemplate.delete(collection) > 0;
        }
        catch (Exception e)
        {
            useLocalFallback(e, "collection");
            boolean removed = false;
            for (Object key : collection)
            {
                removed = localCache.remove(String.valueOf(key)) != null || removed;
            }
            return removed;
        }
    }

    public <T> long setCacheList(final String key, final List<T> dataList)
    {
        try
        {
            Long count = redisTemplate.opsForList().rightPushAll(key, dataList);
            return count == null ? 0 : count;
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            localCache.put(key, new LocalCacheEntry(new ArrayList<>(dataList), NEVER_EXPIRE));
            return dataList.size();
        }
    }

    public <T> List<T> getCacheList(final String key)
    {
        try
        {
            return redisTemplate.opsForList().range(key, 0, -1);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            LocalCacheEntry entry = getLocalEntry(key);
            return entry == null ? Collections.emptyList() : (List<T>) entry.value;
        }
    }

    public <T> BoundSetOperations<String, T> setCacheSet(final String key, final Set<T> dataSet)
    {
        try
        {
            BoundSetOperations<String, T> setOperation = redisTemplate.boundSetOps(key);
            Iterator<T> it = dataSet.iterator();
            while (it.hasNext())
            {
                setOperation.add(it.next());
            }
            return setOperation;
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            localCache.put(key, new LocalCacheEntry(new HashSet<>(dataSet), NEVER_EXPIRE));
            return null;
        }
    }

    public <T> Set<T> getCacheSet(final String key)
    {
        try
        {
            return redisTemplate.opsForSet().members(key);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            LocalCacheEntry entry = getLocalEntry(key);
            return entry == null ? Collections.emptySet() : (Set<T>) entry.value;
        }
    }

    public <T> void setCacheMap(final String key, final Map<String, T> dataMap)
    {
        if (dataMap != null)
        {
            try
            {
                redisTemplate.opsForHash().putAll(key, dataMap);
            }
            catch (Exception e)
            {
                useLocalFallback(e, key);
                localCache.put(key, new LocalCacheEntry(new HashMap<>(dataMap), NEVER_EXPIRE));
            }
        }
    }

    public <T> Map<String, T> getCacheMap(final String key)
    {
        try
        {
            return redisTemplate.opsForHash().entries(key);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            LocalCacheEntry entry = getLocalEntry(key);
            return entry == null ? Collections.emptyMap() : (Map<String, T>) entry.value;
        }
    }

    public <T> void setCacheMapValue(final String key, final String hKey, final T value)
    {
        try
        {
            redisTemplate.opsForHash().put(key, hKey, value);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            ensureLocalMap(key).put(hKey, value);
        }
    }

    public <T> T getCacheMapValue(final String key, final String hKey)
    {
        try
        {
            HashOperations<String, String, T> opsForHash = redisTemplate.opsForHash();
            return opsForHash.get(key, hKey);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            return (T) ensureLocalMap(key).get(hKey);
        }
    }

    public <T> List<T> getMultiCacheMapValue(final String key, final Collection<Object> hKeys)
    {
        try
        {
            return redisTemplate.opsForHash().multiGet(key, hKeys);
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            Map<String, Object> map = ensureLocalMap(key);
            List<T> values = new ArrayList<>();
            for (Object hKey : hKeys)
            {
                values.add((T) map.get(String.valueOf(hKey)));
            }
            return values;
        }
    }

    public boolean deleteCacheMapValue(final String key, final String hKey)
    {
        try
        {
            return redisTemplate.opsForHash().delete(key, hKey) > 0;
        }
        catch (Exception e)
        {
            useLocalFallback(e, key);
            return ensureLocalMap(key).remove(hKey) != null;
        }
    }

    public Collection<String> keys(final String pattern)
    {
        try
        {
            return redisTemplate.keys(pattern);
        }
        catch (Exception e)
        {
            useLocalFallback(e, pattern);
            String prefix = pattern.endsWith("*") ? pattern.substring(0, pattern.length() - 1) : pattern;
            List<String> matched = new ArrayList<>();
            for (String key : localCache.keySet())
            {
                if (getLocalEntry(key) != null && key.startsWith(prefix))
                {
                    matched.add(key);
                }
            }
            return matched;
        }
    }

    private void useLocalFallback(Exception e, String key)
    {
        log.warn("Redis unavailable for key [{}], using local cache fallback: {}", key, e.getMessage());
    }

    private long expireAt(long timeout, TimeUnit timeUnit)
    {
        return System.currentTimeMillis() + timeUnit.toMillis(timeout);
    }

    private LocalCacheEntry getLocalEntry(String key)
    {
        LocalCacheEntry entry = localCache.get(key);
        if (entry == null)
        {
            return null;
        }
        if (entry.isExpired())
        {
            localCache.remove(key);
            return null;
        }
        return entry;
    }

    private Map<String, Object> ensureLocalMap(String key)
    {
        LocalCacheEntry entry = getLocalEntry(key);
        if (entry != null && entry.value instanceof Map)
        {
            return (Map<String, Object>) entry.value;
        }
        Map<String, Object> map = new HashMap<>();
        localCache.put(key, new LocalCacheEntry(map, NEVER_EXPIRE));
        return map;
    }

    private static final class LocalCacheEntry
    {
        private final Object value;

        private volatile long expireAt;

        private LocalCacheEntry(Object value, long expireAt)
        {
            this.value = value;
            this.expireAt = expireAt;
        }

        private boolean isExpired()
        {
            return expireAt != NEVER_EXPIRE && System.currentTimeMillis() > expireAt;
        }
    }
}
