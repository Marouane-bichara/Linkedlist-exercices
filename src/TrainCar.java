public class TrainCar {
    private String name;
    private String capacity;

    public TrainCar(String name, String capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "TrainCar{" +
                "name='" + name + '\'' +
                ", capacity='" + capacity + '\'' +
                '}';
    }
}
