package cn.edu.zjut.cs;
import cn.edu.zjut.J_Shape;
public class J_Triangle extends J_Shape {
    private double a;  
    private double b;  
    private double c;  
    public J_Triangle(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("三角形的边长必须大于0");
        }
        if (!isValidTriangle(a, b, c)) {
            throw new IllegalArgumentException("三边长度不满足三角形构成条件（任意两边之和大于第三边）");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }
    private boolean isValidTriangle(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }
    @Override
    public double getPerimeter() {
        return a + b + c;
    }
    @Override
    public double getArea() {
        double s = getPerimeter() / 2;  
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    public double getA() {
        return a;
    } 
    public double getB() {
        return b;
    }    
    public double getC() {
        return c;
    }
}