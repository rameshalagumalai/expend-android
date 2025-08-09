package com.flag.expend.models;

public class WeekDay {
    double total;
    int weekDay;
    String date;

    public WeekDay(double total, int weekDay, String date) {
        this.total = total;
        this.weekDay = weekDay;
        this.date = date;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public int getWeekDay() {
        return weekDay;
    }

    public void setWeekDay(int weekDay) {
        this.weekDay = weekDay;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
