package com.mvc.consumer;

import jakarta.persistence.*;

@Entity
public class Data {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")// Use @Lob  for large data
    private String data;

    public Data(Long id, String data) {
        this.id = id;
        this.data = data;
    }

    public Data() {
    }

    public Data(String data) {
       this.data = data;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
