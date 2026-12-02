
package org.example;

public class Candidate {

    private String id;
    private String fullName;
    private String phone;
    private String email;
    private int age;

    public Candidate(
            String id,
            String fullName,
            String phone,
            String email,
            int age
    ) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }
}
