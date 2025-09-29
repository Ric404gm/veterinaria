package com.prueba.ricardo.vererinaria.dto;

import lombok.Data;

@Data
public class VeterinarioResponseDto {
    
    public VeterinarioResponseDto(){
        
    }
    
    private String id;
    private String extra;

    public VeterinarioResponseDto(String id, String extra) {
        this.id = id;
        this.extra = extra;
    }

    

}
