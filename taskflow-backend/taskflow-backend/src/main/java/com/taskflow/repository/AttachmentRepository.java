package com.taskflow.repository;
import com.taskflow.entity.TaskAttachment; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface AttachmentRepository extends JpaRepository<TaskAttachment,Long>{ List<TaskAttachment> findByTaskId(Long taskId); }
