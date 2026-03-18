package com.elevate.library;

public class Patron {
    public Patron(){}

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    private int id;

    private String name;
    protected Patron(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
