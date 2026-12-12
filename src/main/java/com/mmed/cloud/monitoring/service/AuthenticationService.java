package com.mmed.cloud.monitoring.service;

import com.mmed.cloud.monitoring.dto.LoginDTO;

public interface AuthenticationService {

    String authentication(LoginDTO req);

}
