package com.taskflow.repository;
import com.taskflow.entity.Team; import org.springframework.data.jpa.repository.JpaRepository;
public interface TeamRepository extends JpaRepository<Team,Long>{}
