# Java Notification System

A small Java project built to practice core **Object-Oriented Programming (OOP)** concepts through a simple notification system.

## Overview

This project demonstrates how to design a flexible notification flow using:

- **Interfaces**
- **Generics**
- **Constructor Injection**
- **Loose Coupling**
- **Separation of Responsibilities**

The system currently supports different notification channels such as:

- Email
- WhatsApp

Each channel receives its own data structure while sharing the same contract.

---

## Architecture

The project is based on a generic notification contract:

```java
public interface NotificationMethod<T> {
    void notify(T data);
}