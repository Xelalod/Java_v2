
package org.example;

public class Vacancy {

    private String title;
    private String department;

    public Vacancy(String title, String department) {
        this.title = title;
        this.department = department;
    }

    public String getTitle() {
        return title;
    }

    public String getDepartment() {
        return department;
    }

    public String getKey() {
        return title + "|" + department;
    }
}
