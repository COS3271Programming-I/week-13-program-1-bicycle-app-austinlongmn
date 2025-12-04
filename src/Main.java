class Main {

  public static void main(String[] args) {
    Bicycle bike;

    // I abstracted the details of user input error handling into my own
    // InputUtils class.
    try (InputUtils input = new InputUtils()) {
      int cadence = input.getUserInput(
        "Enter the cadence: ",
        new InputUtils.IntegerTransformer(0)
      );
      int startSpeed = input.getUserInput(
        "Enter the speed in MPH: ",
        new InputUtils.IntegerTransformer(0, 60)
      );
      int startGear = input.getUserInput(
        "Enter the starting gear: ",
        new InputUtils.IntegerTransformer(1, 21)
      );
      String type = input.getUserInput(
        "Enter the type of bike: ",
        new InputUtils.StringTransformer()
      );
      String owner = input.getUserInput(
        "Enter the name of the owner of the bike: ",
        new InputUtils.StringTransformer()
      );

      bike = new Bicycle(cadence, startSpeed, startGear, type, owner);

      System.out.println("Here is your bicycle information:");
      System.out.println(bike.getInfo());

      boolean exerciser = input.getUserInput(
        "Do you want to exercise with your bike? ",
        new InputUtils.BooleanTransformer()
      );

      /// Respond to the user based on what they said.
      if (exerciser) {
        if (bike.speed < 5) {
          System.out.println(
            "You may want to go a bit faster. Get those legs pumping!"
          );
        } else {
          System.out.println("That's great! Keep up the good work!");
        }

        System.out.println(
          "If you want a good exercise plan, why don't you try this:"
        );
        System.out.println("Monday: 3 Mi");
        System.out.println("Tuesday - Thursday: 5 Mi");
        System.out.println("Friday 1 Mi");
      }

      if (bike.type.matches("\\s*[Bb][Mm][Xx]\\s*")) {
        System.out.println(
          "It looks like you are an extreme biker! That's awesome!"
        );
      }

      System.out.println("I hope you have a great time with your bike! Bye!");
    }
  }
}
