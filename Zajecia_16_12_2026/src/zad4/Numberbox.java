package zad4;

public class Numberbox <T extends Number> {
    private T value;

    public Numberbox(T value) {
        this.value = value;
    }

    public T getValue(){
        return this.value;
    }

    public double doubleValue(){
        return (this.value.doubleValue()) * 2;
    }

    public double square(){
        return this.value.doubleValue() * this.value.doubleValue();
    }
}
