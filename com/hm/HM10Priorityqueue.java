package com.hm;

import java.util.*;

class Student {
    String name;
    int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class HM10Priorityqueue {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();
            sc.nextLine(); // consume newline
            students.add(new Student(name, marks));
        }

        // Min-heap to keep top 3 scorers
        PriorityQueue<Student> pq = new PriorityQueue<>(3, Comparator.comparingInt(s -> s.marks));

        for (Student s : students) {
            pq.offer(s);
            if (pq.size() > 3) {
                pq.poll(); // remove lowest marks
            }
        }

        // Extract top 3 scorers in descending order
        List<Student> topScorers = new ArrayList<>();
        while (!pq.isEmpty()) {
            topScorers.add(pq.poll());
        }
        Collections.reverse(topScorers);

        System.out.println("\nTop 3 Scorers:");
        for (Student s : topScorers) {
            System.out.println("Name: " + s.name + ", Marks: " + s.marks);
        }

        sc.close();
    }
}
