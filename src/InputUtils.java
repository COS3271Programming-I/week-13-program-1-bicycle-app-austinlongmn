import java.io.Closeable;
import java.util.Scanner;

public class InputUtils implements Closeable {

  private Scanner scanner;

  public InputUtils() {
    scanner = new Scanner(System.in);
  }

  @Override
  public void close() {
    scanner.close();
  }

  public <T> T getUserInput(String message, InputTransformer<T> transformer) {
    while (true) {
      System.out.print(message);
      try {
        return transformer.transform(scanner.nextLine());
      } catch (InvalidInputException e) {
        System.err.format("Error: %s\n", e.getUserFeedback());
      }
    }
  }

  public static interface InputTransformer<T> {
    public T transform(String userInput) throws InvalidInputException;
  }

  public static class InvalidInputException extends Exception {

    private String feedback;

    public String getUserFeedback() {
      return feedback;
    }

    public InvalidInputException(String feedback) {
      super();
      this.feedback = feedback;
    }
  }

  private static StringTransformer stringTransformer;

  static StringTransformer getStringTransformer() {
    if (stringTransformer == null) {
      stringTransformer = new StringTransformer();
    }

    return stringTransformer;
  }

  public static class StringTransformer
    implements InputUtils.InputTransformer<String> {

    @Override
    public String transform(String userInput) {
      return userInput;
    }
  }

  private static IntegerTransformer integerTransformer;

  static IntegerTransformer getIntegerTransformer() {
    if (integerTransformer == null) {
      integerTransformer = new IntegerTransformer();
    }

    return integerTransformer;
  }

  public static class IntegerTransformer
    implements InputUtils.InputTransformer<Integer> {

    private int minValue = Integer.MIN_VALUE;
    private int maxValue = Integer.MAX_VALUE;

    public IntegerTransformer() {}

    public IntegerTransformer(int minValue) {
      this.minValue = minValue;
    }

    public IntegerTransformer(int minValue, int maxValue) {
      this.minValue = minValue;
      this.maxValue = maxValue;
    }

    @Override
    public Integer transform(String userInput)
      throws InputUtils.InvalidInputException {
      try {
        Integer result = Integer.parseInt(userInput);

        if (result >= minValue && result <= maxValue) {
          return result;
        } else {
          throw new InvalidInputException(
            String.format(
              "You must enter a value from %d to %d.",
              minValue,
              maxValue
            )
          );
        }
      } catch (NumberFormatException e) {
        throw new InputUtils.InvalidInputException(
          "You must enter an integer."
        );
      }
    }
  }

  public static class BooleanTransformer
    implements InputUtils.InputTransformer<Boolean> {

    @Override
    public Boolean transform(String userInput)
      throws InputUtils.InvalidInputException {
      if (userInput.matches("[Yy](es)?")) {
        return true;
      } else if (userInput.matches("[Nn](o)?")) {
        return false;
      } else {
        throw new InputUtils.InvalidInputException(
          "You must answer yes or no."
        );
      }
    }
  }
}
