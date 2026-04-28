class Customer {
    int id;
    String name;
    String address;
    int unitsConsumed;

    public Customer(int id, String name, String address, int unitsConsumed) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.unitsConsumed = unitsConsumed;
    }

    public String toString() {
        return id + "," + name + "," + address + "," + unitsConsumed;
    }
}