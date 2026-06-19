/**
 * Triangle class representing a triangle shape.
 * Extends the abstract Shape class.
 * Validates triangle inequality theorem.
 */
public class Triangle extends Shape {
              private double side1;
              private double side2;
              private double side3;

              public Triangle(double side1, double side2, double side3) throws InvalidShapeException {
                            super();
                            validateTriangle(side1, side2, side3);
                            this.side1 = side1;
                            this.side2 = side2;
                            this.side3 = side3;
              }

              public Triangle(String color, boolean filled, double side1, double side2, double side3)
                                          throws InvalidShapeException {
                            super(color, filled);
                            validateTriangle(side1, side2, side3);
                            this.side1 = side1;
                            this.side2 = side2;
                            this.side3 = side3;
              }

              private void validateTriangle(double s1, double s2, double s3) throws InvalidShapeException {
                            if (s1 <= 0) {
                                          throw new InvalidShapeException("Side1 must be positive. Got: " + s1);
                            }
                            if (s2 <= 0) {
                                          throw new InvalidShapeException("Side2 must be positive. Got: " + s2);
                            }
                            if (s3 <= 0) {
                                          throw new InvalidShapeException("Side3 must be positive. Got: " + s3);
                            }
                            if (s1 + s2 <= s3) {
                                          throw new InvalidShapeException("Triangle inequality violated: " + s1 + " + "
                                                                      + s2 + " <= " + s3);
                            }
                            if (s1 + s3 <= s2) {
                                          throw new InvalidShapeException("Triangle inequality violated: " + s1 + " + "
                                                                      + s3 + " <= " + s2);
                            }
                            if (s2 + s3 <= s1) {
                                          throw new InvalidShapeException("Triangle inequality violated: " + s2 + " + "
                                                                      + s3 + " <= " + s1);
                            }
              }

              @Override
              public double getArea() {
                            double s = (side1 + side2 + side3) / 2;
                            return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
              }

              @Override
              public double getPerimeter() {
                            return side1 + side2 + side3;
              }

              @Override
              public void resize(double factor) throws InvalidShapeException {
                            if (factor <= 0) {
                                          throw new InvalidShapeException(
                                                                      "Resize factor must be positive. Got: " + factor);
                            }
                            this.side1 *= factor;
                            this.side2 *= factor;
                            this.side3 *= factor;
              }

              public double getSide1() {
                            return side1;
              }

              public double getSide2() {
                            return side2;
              }

              public double getSide3() {
                            return side3;
              }

              public void setSides(double side1, double side2, double side3) throws InvalidShapeException {
                            validateTriangle(side1, side2, side3);
                            this.side1 = side1;
                            this.side2 = side2;
                            this.side3 = side3;
              }

              @Override
              public String toString() {
                            return "Triangle [sides=(" + String.format("%.2f", side1) + ", "
                                                        + String.format("%.2f", side2) +
                                                        ", " + String.format("%.2f", side3) + "), color=" + color
                                                        + ", filled=" + filled +
                                                        ", area=" + String.format("%.2f", getArea()) +
                                                        ", perimeter=" + String.format("%.2f", getPerimeter()) + "]";
              }
}