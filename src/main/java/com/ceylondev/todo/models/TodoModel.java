package com.ceylondev.todo.models;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;
import java.util.Objects;

@Entity
public class TodoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public String id;
    public String title;
    public boolean completed = false;

    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false, updatable = false)
    public Date createdAt;


    public TodoModel(){}

    public TodoModel(String title, boolean completed) {
        this.title = title;
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TodoModel todoModel = (TodoModel) o;
        return completed == todoModel.completed && Objects.equals(id, todoModel.id) && Objects.equals(title, todoModel.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, completed);
    }
}
