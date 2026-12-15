package zad8;

public class ABC {
    public static String A (){
        try {
            B();
            return "The process finished succesfully.";
        } catch (DataProccessingException exception) {
            return "Critical data error. Your data structure may require fixing.";
        }

    }

    public static void B () throws DataProccessingException{
        try {
            C();
        } catch (DataProccessingException exception){
            throw exception;
        }

    }

    public static void C () throws DataProccessingException {
        throw new DataProccessingException("Critical Data Error In Method C");
    }
}
