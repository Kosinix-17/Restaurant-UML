package rmis;

import java.time.LocalDateTime;

public class PrepTask {
    private String description;
    private TaskStatus status = TaskStatus.TODO;
    private LocalDateTime dueTime;
    private final HeadChef assignedBy;          // 1
    private final KitchenAssistant assignedTo;  // 1
    private final Dish dish;                    // 1

    public PrepTask(String description, LocalDateTime dueTime, HeadChef assignedBy, KitchenAssistant assignedTo, Dish dish) {
        this.description = description;
        this.dueTime = dueTime;
        this.assignedBy = assignedBy;
        this.assignedTo = assignedTo;
        this.dish = dish;
    }

    public void markDone() { status = TaskStatus.DONE; }

    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public LocalDateTime getDueTime() { return dueTime; }
    public HeadChef getAssignedBy() { return assignedBy; }
    public KitchenAssistant getAssignedTo() { return assignedTo; }
    public Dish getDish() { return dish; }
    public void setStatus(TaskStatus status) { this.status = status; }
}
