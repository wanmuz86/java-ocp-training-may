//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
      int score = 75;

      // If - else scenario
      if (score >= 50){
          System.out.println("Pass");
      }
      else {
          System.out.println("Fail");
      }

      // If, else, else if

        if (score >= 80){
            System.out.println("Grade A");
        }
        else if (score >= 65){
            System.out.println("Grade B");
        } else if (score >= 50) {
            System.out.println("Grade C");
        }
        else {
            System.out.println("Fail");
        }

        // Example with switch - case

        int day = 2;
        // Cannot use conditional case with comparative operator > (if else)
        // Can use string but it is case sensitive Hello vs HELLO two different things
        // Practically either number or character
        switch (day) {
            case 1:
                System.out.println("Monday");
                // If the break is removed, it will go to the next case
                // Until it find the next break
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Invalid Day");
        }
        // For loop demo
        // For loop with list (iterator) -> Day 3
        for (int i = 1; i <= 5; i++){
            System.out.println("Student "+i);
        }


        // While loop
        int count = 1;
        while (count <= 5) {
            System.out.println("Processing "+count);
            count++;
        }

        // do-while will at least run once even if it does not fulfill the condition
        do {
            System.out.println("Do while loop "+count);
        }
        while (count <= 5);

        // Enhance for-loop (for each)
        int[] scores = {10,20,50,90,100};

        for (int i : scores){
            System.out.println(i);

        }

        // break example
        System.out.println("==== Break Example ====");
        for (int i = 1; i <= 10 ; i++){
            if (i== 5){
                break;
            }
            System.out.println(i);
        }

        // continue example
        System.out.println("==== Continue Example ====");
        for (int i = 1; i <=10; i++){
            if (i==5){
                continue;
            }
            System.out.println(i);
        }
    }


}