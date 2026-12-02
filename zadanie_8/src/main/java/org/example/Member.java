package org.example;

public class Member {
    private final int id;
    private final String name;
    private final String plan;
    private final int months;

    public Member(int id, String name, String plan, int months) {
        this.id = id;
        this.name = name;
        this.plan = plan;
        this.months = months;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPlan() { return plan; }
    public int getMonths() { return months; }

    @Override
    public String toString() {
        return "Member{id=" + id + ", name='" + name + "', plan='" + plan + "', months=" + months + "}";
    }
}