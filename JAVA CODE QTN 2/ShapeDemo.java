/**
 * Demo class for Part (d) to test the shape hierarchy.
 * Demonstrates printAreas() and largest() methods using dynamic binding.
 */
public class ShapeDemo {
              public static void main(String[] args) {
                            System.out.println("=================================================");
                            System.out.println("           SHAPE HIERARCHY DEMONSTRATION");
                            System.out.println("=================================================\n");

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

                            System.out.println("=== All Shapes ===");
                            for (Shape shape : shapes) {
                                          if (shape != null) {
                                                        System.out.println(shape);
                                          }
                            }
                            System.out.println();

                            // ============================================================
                            // PART (d) - printAreas METHOD
                            // ============================================================
                            System.out.println("=== PART (d) - PRINTING AREAS USING printAreas() ===");
                            printAreas(shapes);
                            System.out.println();

                            // ============================================================
                            // PART (d) - largest METHOD
                            // ============================================================
                            System.out.println("=== PART (d) - FINDING LARGEST SHAPE ===");
                            Shape largest = largest(shapes);
                            if (largest != null) {
                                          System.out.println("The shape with the largest area is:");
                                          System.out.println(largest);
                            }
                            System.out.println();

                            // Demonstrate resize operation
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

              // ============================================================
              // PART (d) - printAreas METHOD
              // ============================================================
              /**
               * Prints the area of each shape using dynamic binding (polymorphism).
               * The correct getArea() method is called at runtime based on the actual object
               * type.
               * 
               * @param shapes Array of Shape objects
               */
              public static void printAreas(Shape[] shapes) {
                            System.out.println("\nShape Areas:");
                            for (int i = 0; i < shapes.length; i++) {
                                          if (shapes[i] != null) {
                                                        // Dynamic binding: getArea() method is resolved at runtime
                                                        // based on the actual object type (Circle, Rectangle, or
                                                        // Triangle)
                                                        String shapeType = shapes[i].getClass().getSimpleName();
                                                        double area = shapes[i].getArea(); // Polymorphic call
                                                        System.out.println("  " + (i + 1) + ". " + shapeType
                                                                                    + " area = " +
                                                                                    String.format("%.2f", area));
                                          }
                            }
              }

              // ============================================================
              // PART (d) - largest METHOD
              // ============================================================
              /**
               * Returns the shape with the largest area.
               * Compares shapes using getArea() values.
               * 
               * @param shapes Array of Shape objects
               * @return The shape with the largest area, or null if array is empty
               */
              public static Shape largest(Shape[] shapes) {
                            if (shapes == null || shapes.length == 0) {
                                          System.out.println("No shapes to compare.");
                                          return null;
                            }

                            Shape largest = null;
                            double maxArea = Double.MIN_VALUE;

                            for (Shape shape : shapes) {
                                          if (shape != null) {
                                                        double area = shape.getArea(); // Dynamic binding again
                                                        if (area > maxArea) {
                                                                      maxArea = area;
                                                                      largest = shape;
                                                        }
                                          }
                            }

                            if (largest == null) {
                                          System.out.println("No valid shapes found.");
                            }

                            return largest;
              }
}