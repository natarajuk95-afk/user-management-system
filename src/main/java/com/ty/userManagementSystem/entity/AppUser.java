package com.ty.userManagementSystem.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Entity
@Data
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;
    private String name;
    @Column(unique = true)
    private String email;
    private String password;
    private boolean isActive;

     @OneToMany(mappedBy = "user")
     @JsonIgnore
     private List<Post> posts=new ArrayList<>();


}
