package ru.senya.zadaca_3_1_5_rest_template_task.model;

import java.util.Objects;

public class User {
    private Long id;
    private String name;
    private String lastName;
    private Byte age;

    public User() {
    }

    public User(
            Long id,
            String name,
            String lastName,
            Byte age) {

        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.age = age;

    }

    public Byte getAge() {
        return age;
    }

    public void setAge(Byte age) {
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    @Override
    public String toString() {
        return "User{" +
                "age=" + age +
                ", id=" + id +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return id != null && Objects.equals(user.id, id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}



