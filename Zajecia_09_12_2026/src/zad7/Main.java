package zad7;


public class Main {
    public static void main(String[] args) {

        String[] strs = {"21", "error"};

        for (int i = 0; i < 3; i++) {
            try {
                int number = test(strs, i);
                System.out.println("Position succesfully converted to an intager.\n");;
            } catch (NumberFormatException exception) {
                System.out.println("The position does not represent a number.\n");
            } catch (IndexOutOfBoundsException exception){
                System.out.println("The given index is outside the bounds of the array.\n");
            }

        }

    }

    public static int test (String[] strs, int index) {
        return Integer.parseInt(strs[index]);
    }
}