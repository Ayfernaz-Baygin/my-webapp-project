package com.example.mywebapp;

public class DbInit {
    public static void main(String[] args) {
        TaskDAO dao = new TaskDAO();
        dao.create(new Task("Initial task", false));
        System.out.println("Database initialized and sample task created.");
    }
}
