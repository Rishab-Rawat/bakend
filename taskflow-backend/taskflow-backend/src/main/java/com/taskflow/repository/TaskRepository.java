package com.taskflow.repository;
import com.taskflow.entity.*; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.util.*;
public interface TaskRepository extends JpaRepository<Task,Long>{
 @Query("select t from Task t where (t.creator.id=:uid or t.assignee.id=:uid or t.team.id in (select tm.team.id from TeamMember tm where tm.user.id=:uid)) and (:status is null or t.status=:status) and (:q is null or lower(t.title) like lower(concat('%',:q,'%')) or lower(t.description) like lower(concat('%',:q,'%'))) and (:teamId is null or t.team.id=:teamId) and (:assignedToMe=false or t.assignee.id=:uid)")
 List<Task> search(@Param("uid") Long uid,@Param("status") TaskStatus status,@Param("q") String q,@Param("teamId") Long teamId,@Param("assignedToMe") boolean assignedToMe);
}
