package Zaplyvanyi;

public class HardDrive {
    private int capacity;
    private int freeSpace;

    public HardDrive() {
        this(1000, 500);
    }


    public HardDrive(int capacity, int freeSpace) {
        this.capacity = capacity;
        this.freeSpace = freeSpace;
    }


    public int getCapacity() {
        return capacity;
    }


    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }


    public int getFreeSpace() {
        return freeSpace;
    }

    public void setFreeSpace(int freeSpace) {
        this.freeSpace = freeSpace;
    }
}
