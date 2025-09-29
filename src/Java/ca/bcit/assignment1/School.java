package ca.bcit.assignment1;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-29
 */
public class School {
    private final List<Person> personList;

    {
        personList = new ArrayList<>();
    }

    public void register(final Person p) {
        if (p == null) {
            throw new IllegalPersonException("cannot register a non-person");
        }
        personList.add(p);
    }

    public void printRoster(){
        personList.forEach(System.out::println);
    }

    public void printAgesAndYears(){
        Writeable w = (fullName, yearBorn, maxYear) -> {
            for (int year = yearBorn; year <= maxYear; year++) {
                int age = year - yearBorn;
                System.out.println(fullName + ": " + year + " (age " + age + ")");
            }
        };

        for (Person person : personList) {
            String fullName = person.getName().getPrettyName();
            int yearBorn = person.getDateOfBirth().getYear();
            int maxYear = person.isAlive() ? Date.CURRENT_YEAR : person.getDateOfDeath().getYear();

            w.printData(fullName, yearBorn, maxYear);
        }
    }

    public void saveDetails(){
        try (PrintWriter writer = new PrintWriter(new FileWriter("people.txt"))) {
            for (Person person : personList) {
                String fullName = person.getName().getPrettyName();
                String initials = person.getName().getInitials();
                String bornDate = person.getDateOfBirth().getDayOfTheWeek() + " " + person.getDateOfBirth().getYyyyMmDd();

                if (person.isAlive()) {
                    writer.printf("%s (%s) was born on %s.%n", fullName, initials, bornDate);
                } else {
                    String diedDate = person.getDateOfDeath().getDayOfTheWeek() + " " + person.getDateOfDeath().getYyyyMmDd();
                    writer.printf("%s (%s) was born on %s and died on %s.%n",
                            fullName, initials, bornDate, diedDate);
                }
            }
        } catch (IOException e) {
            System.err.println("Error writing to people.txt: " + e.getMessage());
        }
    }
}
