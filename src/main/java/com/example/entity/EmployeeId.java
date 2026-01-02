package com.example.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

// Employee主キークラス
// @Embeddableを付与
@Embeddable
// @Embeddableを使う場合、@EqualsAndHashCodeは複合主キークラスのみに指定
@EqualsAndHashCode(of =  {"storeId", "employeeId"})
@Getter
@Setter
public class EmployeeId implements Serializable {

    @Column(name = "storeId")
    private int storeId;

    @Column(name = "employeeId")
    private int employeeId;
    
}
