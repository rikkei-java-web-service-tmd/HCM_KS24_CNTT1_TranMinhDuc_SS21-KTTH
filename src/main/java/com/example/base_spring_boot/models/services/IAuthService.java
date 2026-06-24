package com.example.base_spring_boot.models.services;

import com.example.base_spring_boot.models.dtos.req.LoginReq;
import com.example.base_spring_boot.models.dtos.req.RegisterReq;
import com.example.base_spring_boot.models.dtos.res.JwtRes;

public interface IAuthService
{

    void register(RegisterReq req);

    JwtRes login(LoginReq req);

    com.example.base_spring_boot.models.dtos.res.TokenRefreshResponse refreshToken(com.example.base_spring_boot.models.dtos.req.TokenRefreshRequest req);

    void logout();
}
