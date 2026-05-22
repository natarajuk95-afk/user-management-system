package com.ty.userManagementSystem.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Tags {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long tagId;
    private String tagName;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

}
