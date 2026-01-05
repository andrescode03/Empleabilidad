package com.example.projectmanagement.adapters.outbound.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "projects")
@org.hibernate.annotations.SQLDelete(sql = "UPDATE projects SET deleted = true WHERE id = ?")
@org.hibernate.annotations.Where(clause = "deleted = false")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectEntity {
    @Id
    private UUID id;
    private UUID ownerId;
    private String name;
    @jakarta.persistence.Enumerated(jakarta.persistence.EnumType.STRING)
    private com.example.projectmanagement.domain.ProjectStatus status;
    private boolean deleted;
}
