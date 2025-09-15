package com.maaz.SpringDataRest_Example.repo;

import com.maaz.SpringDataRest_Example.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepo extends JpaRepository<JobPost,Integer> {
    List<JobPost> findByPostProfileContainingOrPostDescriptionContainingIgnoreCase(String profile, String description);

}
