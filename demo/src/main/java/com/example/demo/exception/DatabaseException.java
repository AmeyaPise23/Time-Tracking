package com.example.demo.exception;

//exception/DatabaseException.java
public class DatabaseException extends RuntimeException {
 private final String operation;

 public DatabaseException(String message, String operation, Throwable cause) {
     super(message, cause);
     this.operation = operation;
 }

 public String getOperation() { return operation; }
}