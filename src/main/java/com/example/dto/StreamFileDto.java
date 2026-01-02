package com.example.dto;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StreamFileDto {

    private int id;

    private String filename;

    private BigDecimal version;
    
}
