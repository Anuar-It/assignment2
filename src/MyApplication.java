
import models.*;

import java.util.ArrayList;
import java.util.Collections;

public class MyApplication {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("John", "Lennon", "Manager", 27045.78));
        people.add(new Employee("George", "Harrison", "Developer", 50000.00));
        people.add(new Student("Ringo", "Starr", 2.5));
        people.add(new Student("Paul", "McCartney", 3.5));

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            if (person instanceof Student) {
                System.out.println("Student: " + person.getId() + ". " +
                        person.getName() + " " + person.getSurname() + " earns " +
                        String.format("%.2f", person.getPaymentAmount()) + " tenge");
            } else if (person instanceof Employee) {
                System.out.println("Employee: " + person.getId() + ". " +
                        person.getName() + " " + person.getSurname() + " earns " +
                        String.format("%.2f", person.getPaymentAmount()) + " tenge");
            }
        }
    }
}