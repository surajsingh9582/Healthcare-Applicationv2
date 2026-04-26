package com.healthcare.dto.usersDto;

import com.healthcare.models.Roles;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@AllArgsConstructor
@Builder
public class userRequest {
    private String email;
    private String password;
}
