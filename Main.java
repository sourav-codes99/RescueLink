import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Volunteer> volunteers = new ArrayList<>();
    static ArrayList<Incident> incidents = new ArrayList<>();
    static ArrayList<Mission> missions = new ArrayList<>();
    static ArrayList<ReliefItem> items = new ArrayList<>();
    static ArrayList<SupplyIssue> supplyRecords = new ArrayList<>();

    static int volunteerId = 1;
    static int incidentId = 1;
    static int missionId = 1;
    static int itemId = 1;


  

    public static String input(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    public static int inputNumber(String message) {
        while (true) {
            try {
                System.out.print(message);
                int number = Integer.parseInt(sc.nextLine());
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }


    public static Volunteer findVolunteer(int id) {
        for (Volunteer v : volunteers) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }

    public static Incident findIncident(int id) {
        for (Incident i : incidents) {
            if (i.getId() == id) {
                return i;
            }
        }
        return null;
    }

    public static Mission findMission(int id) {
        for (Mission m : missions) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    public static ReliefItem findItem(int id) {
        for (ReliefItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
 

    public static void addVolunteer() {
        System.out.println("\n--- Register Volunteer ---");

        String name = input("Enter name: ");
        String contact = input("Enter contact: ");
        String area = input("Enter area: ");
        String skill = input("Enter skill (Swimming/First Aid/Logistics/Relief Distribution): ");

        Volunteer v = new Volunteer(
            volunteerId, name, contact, area, skill
        );

        volunteers.add(v);

        System.out.println("Volunteer registered successfully.");
        System.out.println("Volunteer ID: " + volunteerId);

        volunteerId++;
    }

    public static void showVolunteers() {
        System.out.println("\n--- Volunteer List ---");

        if (volunteers.size() == 0) {
            System.out.println("No volunteers registered.");
            return;
        }

        for (Volunteer v : volunteers) {
            v.displayInfo();
        }
    }



    public static void addIncident() {
        System.out.println("\n--- Report New Incident ---");

        String type = input("Enter incident type: ");
        String location = input("Enter location: ");
        String description = input("Enter description: ");

        int affected = inputNumber("Enter number of affected people: ");

        if (affected <= 0 || location.trim().isEmpty()) {
            System.out.println("Invalid incident information.");
            return;
        }

        String priority = input("Enter priority (High/Medium/Low): ");

        if (!priority.equalsIgnoreCase("High")
                && !priority.equalsIgnoreCase("Medium")
                && !priority.equalsIgnoreCase("Low")) {
            System.out.println("Invalid priority.");
            return;
        }

        String skill1 = input("Enter required skill 1: ");
        String skill2 = input("Enter required skill 2 (or None): ");

        Incident incident = new Incident(
            incidentId, type, location, description,
            affected, priority, skill1, skill2
        );

        incidents.add(incident);

        System.out.println("Incident reported successfully.");
        System.out.println("Incident ID: " + incidentId);

        incidentId++;
    }

    public static void showIncidents() {
        System.out.println("\n--- Incident List ---");

        if (incidents.size() == 0) {
            System.out.println("No incidents reported.");
            return;
        }

        for (Incident i : incidents) {
            i.displayInfo();
        }
    }


    public static void createMission() {
        System.out.println("\n--- Create Mission ---");

        int id = inputNumber("Enter incident ID: ");

        Incident incident = findIncident(id);

        if (incident == null) {
            System.out.println("Incident not found.");
            return;
        }

        if (incident.getStatus().equals("Resolved")) {
            System.out.println("This incident is already resolved.");
            return;
        }
        
        for (Mission m : missions) {
            if (m.getIncident().getId() == id) {
                System.out.println("A mission already exists for this incident.");
                return;
            }
        }

        Mission mission = new Mission(missionId, incident);
        missions.add(mission);

        System.out.println("Mission created successfully.");
        System.out.println("Mission ID: " + missionId);

        missionId++;
    }

    public static void assignVolunteer() {
        System.out.println("\n--- Assign Volunteer ---");

        int mId = inputNumber("Enter mission ID: ");
        Mission mission = findMission(mId);

        if (mission == null) {
            System.out.println("Mission not found.");
            return;
        }

        if (mission.getStatus().equals("In Progress")
                || mission.getStatus().equals("Completed")) {
            System.out.println("You cannot assign volunteers now.");
            return;
        }

        int vId = inputNumber("Enter volunteer ID: ");
        Volunteer volunteer = findVolunteer(vId);

        if (volunteer == null) {
            System.out.println("Volunteer not found.");
            return;
        }

        if (!volunteer.isAvailable() || volunteer.isBusy()) {
            System.out.println("Volunteer is not available.");
            return;
        }

        if (mission.getVolunteers().contains(volunteer)) {
            System.out.println("Volunteer is already assigned.");
            return;
        }

        mission.addVolunteer(volunteer);
        volunteer.setBusy(true);

        mission.setStatus("Assigned");
        mission.getIncident().setStatus("Assigned");

        System.out.println("Volunteer assigned successfully.");
    }


    
    public static boolean checkSkills(Mission mission) {

        boolean skill1Found = false;
        boolean skill2Found = false;

        for (Volunteer v : mission.getVolunteers()) {

            if (v.getSkill().equalsIgnoreCase(mission.getIncident().getSkill1())) {
                skill1Found = true;
            }

            if (mission.getIncident().getSkill2().equalsIgnoreCase("None")
                    || v.getSkill().equalsIgnoreCase(
                    mission.getIncident().getSkill2())) {
                skill2Found = true;
            }
        }

        return skill1Found && skill2Found;
    }


    public static void startMission() {
        System.out.println("\n--- Start Mission ---");

        int id = inputNumber("Enter mission ID: ");
        Mission mission = findMission(id);

        if (mission == null) {
            System.out.println("Mission not found.");
            return;
        }

        if (!mission.getStatus().equals("Assigned")) {
            System.out.println("Mission must be assigned before starting.");
            return;
        }

        if (!checkSkills(mission)) {
            System.out.println("The team does not have all required skills.");
            return;
        }

        mission.setStatus("In Progress");
        mission.getIncident().setStatus("In Progress");

        System.out.println("Mission started successfully.");
    }


    public static void completeMission() {
        System.out.println("\n--- Complete Mission ---");

        int id = inputNumber("Enter mission ID: ");
        Mission mission = findMission(id);

        if (mission == null) {
            System.out.println("Mission not found.");
            return;
        }

        if (!mission.getStatus().equals("In Progress")) {
            System.out.println("Only ongoing missions can be completed.");
            return;
        }

        String outcome = input("Enter mission outcome: ");

        mission.setOutcome(outcome);
        mission.setStatus("Completed");

        mission.getIncident().setStatus("Resolved");

        for (Volunteer v : mission.getVolunteers()) {
            v.setBusy(false);
        }

        System.out.println("Mission completed successfully.");
        System.out.println("Incident resolved.");
        System.out.println("Volunteers are now released.");
    }


    public static void showMissions() {
        System.out.println("\n--- Mission List ---");

        if (missions.size() == 0) {
            System.out.println("No missions created.");
            return;
        }

        for (Mission m : missions) {
            m.displayInfo();
        }
    }


    public static void addItem() {
        System.out.println("\n--- Add Relief Item ---");

        String name = input("Enter item name: ");
        int quantity = inputNumber("Enter quantity: ");
        int limit = inputNumber("Enter low-stock limit: ");

        if (quantity < 0 || limit < 0) {
            System.out.println("Quantity cannot be negative.");
            return;
        }

        ReliefItem item = new ReliefItem( itemId, name, quantity, limit );

        items.add(item);

        System.out.println("Item added successfully.");
        System.out.println("Item ID: " + itemId);

        itemId++;
    }

    public static void increaseStock() {
        System.out.println("\n--- Increase Stock ---");

        int id = inputNumber("Enter item ID: ");
        ReliefItem item = findItem(id);

        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        int amount = inputNumber("Enter additional quantity: ");

        if (amount <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        item.addStock(amount);

        System.out.println("Stock updated successfully.");
    }

    public static void showInventory() {
        System.out.println("\n--- Relief Inventory ---");

        if (items.size() == 0) {
            System.out.println("No items available.");
            return;
        }

        for (ReliefItem item : items) {
            item.displayInfo();
        }
    }

    public static void issueSupply() {
        System.out.println("\n--- Issue Relief Supply ---");

        int mId = inputNumber("Enter mission ID: ");
        Mission mission = findMission(mId);

        if (mission == null) {
            System.out.println("Mission not found.");
            return;
        }

        if (!mission.getStatus().equals("Assigned")
                && !mission.getStatus().equals("In Progress")) {
            System.out.println("Supplies can only be issued to assigned or ongoing missions.");
            return;
        }

        int iId = inputNumber("Enter item ID: ");
        ReliefItem item = findItem(iId);

        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        int amount = inputNumber("Enter quantity to issue: ");

        if (item.issueStock(amount)) {

            SupplyIssue record = new SupplyIssue(
                mId, item.getName(), amount
            );

            supplyRecords.add(record);

            System.out.println("Supply issued successfully.");

        } else {
            System.out.println("Not enough stock or invalid quantity.");
        }
    }

    public static void showSupplyRecords() {
        System.out.println("\n--- Supply Issue Records ---");

        if (supplyRecords.size() == 0) {
            System.out.println("No supply records found.");
            return;
        }

        for (SupplyIssue record : supplyRecords) {
            record.displayInfo();
        }
    }


    public static void situationReport() {

        int reported = 0;
        int assigned = 0;
        int ongoing = 0;
        int resolved = 0;

        int pendingMissions = 0;
        int completedMissions = 0;

        int availableVolunteers = 0;
        int busyVolunteers = 0;

        System.out.println("\n========== SITUATION REPORT ==========");

        for (Incident i : incidents) {

            if (i.getStatus().equals("Reported")) {
                reported++;
            } else if (i.getStatus().equals("Assigned")) {
                assigned++;
            } else if (i.getStatus().equals("In Progress")) {
                ongoing++;
            } else if (i.getStatus().equals("Resolved")) {
                resolved++;
            }
        }

        for (Mission m : missions) {

            if (m.getStatus().equals("Pending")) {
                pendingMissions++;
            } else if (m.getStatus().equals("Completed")) {
                completedMissions++;
            }
        }

        for (Volunteer v : volunteers) {

            if (v.isAvailable() && !v.isBusy()) {
                availableVolunteers++;
            }

            if (v.isBusy()) {
                busyVolunteers++;
            }
        }

        System.out.println("\nINCIDENTS");
        System.out.println("Total Incidents: " + incidents.size());
        System.out.println("Reported: " + reported);
        System.out.println("Assigned: " + assigned);
        System.out.println("In Progress: " + ongoing);
        System.out.println("Resolved: " + resolved);

        System.out.println("\nVOLUNTEERS");
        System.out.println("Total Volunteers: " + volunteers.size());
        System.out.println("Available: " + availableVolunteers);
        System.out.println("Assigned: " + busyVolunteers);

        System.out.println("\nMISSIONS");
        System.out.println("Total Missions: " + missions.size());
        System.out.println("Pending: " + pendingMissions);
        System.out.println("Completed: " + completedMissions);

        System.out.println("\nINVENTORY");

        for (ReliefItem item : items) {
            System.out.println(item.getName() + ": " + item.getQuantity());

            if (item.getQuantity() <= item.getLowStockLimit()) {
                System.out.println("WARNING: " + item.getName() + " is low in stock.");
            }
        }

        System.out.println("=====================================");
    }


    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("       RESCUELINK SYSTEM");
            System.out.println("================================");
            System.out.println("1. Volunteer Management");
            System.out.println("2. Incident Management");
            System.out.println("3. Mission Management");
            System.out.println("4. Relief Inventory");
            System.out.println("5. Situation Report");
            System.out.println("6. Supply Issue Records");
            System.out.println("0. Exit");

            choice = inputNumber("Enter your choice: ");

            switch (choice) {

                case 1:
                    System.out.println("\n1. Register Volunteer");
                    System.out.println("2. View Volunteers");

                    int vChoice = inputNumber("Enter choice: ");

                    if (vChoice == 1) {
                        addVolunteer();
                    } else if (vChoice == 2) {
                        showVolunteers();
                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;

                case 2:
                    System.out.println("\n1. Report New Incident");
                    System.out.println("2. View Incidents");

                    int iChoice = inputNumber("Enter choice: ");

                    if (iChoice == 1) {
                        addIncident();
                    } else if (iChoice == 2) {
                        showIncidents();
                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;

                case 3:
                    System.out.println("\n1. Create Mission");
                    System.out.println("2. Assign Volunteer");
                    System.out.println("3. Start Mission");
                    System.out.println("4. Complete Mission");
                    System.out.println("5. View Missions");

                    int mChoice = inputNumber("Enter choice: ");

                    if (mChoice == 1) {
                        createMission();
                    } else if (mChoice == 2) {
                        assignVolunteer();
                    } else if (mChoice == 3) {
                        startMission();
                    } else if (mChoice == 4) {
                        completeMission();
                    } else if (mChoice == 5) {
                        showMissions();
                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;

                case 4:
                    System.out.println("\n1. Add Relief Item");
                    System.out.println("2. Increase Stock");
                    System.out.println("3. View Inventory");
                    System.out.println("4. Issue Supply");

                    int rChoice = inputNumber("Enter choice: ");

                    if (rChoice == 1) {
                        addItem();
                    } else if (rChoice == 2) {
                        increaseStock();
                    } else if (rChoice == 3) {
                        showInventory();
                    } else if (rChoice == 4) {
                        issueSupply();
                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;

                case 5:
                    situationReport();
                    break;

                case 6:
                    showSupplyRecords();
                    break;

                case 0:
                    System.out.println("Thank you for using RescueLink.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
