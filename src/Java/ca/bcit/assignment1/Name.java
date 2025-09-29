package ca.bcit.assignment1;

/**
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-28
 */
public class Name {
    private final String first;
    private final String last;


    public Name(final String first, final String last) {

        if(first == null || first.isBlank()) {
            throw new IllegalArgumentException("invalid first name");
        }
        if(last == null || last.isBlank()) {
            throw new IllegalArgumentException("invalid last name");
        }
        this.first = first;
        this.last = last;
    }

    public String getPrettyName() {
        return capitalize(first) +  " " + capitalize(last);
    }
    public String getInitials() {
        return Character.toUpperCase(first.charAt(0)) + "." + Character.toUpperCase(last.charAt(0)) + ".";
    }



    private String capitalize(final String str) {
        if (str.length() == 1) {
            return str.toUpperCase();
        }
        return str.toUpperCase().charAt(0) + str.toLowerCase().substring(1);
    }

}
