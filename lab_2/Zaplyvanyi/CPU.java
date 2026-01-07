package Zaplyvanyi;

public class CPU {
    private String model;
    private double frequency;
    private int cores;


    public CPU(String model, double frequency, int cores) {
        this.model = model;
        this.frequency = frequency;
        this.cores = cores;
    }


    public String getModel() {
        return model;
    }


    public void setModel(String model) {
        this.model = model;
    }


    public double getFrequency() {
        return frequency;
    }


    public void setFrequency(double frequency) {
        this.frequency = frequency;
    }


    public int getCores() {
        return cores;
    }


    public void setCores(int cores) {
        this.cores = cores;
    }
}