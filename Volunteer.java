class Volunteer extends Person {
    private int id;
    private String skill;
    private boolean available;
    private boolean busy;

    public Volunteer(int id, String name, String contact, String area, String skill) {
         
    	super(name, contact, area);
        this.id = id;
        this.skill = skill;
        available = true;
        busy = false;
    }

    public int getId() {
        return id;
    }

    public String getSkill() {
        return skill;
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean isBusy() {
        return busy;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setBusy(boolean busy) {
        this.busy = busy;
    }

    @Override
    public void displayInfo() {
        System.out.println("Volunteer ID: " + id);
        System.out.println("Name: " + getName());
        System.out.println("Contact: " + getContact());
        System.out.println("Area: " + getArea());
        System.out.println("Skill: " + skill);
        System.out.println("Available: " + available);
        System.out.println("Assigned to mission: " + busy);
        System.out.println("-------------------------");
    }
}
