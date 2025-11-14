package com.example.demo.entity;


public record NotificationEvent(Object source, String message, String userId) {}
