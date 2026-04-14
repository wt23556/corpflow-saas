package com.corpflow.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("emp_employee")
public class Employee {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long tenantId;

    private String employeeNo;

    private String name;

    private String gender;

    private LocalDate birthday;

    private String idCard;

    private String phone;

    private String email;

    private Long departmentId;

    private Long positionId;

    private LocalDate entryDate;

    private Integer status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
