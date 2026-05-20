package com.ruoyi.project.bookshare.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.MessageUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.manager.AsyncManager;
import com.ruoyi.framework.manager.factory.AsyncFactory;
import com.ruoyi.framework.security.service.SysRegisterService;
import com.ruoyi.project.bookshare.domain.CommunityResident;
import com.ruoyi.project.bookshare.domain.vo.AppRegisterBody;
import com.ruoyi.project.bookshare.service.IAppRegisterService;
import com.ruoyi.project.bookshare.service.ICommunityResidentWriteService;
import com.ruoyi.project.system.domain.SysUser;
import com.ruoyi.project.system.service.ISysUserService;

@Service
public class AppRegisterServiceImpl implements IAppRegisterService
{
    @Autowired
    private ISysUserService userService;

    @Autowired
    private ICommunityResidentWriteService residentWriteService;

    @Autowired
    private SysRegisterService sysRegisterService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public String register(AppRegisterBody registerBody)
    {
        String username = registerBody.getUsername();
        String password = registerBody.getPassword();
        SysUser sysUser = new SysUser();
        sysUser.setUserName(username);
        sysUser.setPhonenumber(registerBody.getPhone());

        if (StringUtils.isEmpty(username))
        {
            return "用户名不能为空";
        }
        if (StringUtils.isEmpty(password))
        {
            return "用户密码不能为空";
        }
        if (StringUtils.isEmpty(registerBody.getRealName()))
        {
            return "真实姓名不能为空";
        }
        if (StringUtils.isEmpty(registerBody.getPhone()))
        {
            return "手机号不能为空";
        }
        if (registerBody.getCommunityId() == null)
        {
            return "小区ID不能为空";
        }
        if (username.length() < UserConstants.USERNAME_MIN_LENGTH || username.length() > UserConstants.USERNAME_MAX_LENGTH)
        {
            return "账户长度必须在2到20个字符之间";
        }
        if (password.length() < UserConstants.PASSWORD_MIN_LENGTH || password.length() > UserConstants.PASSWORD_MAX_LENGTH)
        {
            return "密码长度必须在5到20个字符之间";
        }
        if (!userService.checkUserNameUnique(sysUser))
        {
            return "保存用户'" + username + "'失败，注册账号已存在";
        }
        if (!userService.checkPhoneUnique(sysUser))
        {
            return "保存用户'" + username + "'失败，手机号已存在";
        }

        boolean captchaEnabled = false;
        try
        {
            captchaEnabled = true;
            sysRegisterService.validateCaptcha(username, registerBody.getCode(), registerBody.getUuid());
        }
        catch (Exception e)
        {
            if (StringUtils.isNotEmpty(registerBody.getCode()) || StringUtils.isNotEmpty(registerBody.getUuid()))
            {
                throw e;
            }
            captchaEnabled = false;
        }

        sysUser.setNickName(StringUtils.isEmpty(registerBody.getRealName()) ? username : registerBody.getRealName());
        sysUser.setPhonenumber(registerBody.getPhone());
        sysUser.setPwdUpdateDate(DateUtils.getNowDate());
        sysUser.setPassword(SecurityUtils.encryptPassword(password));
        sysUser.setCreateBy(username);
        boolean regFlag = userService.registerUser(sysUser);
        if (!regFlag)
        {
            return "注册失败,请联系系统管理员";
        }

        CommunityResident resident = new CommunityResident();
        resident.setUserId(sysUser.getUserId());
        resident.setCommunityId(registerBody.getCommunityId());
        resident.setRealName(registerBody.getRealName());
        resident.setPhone(registerBody.getPhone());
        resident.setBuildingNo(registerBody.getBuildingNo());
        resident.setUnitNo(registerBody.getUnitNo());
        resident.setRoomNo(registerBody.getRoomNo());
        resident.setResidentStatus("1");
        resident.setCreateBy(username);
        residentWriteService.insertResident(resident);

        AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.REGISTER, MessageUtils.message("user.register.success")));
        return StringUtils.EMPTY;
    }
}
