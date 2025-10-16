package test;

import geometry2d.Circle;
import geometry2d.Rectangle;
import geometry3d.Cylinder;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование геометрических фигур ===\n");
        
        // Создание и тестирование 2D фигур
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        
        System.out.println("2D фигуры:");
        circle.Show();
        rectangle.Show();
        System.out.println();
        
        // Создание и тестирование цилиндров
        Cylinder cylinder1 = new Cylinder(circle, 10.0);
        Cylinder cylinder2 = new Cylinder(rectangle, 8.0);
        
        System.out.println("3D фигуры (цилиндры):");
        cylinder1.Show();
        cylinder2.Show();
        
        // Дополнительное тестирование
        System.out.println("=== Дополнительные тесты ===");
        Circle smallCircle = new Circle(2.5);
        Rectangle square = new Rectangle(3.0, 3.0);
        
        Cylinder cylinder3 = new Cylinder(smallCircle, 5.0);
        Cylinder cylinder4 = new Cylinder(square, 7.0);
        
        cylinder3.Show();
        cylinder4.Show();
    }
}