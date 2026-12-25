package com.mycompany.GymApp.Client;

import com.mycompany.GymApp.service.Security.JWTService;
import feign.RequestInterceptor;
import feign.RequestTemplate;

public class WorkloadClientInterceptor  implements RequestInterceptor{

    private final JWTService jwtService;
    public WorkloadClientInterceptor(JWTService jwtService){
        this.jwtService = jwtService;
    }

    @Override
    public void apply(RequestTemplate requestTemplate) {


        String token = jwtService.generateToken("main-service");
        requestTemplate.header("Authorization", "Bearer " + token);
    }
    
}
