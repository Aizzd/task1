package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }

    // Sum of all sides, including the closing side (last point -> first point)
    public double calculatePerimeter() {
        double perimeter = 0;
        int n = points.size();
        if (n < 2) {
            return 0;
        }
        for (int i = 0; i < n; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % n);
            perimeter += current.distance(next);
        }
        return perimeter;
    }

    public double getAverageSide() {
        int n = points.size();
        if (n < 2) {
            return 0;
        }
        return calculatePerimeter() / n;
    }

    public double getLongestSide() {
        int n = points.size();
        double longest = 0;
        if (n < 2) {
            return 0;
        }
        for (int i = 0; i < n; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % n);
            double d = current.distance(next);
            if (d > longest) {
                longest = d;
            }
        }
        return longest;
    }

    // Alias used by MyApplication
    public double getLongest() {
        return getLongestSide();
    }
}


