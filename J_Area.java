package cn.edu.zjut.cs;
public class J_Area {
    public static void main(String[] args) {
        J_Circle circle1 = new J_Circle(3.0);   
        J_Circle circle2 = new J_Circle(5.5);   
        J_Circle circle3 = new J_Circle(2.2);    
        J_Triangle triangle1 = new J_Triangle(3, 4, 5);    
        J_Triangle triangle2 = new J_Triangle(5, 5, 6);   
        J_Triangle triangle3 = new J_Triangle(2.5, 3.5, 4.5);  
        System.out.println("=== 圆形信息 ===");
        printShapeInfo("圆形1（半径：" + circle1.getRadius() + "）", circle1);
        printShapeInfo("圆形2（半径：" + circle2.getRadius() + "）", circle2);
        printShapeInfo("圆形3（半径：" + circle3.getRadius() + "）", circle3);
        System.out.println("\n=== 三角形信息 ===");
        printShapeInfo("三角形1（边长：" + triangle1.getA() + "," + triangle1.getB() + "," + triangle1.getC() + "）", triangle1);
        printShapeInfo("三角形2（边长：" + triangle2.getA() + "," + triangle2.getB() + "," + triangle2.getC() + "）", triangle2);
        printShapeInfo("三角形3（边长：" + triangle3.getA() + "," + triangle3.getB() + "," + triangle3.getC() + "）", triangle3);
    }
    private static void printShapeInfo(String shapeName, J_Shape shape) {
        System.out.printf("%s：\n", shapeName);
        System.out.printf("  周长：%.2f\n", shape.getPerimeter());
        System.out.printf("  面积：%.2f\n", shape.getArea());
        System.out.println("------------------------");
    }
}