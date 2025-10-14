package org.project.userservice.response;

import lombok.*;


@Getter
@Setter
@Builder
public class UserResponse {
    private String id;
    private String name;
    private String address;
    private String passwerd;
}
