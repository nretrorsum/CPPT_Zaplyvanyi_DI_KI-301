package Zaplyvanyi;

import java.io.IOException;

public class ComputerDriver {

    public static void main(String[] args) {
        try {
            Computer computer = new Computer(true);

            computer.startComputer();
            computer.updateRAM(2);
            computer.modelOfCPU();
            computer.updateHardDrive(100);
            computer.installSoftware("GoogleChrome", 500);
            computer.runStressTest();
            computer.checkSystemHealth();
            computer.listRunningPrograms();
            computer.closeProgram("GoogleChrome", 500);
            computer.stopComputer();

            computer.closeLogger();
        } catch (IOException e) {
            throw new RuntimeException("Сталася помилка при записі в файл: " + e.getMessage());
        }
    }
}
