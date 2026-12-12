package com.taskflow;
import com.taskflow.entity.TaskStatus;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TaskFlowApplicationTests {
 @Test void taskStatusesExposeExpectedWorkflow(){
  assertEquals(3, TaskStatus.values().length);
  assertNotNull(TaskStatus.valueOf("OPEN"));
  assertNotNull(TaskStatus.valueOf("IN_PROGRESS"));
  assertNotNull(TaskStatus.valueOf("COMPLETED"));
 }
}
