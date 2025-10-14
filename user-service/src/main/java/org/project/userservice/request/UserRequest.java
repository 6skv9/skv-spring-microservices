package org.project.userservice.request;

import lombok.*;

@Getter
@Setter
@Builder
public class UserRequest {
    private String id;
    private String name;
    private String address;
    private String passwerd;
}
