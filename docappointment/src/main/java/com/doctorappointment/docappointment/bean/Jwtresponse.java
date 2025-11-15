package com.doctorappointment.docappointment.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Jwtresponse {
    private String status;
    private int statusCode;
    private String token;
    private String message;
}
