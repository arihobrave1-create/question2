/**
 * Abstract class representing a geometric shape.
 * All shapes have a color and filled status.
 * Subclasses must implement getArea, getPerimeter, and resize.
 */
public abstract class Shape {
              protected String color;
              protected boolean filled;

              /**
               * Default constructor - sets default color to "white" and filled to false.
               */
              public Shape() {
                            this.color = "white";
                            this.filled = false;
              }

              /**
               * Constructor with color and filled status.
               */
              public Shape(String color, boolean filled) {
                            this.color = color;
                            this.filled = filled;
              }

              public abstract double getArea();

              public abstract double getPerimeter();

              public abstract void resize(double factor) throws InvalidShapeException;

              @Override
              public String toString() {
                            return "Shape [color=" + color + ", filled=" + filled +
                                                        ", area=" + String.format("%.2f", getArea()) +
                                                        ", perimeter=" + String.format("%.2f", getPerimeter()) + "]";
              }
}