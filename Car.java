public class Car extends Vehicle {
    public int numWheel = 4;
    Car() {
        System.out.println("Car is created");
    }
    public void setNumWheel() {
        this.numWheel = numWheel;
    }
    public int getNumWheel() {
        return numWheel;
    }
    public void drift() {
        System.out.println("Car is drifting");
    }
    public void honk() {
        System.out.println("Car is honking");
    }
}
