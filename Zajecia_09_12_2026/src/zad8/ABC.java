package zad8;

public class ABC {
    public static void A (){
        B();
    }

    public static void B (){
        C();
    }

    public static void C () throws DataProccessingException {
        throw new DataProccessingException("Critical Data Error In Method C");
    }
}
