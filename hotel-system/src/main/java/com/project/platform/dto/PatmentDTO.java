package com.project.platform.dto;

import lombok.Data;
import org.springframework.web.bind.annotation.PathVariable;

@Data
public class PatmentDTO {
    private Integer userId;
    private Integer hotelId;
    private Integer roomId;
    private Float amount;
    private String code;
    private Integer orderId;
    private String checkinTime;
    private String checkoutTime;
}
