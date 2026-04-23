package w1d2;

public class MyInteger {
    private int value;

    public MyInteger(int value) {
        this.value = value;
    }

    public MyInteger() {}

    public int intValue() {
        return value;
    }

    public String toString() {
        return String.valueOf(value);
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyInteger)) return false;
        MyInteger other = (MyInteger) obj;
        return this.value == other.value;
    }
}
