# Java Polymorphism - Method Overloading

This project demonstrates **compile-time polymorphism (method overloading)** in Java using a simple and practical example of a Hospital patient registration system.

##  What is Method Overloading?

Method overloading allows a class to have multiple methods with the **same name but different parameters**.

It is a type of **compile-time polymorphism** in Java.

##  Example Used

We created a `Hospital` class with overloaded methods:

- Register patient with only name
- Register patient with name and age
- Register patient with name, age, and disease

##  Code Structure

```java
void registerPatient(String name)
void registerPatient(String name, int age)
void registerPatient(String name, int age, String disease)

## Auther Name
Saad Naeem
