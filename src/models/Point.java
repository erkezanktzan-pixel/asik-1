package models;

public class Point {
    private double x;
    private double y;

    // constructor having both parameters
    public Point(double x, double y){
        this.x= x;
        this.y = y;
    }

    // distance(Point dest) - distance from current point to the dest point
    public double distance(Point p){
        double a = p.x - x;
        double b = p.y - y;
        return Math.sqrt(a * a + b * b);
    }
    // toString
    @Override
    public String toString(){
        return "(" + x + "," + y + ")";
    }
}
