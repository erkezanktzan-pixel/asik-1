package models;
import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> list = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point p){
        list.add(p);
    }

    // calculatePerimeter()
    public double calculatePerimeter(){
        double sum = 0;
        for (int i = 0; i < list.size(); i ++){
            Point a = list.get(i);
            Point b = list.get((i + 1) % list.size());
            sum += a.distance(b);
        }
        return sum;
    }

    // getAverageSide()
    public double getAverageSide(){
        if(list.isEmpty()){
            return 0;
        }
        return calculatePerimeter() / list.size();
    }

    // getLongestSide()
    public double getLongestSide(){
        double max = 0;
        for (int i = 0; i < list.size(); i ++){
            Point a = list.get(i);
            Point b = list.get((i + 1) % list.size());
            double d = a.distance(b);
            if(d > max){
                max = d;
            }
        }
        return max;
    }
}
