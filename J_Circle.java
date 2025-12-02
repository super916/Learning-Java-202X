package cn.edu.zjut.cs;
import cn.edu.zjut.J_Shape;
public class J_Circle extends J_Shape {
    private double radius; 
    public J_Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("圆的半径必须大于0");
        }
        this.radius = radius;
    }
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }）
    public double getRadius() {
        return radius;
    }
