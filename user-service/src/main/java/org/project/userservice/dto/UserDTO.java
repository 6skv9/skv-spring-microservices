package org.project.userservice.dto;

import lombok.*;

@Getter
@Setter
@Builder
public class UserDTO {
    private String id;
    private String name;
    private String address;
    private String passwerd;

    public boolean matchesName(String input) {
        // Example logic: case-insensitive, trimmed comparison
        if (input == null) return false;
        return name != null && name.trim().toLowerCase().equals(input.trim().toLowerCase());
    }
}
