class Incident {
    private int id;
    private String type;
    private String location;
    private String description;
    private int affectedPeople;
    private String priority;
    private String skill1;
    private String skill2;
    private String status;

    public Incident(int id, String type, String location,
                    String description, int affectedPeople,
                    String priority, String skill1, String skill2) {

        this.id = id;
        this.type = type;
        this.location = location;
        this.description = description;
        this.affectedPeople = affectedPeople;
        this.priority = priority;
        this.skill1 = skill1;
        this.skill2 = skill2;
        status = "Reported";
    }

    public int getId() {
        return id;
    }

    public String getPriority() {
        return priority;
    }

    public String getSkill1() {
        return skill1;
    }

    public String getSkill2() {
        return skill2;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayInfo() {
        System.out.println("Incident ID: " + id);
        System.out.println("Type: " + type);
        System.out.println("Location: " + location);
        System.out.println("Description: " + description);
        System.out.println("Affected People: " + affectedPeople);
        System.out.println("Priority: " + priority);
        System.out.println("Required Skill 1: " + skill1);
        System.out.println("Required Skill 2: " + skill2);
        System.out.println("Status: " + status);
        System.out.println("-------------------------");
    }
}
