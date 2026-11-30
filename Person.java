abstract class Person { 
    private String name;
    private String contact;
    private String area;

    public Person(String name, String contact, String area) {
        this.name = name;
        this.contact = contact;
        this.area = area;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public String getArea() {
        return area;
    }

    public abstract void displayInfo();
}
