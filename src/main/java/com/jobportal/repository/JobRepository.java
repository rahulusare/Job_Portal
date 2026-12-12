package com.jobportal.repository;

import com.jobportal.entity.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    @Query("select j from Job j where lower(j.title) like lower(concat('%',:q,'%')) " +
           "or lower(j.companyName) like lower(concat('%',:q,'%')) " +
           "or lower(j.location) like lower(concat('%',:q,'%')) order by j.id desc")
    List<Job> search(@Param("q") String q);
    List<Job> findByPostedByOrderByIdDesc(User user);
}
