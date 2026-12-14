package dev.ranadheer.userauthservice.dto;

import dev.ranadheer.userauthservice.model.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {

    private Long id;
    private String email;
    private Role role;
}
