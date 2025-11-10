package com.utfpr.todo;

public record Todo(String id, String title, String description, boolean done){
    public Todo {
        if (title == null || title.length() < 3) {
            throw new IllegalArgumentException("Title length should be at least 3 characters.");
        }
    }
}
