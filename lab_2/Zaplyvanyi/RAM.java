package Zaplyvanyi;

public class RAM {
    private int capacity;

    public RAM() {
        this(8);
    }

    public RAM(int capacity) {
        this.capacity = capacity;
    }

    public void addCapacity(int amount) {
        this.capacity += amount;
    }


    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}