//CREATE MENU WITH OPTIONS 1-4 FOR ADDITION,SUBTRACTION,MULTIPLICATION AND DIVISION USE SWITCH TO PERFORM SELECTED OPERATIONS

public class Exercise5 {
    public static void main(String[] args) {
        int menu = 2;

        switch (menu) {
            case 1:
                System.out.println("Addition operation");
                break;

            case 2:
                System.out.println("Subtraction operation");
                break;

            case 3:
                System.out.println("Multiplication operation");
                break;

            case 4:
                System.out.println("Divison operation");
                break;

            default:
                System.out.println("Invalid operation");
                break;
        }

    }

}
