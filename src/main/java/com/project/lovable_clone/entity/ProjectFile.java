package com.project.lovable_clone.entity;

import java.time.Instant;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
public class ProjectFile {

    Long id;
    String project;
    String path;
    Instant createdAt;
    Instant updatedAt;
    User createdBy;
    User updatedBy;
}
