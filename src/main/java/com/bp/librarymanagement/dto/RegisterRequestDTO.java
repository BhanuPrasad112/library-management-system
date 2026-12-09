package com.bp.librarymanagement.dto;


import lombok.Getter;
import lombok.Setter;
import org.hibernate.sql.exec.internal.AbstractJdbcOperationQueryInsert;
import org.springframework.stereotype.Service;

@Getter
@Setter

public class RegisterRequestDTO {

    private String username;

    private String email;

    private String password;
}
