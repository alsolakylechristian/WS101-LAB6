class Rectangle {
    private double length;
    private double width;


    public Rectangle(double length, double width) {
        if (length <= 0 || width <= 0) {
            System.err.println("Warning: Length and width must be positive. Setting to 1.0.");
            this.length = 1.0;
            this.width = 1.0;
        } else {
            this.length = length;
            this.width = width;
        }
    }

    public double calculateArea() {
        return this.length * this.width;
    }


    public void displayInfo() {
        System.out.printf("Rectangle: Length = %.2f, Width = %.2f, Area = %.2f\n",
                this.length, this.width, calculateArea());
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

public class no5 {
    public static void main(String[] args) {
        System.out.println("--- Demonstrating Rectangle Class ---");

        Rectangle rect1 = new Rectangle(10.5, 4.0);

        System.out.println("\nCreating Rectangle 1:");
        rect1.displayInfo();

        Rectangle rect2 = new Rectangle(25, 12);

        System.out.println("\nCreating Rectangle 2:");
        rect2.displayInfo();

        double area1 = rect1.calculateArea();
        System.out.printf("\n--- Direct Method Call ---");
        System.out.printf("\nRectangle 1 Area (retrieved directly): %.2f\n", area1);

        Rectangle invalidRect = new Rectangle(-5.0, 3.0);
        System.out.println("\nCreating Invalid Rectangle (should default to 1x1):");
        invalidRect.displayInfo();
    }
}