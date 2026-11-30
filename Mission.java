import java.util.ArrayList;

class Mission {
    private int id;
    private Incident incident;
    private ArrayList<Volunteer> volunteers;
    private String status;
    private String outcome;

    public Mission(int id, Incident incident) {
        this.id = id;
        this.incident = incident;
        volunteers = new ArrayList<>();
        status = "Pending";
        outcome = "Not completed yet";
    }

    public int getId() {
        return id;
    }

    public Incident getIncident() {
        return incident;
    }

    public String getStatus() {
        return status;
    }

    public ArrayList<Volunteer> getVolunteers() {
        return volunteers;
    }

    public void addVolunteer(Volunteer volunteer) {
        volunteers.add(volunteer);
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public void displayInfo() {
        System.out.println("Mission ID: " + id);
        System.out.println("Incident ID: " + incident.getId());
        System.out.println("Mission Status: " + status);

        System.out.println("Assigned Volunteers:");

        if (volunteers.size() == 0) {
            System.out.println("No volunteers assigned.");
        }

        for (int i = 0; i < volunteers.size(); i++) {
            System.out.println(volunteers.get(i).getName());
        }

        System.out.println("Outcome: " + outcome);
        System.out.println("-------------------------");
    }
}
