/**
 * A rectangle with a width and a height that can be measured, scaled and
 * compared with other rectangles.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the area of the rectangle, calculated as width times height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by multiplying both its width and height by a factor.
   *
   * @param factor the amount to multiply both dimensions by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle's area is greater than other's
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}