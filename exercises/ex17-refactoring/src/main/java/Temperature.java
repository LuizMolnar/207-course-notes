/**
 * Exercise (Chapter 13: Refactoring) — Replace Constructor with Factory Method.
 *
 * Right now callers build a Temperature with {@code new Temperature(celsius)},
 * which is easy to misread: is that number Celsius or Fahrenheit? Applying the
 * "Replace Constructor with Factory Method" refactoring, add two clearly-named
 * static factory methods so the caller's intent is obvious. Complete
 * {@link #fromCelsius(double)} and {@link #fromFahrenheit(double)}. Edit only
 * this file.
 *
 * (Once the factories exist, a common next step is to make the constructor
 * {@code private} so callers must go through them — try it and
 * re-run the tests.)
 *
 * Relevant reading: 13.8. Replace Constructor with Factory Method.
 */
public class Temperature {
  /** Celsius to Fahrenheit conversion ratio. */
  private static final double SCALE = 9.0 / 5.0;
  /** Fahrenheit to Celsius offset. */
  private static final double OFFSET = 32.0;
  /** Temperature measured in Celsius. */
  private final double celsius;

  /**
   * Creates a Temperature from a value in degrees Celsius.
   *
   * @param initialCelsius the temperature in degrees Celsius
   */
  public Temperature(final double initialCelsius) {
    this.celsius = initialCelsius;
  }

  /**
   * Returns this temperature in degrees Celsius.
   *
   * @return degrees Celsius
   */
  public double getCelsius() {
    return celsius;
  }

  /**
   * Returns this temperature in degrees Fahrenheit.
   *
   * @return degrees Fahrenheit
   */
  public double getFahrenheit() {
    return celsius * SCALE + OFFSET;
  }

  /**
   * Creates a Temperature from a value in degrees Celsius.
   *
   * @param celsius degrees Celsius
   * @return a Temperature representing that value
   */
  public static Temperature fromCelsius(final double celsius) {
    return new Temperature(celsius);
  }

  /**
   * Creates a Temperature from a value in degrees Fahrenheit, converting it to
   * Celsius first.
   *
   * @param fahrenheit degrees Fahrenheit
   * @return a Temperature representing that value
   */
  public static Temperature fromFahrenheit(final double fahrenheit) {
    return new Temperature((fahrenheit - OFFSET) * (1 / SCALE));
  }
}
