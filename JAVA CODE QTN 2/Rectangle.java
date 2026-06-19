/**
 * Rectangle class representing a rectangle shape.
 * Extends the abstract Shape class.
 */
public class Rectangle extends Shape {
              private double width;
              private double height;

              public Rectangle(double width, double height) throws InvalidShapeException {
                            super();
                            if (width <= 0) {
                                          throw new InvalidShapeException("Width must be positive. Got: " + width);
                            }
                            if (height <= 0) {
                                          throw new InvalidShapeException("Height must be positive. Got: " + height);
                            }
                            this.width = width;
                            this.height = height;
              }

              public Rectangle(String color, boolean filled, double width, double height) throws InvalidShapeException {
                            super(color, filled);
                            if (width <= 0) {
                                          throw new InvalidShapeException("Width must be positive. Got: " + width);
                            }
                            if (height <= 0) {
                                          throw new InvalidShapeException("Height must be positive. Got: " + height);
                            }
                            this.width = width;
                            this.height = height;
              }

              @Override
              public double getArea() {
                            return width * height;
              }

              @Override
              public double getPerimeter() {
                            return 2 * (width + height);
              }

              @Override
              public void resize(double factor) throws InvalidShapeException {
                            if (factor <= 0) {
                                          throw new InvalidShapeException(
                                                                      "Resize factor must be positive. Got: " + factor);
                            }
                            this.width *= factor;
                            this.height *= factor;
              }

              public double getWidth() {
                            return width;
              }

              public void setWidth(double width) throws InvalidShapeException {
                            if (width <= 0) {
                                          throw new InvalidShapeException("Width must be positive. Got: " + width);
                            }
                            this.width = width;
              }

              public double getHeight() {
                            return height;
              }

              public void setHeight(double height) throws InvalidShapeException {
                            if (height <= 0) {
                                          throw new InvalidShapeException("Height must be positive. Got: " + height);
                            }
                            this.height = height;
              }

              @Override
              public String toString() {
                            return "Rectangle [width=" + String.format("%.2f", width) + ", height="
                                                        + String.format("%.2f", height) +
                                                        ", color=" + color + ", filled=" + filled + ", area="
                                                        + String.format("%.2f", getArea()) +
                                                        ", perimeter=" + String.format("%.2f", getPerimeter()) + "]";
              }
}