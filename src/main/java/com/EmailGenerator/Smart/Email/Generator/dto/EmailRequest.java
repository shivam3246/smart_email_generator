package com.EmailGenerator.Smart.Email.Generator.dto;

import lombok.Data;

@Data
public class EmailRequest {
    private String emailContent;
    private String tone;
}
