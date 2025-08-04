package org.budget.budgetbackend.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class RecurringSkip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Transaction parent;

    private LocalDate date;

    public RecurringSkip() {}

    public RecurringSkip(Transaction parent, LocalDate date) {
        this.parent = parent;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Transaction getParent() {
        return parent;
    }

    public void setParent(Transaction parent) {
        this.parent = parent;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}

