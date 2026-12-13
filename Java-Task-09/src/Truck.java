
public class Truck implements Vehicle {

    private String type;
    private int week;

    private static final double WEEKLY_RATE = 500.0;

    public Truck() {
    }

    public Truck(String type, int week) {
        this.type = type;
        this.week = week;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getWeek() {
        return week;
    }

    public void setWeek(int week) {
        this.week = week;
    }

    @Override
    public double calculateRentalCost() {
        return week * WEEKLY_RATE;
    }

    public double calculateRentalCost(int week) {
        return week * WEEKLY_RATE;
    }

    @Override
    public void displayDetails() {
        System.out.println("Truck Type: " + type);
        System.out.println("Weekly Rental Rate: $" + WEEKLY_RATE);
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}