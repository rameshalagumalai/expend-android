package com.flag.expend.models;

public class StatsCategory {
    int id, expenseCount;
    String name, colorCode;
    double totalExpense;

    public StatsCategory(int id, String name, String colorCode, int expenseCount, double totalExpense) {
        this.id = id;
        this.name = name;
        this.colorCode = colorCode;
        this.expenseCount = expenseCount;
        this.totalExpense = totalExpense;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getExpenseCount() {
        return expenseCount;
    }

    public void setExpenseCount(int expenseCount) {
        this.expenseCount = expenseCount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColorCode() {
        return colorCode;
    }

    public void setColorCode(String colorCode) {
        this.colorCode = colorCode;
    }

    public double getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(double totalExpense) {
        this.totalExpense = totalExpense;
    }
}
