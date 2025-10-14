package org.project.userservice.entity;

import lombok.*;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "user")
public class User {

    @Id
    @NonNull
    @Column(name = "id")
    private String id;

    @Column(name = "name")
    private String name;

    @Column(name="address")
    private String address;

    private String passwerd;

}
