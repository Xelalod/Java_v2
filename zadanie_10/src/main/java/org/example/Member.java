package org.example;

public class Member {
    private final String name;
    private final String plan;
    private final int months;

    public Member(String name, String plan, int months) {
        this.name = name;
        this.plan = plan;
        this.months = months;
    }

    public String getName() { return name; }
    public String getPlan() { return plan; }
    public int getMonths() { return months; }

    @Override
    public String toString() {
        return "Member{name='" + name + "', plan='" + plan + "', months=" + months + "}";
    }
}