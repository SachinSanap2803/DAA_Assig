import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Room {

    String name;
    int capacity;
    boolean available;

    Room(String name, int capacity, boolean available) {
        this.name = name;
        this.capacity = capacity;
        this.available = available;
    }
}

class Course {

    String name;
    int numStudents;
    int color;         // time slot
    String assignedRoom;

    Course(String name, int numStudents) {
        this.name = name;
        this.numStudents = numStudents;
        this.color = -1;
        this.assignedRoom = "";
    }
}

public class Assig7 {

    // Build Conflict Graph
    public static void buildConflictGraph(Map<String, List<String>> studentCourses,
            Map<String, List<String>> adjList) {

        for (var entry : studentCourses.entrySet()) {
            List<String> courses = entry.getValue();
            for (int i = 0; i < courses.size(); i++) {
                for (int j = i + 1; j < courses.size(); j++) {
                    String c1 = courses.get(i);
                    String c2 = courses.get(j);
                    adjList.get(c1).add(c2);
                    adjList.get(c2).add(c1);
                }
            }
        }
    }

    // Greedy Graph Coloring
    public static void greedyColoring(Map<String, List<String>> adjList, Map<String, Course> courses) {
        List<Map.Entry<String, List<String>>> degreeList = new ArrayList<>(adjList.entrySet());

        degreeList.sort((a, b) -> b.getValue().size() - a.getValue().size());

        int colorCount = 0;

        for (var item : degreeList) {
            String course = item.getKey();
            Set<Integer> usedColors = new HashSet<>();

            for (String neighbor : adjList.get(course)) {
                if (courses.get(neighbor).color != -1) {
                    usedColors.add(courses.get(neighbor).color);
                }
            }

            int color = 0;
            while (usedColors.contains(color)) {
                color++;
            }

            courses.get(course).color = color;
            colorCount = Math.max(colorCount, color + 1);
        }

        System.out.println("\nTotal Exam Slots (Chromatic Number): " + colorCount + "\n");
    }

    // Room Allocation
    public static void allocateRooms(Map<String, Course> courses, List<Room> rooms) {

        Map<Integer, List<String>> slotCourses = new HashMap<>();

        for (var entry : courses.entrySet()) {
            slotCourses.computeIfAbsent(entry.getValue().color, k -> new ArrayList<>())
                    .add(entry.getKey());
        }

        for (var slot : slotCourses.entrySet()) {
            List<String> courseList = slot.getValue();

            courseList.sort((a, b) -> courses.get(b).numStudents - courses.get(a).numStudents);

            for (Room room : rooms) {
                room.available = true;
            }

            for (String cname : courseList) {
                boolean assigned = false;
                for (Room r : rooms) {
                    if (r.available && r.capacity >= courses.get(cname).numStudents) {
                        courses.get(cname).assignedRoom = r.name;
                        r.available = false;
                        assigned = true;
                        break;
                    }
                }
                if (!assigned) {
                    courses.get(cname).assignedRoom = "Not Available";
                }
            }
        }
    }

    // Display Timetable
    public static void displayTimetable(Map<String, Course> courses) {
        System.out.printf("%-10s %-15s %-10s\n", "Course", "Time Slot", "Room");
        System.out.println("-----------------------------------------");

        for (var entry : courses.entrySet()) {
            Course c = entry.getValue();
            System.out.printf("%-10s %-15s %-10s\n",
                    entry.getKey(),
                    "Slot " + (c.color + 1),
                    c.assignedRoom);
        }
    }

    public static void main(String[] args) {

        // Student -> Courses
        Map<String, List<String>> studentCourses = new HashMap<>();
        studentCourses.put("S1", Arrays.asList("C1", "C2"));
        studentCourses.put("S2", Arrays.asList("C2", "C3"));
        studentCourses.put("S3", Arrays.asList("C1", "C3"));
        studentCourses.put("S4", Arrays.asList("C4"));

        // Course -> Students Count
        Map<String, Course> courses = new HashMap<>();
        courses.put("C1", new Course("C1", 90));
        courses.put("C2", new Course("C2", 70));
        courses.put("C3", new Course("C3", 50));
        courses.put("C4", new Course("C4", 40));

        // Rooms
        List<Room> rooms = new ArrayList<>();
        rooms.add(new Room("R1", 100, true));
        rooms.add(new Room("R2", 80, true));
        rooms.add(new Room("R3", 50, true));

        // Build graph
        Map<String, List<String>> adjList = new HashMap<>();
        for (String c : courses.keySet()) {
            adjList.put(c, new ArrayList<>());
        }

        buildConflictGraph(studentCourses, adjList);

        // Color the graph
        greedyColoring(adjList, courses);

        // Assign rooms
        allocateRooms(courses, rooms);

        // Display timetable
        displayTimetable(courses);
    }
}