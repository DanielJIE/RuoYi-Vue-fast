package com.ruoyi.project.bookshare.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.project.bookshare.domain.vo.AppRegisterBody;
import com.ruoyi.project.bookshare.service.IAppRegisterService;
import com.ruoyi.project.system.service.ISysConfigService;

@RestController
public class AppRegisterController extends BaseController
{
    @Autowired
    private IAppRegisterService appRegisterService;

    @Autowired
    private ISysConfigService configService;

    @PostMapping("/app/register")
    public AjaxResult register(@RequestBody AppRegisterBody registerBody)
    {
        if (!("true".equals(configService.selectConfigByKey("sys.account.registerUser"))))
        {
            return error("当前系统没有开启注册功能");
        }
        String msg = appRegisterService.register(registerBody);
        return StringUtils.isEmpty(msg) ? success() : error(msg);
    }
}
