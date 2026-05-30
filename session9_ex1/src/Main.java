import java.util.Scanner;

class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Tính diện tích
    public double getArea() {
        return width * height;
    }

    // Tính chu vi
    public double getPerimeter() {
        return (width + height) * 2;
    }

    public void printInfo() {
        System.out.println("Chieu rong: " + width);
        System.out.println("Chieu cao: " + height);
        System.out.println("Dien tich: " + getArea());
        System.out.println("Chu vi: " + getPerimeter());
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu rong: ");

        double width = sc.nextDouble();

        System.out.print("Nhap chieu cao: ");
        double height = sc.nextDouble();

        Rectangle rect = new Rectangle(width, height);

        rect.printInfo();

        sc.close();
    }
}