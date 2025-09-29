package ca.bcit.assignment1;

/**
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-29
 */
public class Person implements Comparable<Person>{
    private Date died;

    private final Date born;
    private final Name name;

    public Person(final Date born, final Name name) {

        if (name == null) {
            throw new IllegalPersonException("invalid name");
        }
        if (born == null) {
            throw new IllegalPersonException("invalid date of birth");
        }

        this.name = name;
        this.born = born;
        this.died = null;
    }

    public Date getDateOfDeath() {
        return died;
    }

    public Date getDateOfBirth() {
        return born;
    }

    public Name getName() {
        return name;
    }

    public void die(Date dateOfDeath) {
        if (dateOfDeath == null) {
            throw new IllegalPersonException("Date of death cannot be null");
        }
        if (died != null) {
            throw new IllegalPersonException("Person is already dead");
        }
        if (dateOfDeath.compareTo(born) < 0) {
            throw new IllegalPersonException("Date of death cannot be before date of birth");
        }
        this.died = dateOfDeath;
    }

    public boolean isAlive() {
        return died == null;
    }
    public int compareTo(Person p) {
        return this.born.compareTo(p.born);
    }

    public String toString() {
        if (isAlive()) {
            return String.format("%s was born %s and is still alive", name.getPrettyName(), born.getYyyyMmDd());
        } else {
            return String.format("%s was born %s and died %s)", name.getPrettyName(), born.getDayOfTheWeek(), died.getDayOfTheWeek());
        }
    }







}
