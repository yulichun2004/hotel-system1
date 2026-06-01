package com.project.platform.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CurrentUserDTO {
    private Integer id;
    private String type;
    private String username;
    private String nickname;
    private String avatarUrl;
    private String tel;
    private String email;
    private Integer hotelId;
    /**
     * 余额
     */
    private Float balance;

}
