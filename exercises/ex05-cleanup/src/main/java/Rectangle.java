/**
 * class Retangle.
 * is a Retangle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
     * Constructs a Retangle with the given width and height.
     *
     * @param w width.
     * @param h height.
     */
  public Rectangle(double w, double h) {

    this.width = w;
    this.height = h;
  }

  /**
     * Calculates and returns the area of Retangle
     * using its width and height.
     *
     * @return the retangle area (width x height).
     */
  public double area() {
    return width * height;
  }

  /**
     * scales the rectangle.
     *
     * @param factor scalar by which the retangle will be scaled.
     */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
     * Reports whether this Retangle is larger another or not.
     *
     * @param other Retangle that's being used as comparison.
     * @return true if this Retangle is larger, false if this retangle is not larger.
     */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
