package zad6;


public class Main {
    public static void main(String[] args) {
        String str1 = "b";
        try {
            int number1 = Integer.parseInt(str1);
        } catch (NumberFormatException e){
            System.out.println("NumberFormatException");
        } catch (RuntimeException e){
            System.out.println("RuntimeException");
        } catch (Exception e) {
            System.out.println("Exception");
        }
        // Wyjątki należy łapać od najbardziej szczegółowego do najogólniejszego
    }
}