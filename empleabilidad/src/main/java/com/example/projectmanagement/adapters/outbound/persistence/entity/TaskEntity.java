package com.example.projectmanagement.adapters.outbound.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tasks")
@org.hibernate.annotations.SQLDelete(sql = "UPDATE tasks SET deleted = true WHERE id = ?")
@org.hibernate.annotations.Where(clause = "deleted = false")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskEntity {
    @Id
    private UUID id;
    private UUID projectId;
    private String title;
    private boolean completed;
    private boolean deleted;
}
