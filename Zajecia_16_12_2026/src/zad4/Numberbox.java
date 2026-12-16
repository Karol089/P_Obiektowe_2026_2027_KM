package zad4;

public class Numberbox <T extends Number> {
    private T value;

    public T getValue(){
        return this.value;
    }

    public double square(){
        return Math.pow((double) this.value, 2.0); // to fisnish
    }
}
