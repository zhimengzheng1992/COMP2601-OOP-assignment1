package ca.bcit.assignment1;

/**
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-29
 */
public class Student extends Person{
    private final String studentNumber;

    public Student(final Date born,final Name name,  final String studentNumber) {
        super(born, name);
        if (studentNumber == null || studentNumber.isBlank() || studentNumber.length() != 9) {
            throw new IllegalPersonException("bad student number");
        }
        this.studentNumber = studentNumber;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    @Override
    public String toString() {
        if (isAlive()) {
            return String.format("%s (student number: %s) was born %s and is still alive", getName().getPrettyName(), studentNumber, getDateOfBirth().getYyyyMmDd());
        } else {
            return String.format("%s (student number: %s) was born %s and died %s", getName().getPrettyName(), studentNumber, getDateOfBirth().getYyyyMmDd(), getDateOfDeath().getYyyyMmDd());
        }
    }



}
