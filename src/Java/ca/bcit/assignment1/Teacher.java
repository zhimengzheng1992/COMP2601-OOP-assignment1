package ca.bcit.assignment1;

/**
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-29
 */
public class Teacher extends Person{
    private final String specialty;


    public Teacher(final Date born,final Name name,final String specialty) {
        super(born,name);
        if (specialty.isBlank()) {
            throw new IllegalPersonException("bad specialty");
        }
        this.specialty = specialty;
    }

    public String getSpecialty() {
        return specialty;
    }

    @Override
    public String toString() {
        if (isAlive()) {
            return String.format("%s (specialty: %s) was born %s and is still alive", getName().getPrettyName(), specialty, getDateOfBirth().getYyyyMmDd());
        } else {
            return String.format("%s (specialty: %s) was born %s and died %s", getName().getPrettyName(), specialty, getDateOfBirth().getYyyyMmDd(), getDateOfDeath().getYyyyMmDd());
        }
    }
}
