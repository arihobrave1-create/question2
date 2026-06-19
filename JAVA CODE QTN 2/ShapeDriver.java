/**
 * Driver class to test the shape hierarchy.
 * Demonstrates exception handling with try-catch blocks.
 */
public class ShapeDriver {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("           SHAPE HIERARCHY DEMONSTRATION");
        System.out.println("=================================================\n");
        
        // Create valid shapes
        Shape[] shapes = new Shape[5];
        
        try {
            System.out.println("--- Creating Valid Shapes ---");
            shapes[0] = new Circle("Red", true, 5.0);
            shapes[1] = new Rectangle("Blue", false, 4.0, 6.0);
            shapes[2] = new Triangle("Green", true, 3.0, 4.0, 5.0);
            shapes[3] = new Circle(2.5);
            shapes[4] = new Rectangle(3.0, 7.0);
            System.out.println("All valid shapes created successfully!\n");
        } catch (InvalidShapeException e) {
            System.out.println("Error creating shape: " + e.getMessage());
        }
        
        // Print all shapes
        System.out.println("=== All Shapes ===");
        for (Shape shape : shapes) {
            if (shape != null) {
                System.out.println(shape);
            }
        }
        System.out.println();
        
        // ============================================================
        // DEMONSTRATING TRY-CATCH FOR INVALID TRIANGLE
        // ============================================================
        System.out.println("=== DEMONSTRATING EXCEPTION HANDLING ===");
        System.out.println("\nAttempting to create an invalid triangle (2, 3, 10)...");
        System.out.println("(This violates triangle inequality: 2 + 3 <= 10)\n");
        
        try {
            // This will throw InvalidShapeException
            Triangle invalidTriangle = new Triangle(2.0, 3.0, 10.0);
            System.out.println("Triangle created: " + invalidTriangle);
        } catch (InvalidShapeException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
            System.out.println("Invalid triangle creation was rejected gracefully!\n");
        }
        
        // ============================================================
        // DEMONSTRATING TRY-CATCH FOR INVALID CIRCLE
        // ============================================================
        System.out.println("Attempting to create an invalid circle with radius -2...");
        try {
            Circle invalidCircle = new Circle(-2.0);
            System.out.println("Circle created: " + invalidCircle);
        } catch (InvalidShapeException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
            System.out.println("Invalid circle creation was rejected gracefully!\n");
        }
        
        // ============================================================
        // DEMONSTRATING TRY-CATCH FOR INVALID RECTANGLE
        // ============================================================
        System.out.println("Attempting to create an invalid rectangle with width 0...");
        try {
            Rectangle invalidRectangle = new Rectangle(0, 5.0);
            System.out.println("Rectangle created: " + invalidRectangle);
        } catch (InvalidShapeException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
            System.out.println("Invalid rectangle creation was rejected gracefully!\n");
        }
        
        // ============================================================
        // DEMONSTRATING TRY-CATCH FOR INVALID RESIZE
        // ============================================================
        System.out.println("Attempting to resize a shape with factor -2...");
        try {
            shapes[0].resize(-2.0);
        } catch (InvalidShapeException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
            System.out.println("Invalid resize was rejected gracefully!\n");
        }
        
        // Print areas using printAreas method
        System.out.println("=== PRINTING AREAS USING printAreas() ===");
        printAreas(shapes);
        System.out.println();
        
        // Find and print the largest shape
        System.out.println("=== FINDING LARGEST SHAPE ===");
        Shape largest = largest(shapes);
        if (largest != null) {
            System.out.println("The shape with the largest area is:");
            System.out.println(largest);
        }
        System.out.println();
        
        // Demonstrate resizing
        System.out.println("=== DEMONSTRATING RESIZE OPERATION ===");
        System.out.println("\nBefore resize:");
        System.out.println(shapes[0]);
        try {
            shapes[0].resize(2.0);
            System.out.println("\nAfter resizing by factor 2.0:");
            System.out.println(shapes[0]);
        } catch (InvalidShapeException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
        
        System.out.println("=================================================");
        System.out.println("              DEMO COMPLETED");
        System.out.println("=================================================");
    }
    
    public static void printAreas(Shape[] shapes) {
        System.out.println("\nShape Areas:");
        for (int i = 0; i < shapes.length; i++) {
            if (shapes[i] != null) {
                String shapeType = shapes[i].getClass().getSimpleName();
                System.out.println("  " + (i + 1) + ". " + shapeType + " area = " + 
                                   String.format("%.2f", shapes[i].getArea()));
            }
        }
    }
    
    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            return null;
        }
        Shape largest = null;
        double maxArea = Double.MIN_VALUE;
        for (Shape shape : shapes) {
            if (shape != null && shape.getArea() > maxArea) {
                maxArea = shape.getArea();
                largest = shape;
            }
        }
        return largest;
    }
}