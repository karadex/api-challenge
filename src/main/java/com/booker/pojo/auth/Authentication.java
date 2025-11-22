package com.booker.pojo.auth;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Authentication {

    private String username;
    private String password;

}
