import java.util.*;

/**
 * TwoLiftSystem.java
 * -------------------
 * A simple simulation of a building with two lifts operating together.
 *
 * Features:
 *  - Building has configurable number of floors.
 *  - Two lifts (A and B) move independently.
 *  - Each new request is automatically assigned to the nearest available lift.
 *  - Shows live movement of lifts floor-by-floor.
 *
 * Author: Apurva Shivam
 * Version: 1.0
 */

class Lift {
    String name;
    int currentFloor;
    boolean busy;

    public Lift(String name, int startFloor) {
        this.name = name;
        this.currentFloor = startFloor;
        this.busy = false;
    }

    public void moveTo(int targetFloor) {
        System.out.println("\nLift " + name + " moving from floor " + currentFloor + " to " + targetFloor);
        busy = true;

        while (currentFloor != targetFloor) {
            if (currentFloor < targetFloor)
                currentFloor++;
            else
                currentFloor--;
            System.out.println("Lift " + name + " at floor " + currentFloor);
            try { Thread.sleep(400); } catch (InterruptedException e) { }
        }

        System.out.println("Lift " + name + " reached floor " + targetFloor + ".");
        busy = false;
    }
}

public class TwoLiftSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== TWO LIFT CONTROL SYSTEM =====");
        System.out.print("Enter total number of floors in the building: ");
        int totalFloors = sc.nextInt();

        Lift liftA = new Lift("A", 0);
        Lift liftB = new Lift("B", totalFloors - 1);

        while (true) {
            System.out.println("\n-----------------------------------");
            System.out.println("Lift A at floor: " + liftA.currentFloor + (liftA.busy ? " (busy)" : ""));
            System.out.println("Lift B at floor: " + liftB.currentFloor + (liftB.busy ? " (busy)" : ""));
            System.out.println("-----------------------------------");
            System.out.print("Enter requested floor (or -1 to exit): ");
            int requestFloor = sc.nextInt();

            if (requestFloor == -1) {
                System.out.println("System shutting down...");
                break;
            }

            if (requestFloor < 0 || requestFloor >= totalFloors) {
                System.out.println("Invalid floor. Try again!");
                continue;
            }

            // Calculate which lift is closer
            int distanceA = Math.abs(liftA.currentFloor - requestFloor);
            int distanceB = Math.abs(liftB.currentFloor - requestFloor);

            // Assign the request
            if (!liftA.busy && (distanceA <= distanceB || liftB.busy)) {
                System.out.println("Request assigned to Lift A.");
                new Thread(() -> liftA.moveTo(requestFloor)).start();
            } else if (!liftB.busy) {
                System.out.println("Request assigned to Lift B.");
                new Thread(() -> liftB.moveTo(requestFloor)).start();
            } else {
                System.out.println("Both lifts are busy. Please wait...");
            }
        }

        sc.close();
    }
}
