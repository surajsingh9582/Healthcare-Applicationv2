package com.healthcare.dto.usersDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class userResponse {
    private String email;
    private String password;
}
