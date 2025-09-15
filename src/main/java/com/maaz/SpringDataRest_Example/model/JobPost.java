package com.maaz.SpringDataRest_Example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
@Table(name = "job_post") // optional, will default to class name if not specified
@Entity
public class JobPost {

    @Id
    private int postId;
    private String postProfile;
    private String postDescription;
    private Integer reqExp;
    private List<String> postTechStack;
}
