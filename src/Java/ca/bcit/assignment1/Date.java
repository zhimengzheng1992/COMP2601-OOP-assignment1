package ca.bcit.assignment1;

/**
 * @author Zhimeng Zheng - A01448516
 * @version 2025-09-28
 */
public class Date implements  Orderable, Comparable<Date>{



    private static final int JANUARY   = 1;
    private static final int FEBRUARY  = 2;
    private static final int MARCH     = 3;
    private static final int APRIL     = 4;
    private static final int MAY       = 5;
    private static final int JUNE      = 6;
    private static final int JULY      = 7;
    private static final int AUGUST    = 8;
    private static final int SEPTEMBER = 9;
    private static final int OCTOBER   = 10;
    private static final int NOVEMBER  = 11;
    private static final int DECEMBER  = 12;
    private static final int OFFSET_VALUE_FOR_1600S = 6;
    private static final int OFFSET_VALUE_FOR_1700S = 4;
    private static final int OFFSET_VALUE_FOR_1800S = 2;
    private static final int OFFSET_VALUE_FOR_1900S = 0;
    private static final int OFFSET_VALUE_FOR_2000S = 6;
    private static final int OFFSET_VALUE_FOR_2100S = 4;
    private static final String[] DAY_NAMES = {"Saturday", "Sunday", "Monday",
            "Tuesday", "Wednesday", "Thursday", "Friday"};

    private static final int MONTHS_IN_YEAR = 12;
    private static final int DAYS_IN_WEEK = 7;
    private static final int LEAP_YEAR_ADJUSTMENT = 6;
    private static final int QUARTER_DIVISOR = 4;
    private static final int[] MONTH_CODES = {
            /* Jan Feb Mar Apr May Jun Jul Aug Sep Oct Nov Dec */
            1, 4, 4, 0, 2, 5, 0, 3, 6, 1, 4, 6
    };

    static final int CURRENT_YEAR = 2022;

    private final int day;
    private final int month;
    private final int year;

    public Date(final int day, final int month, final int year) {
        if (year == 0) {
            throw new IllegalArgumentException("invalid year");
        }

        if (month < JANUARY || month > DECEMBER) {
            throw new IllegalArgumentException("invalid month");
        }

        int maxDay = getDaysInMonth(month, year);
        if (day < 1 || day > maxDay) {
            throw new IllegalArgumentException("invalid day of the month");
        }

        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public String getYyyyMmDd() {
        return String.format("%04d-%02d-%02d", year, month, day);
    }

    public String getDayOfTheWeek() {
        int yy = year % 100;                 // last two digits of year
        int a = yy / MONTHS_IN_YEAR;         // number of twelves
        int b = yy % MONTHS_IN_YEAR;         // remainder
        int c = b / QUARTER_DIVISOR;         // number of fours
        int m = MONTH_CODES[month - 1];      // month code

        int extra = centuryOffset(year);
        if (isLeapYear(year) && (month == 1 || month == 2)) {
            extra = (extra + LEAP_YEAR_ADJUSTMENT) % DAYS_IN_WEEK;
        }
        int dayOfWeek = (a + b + c + m + extra + day) % DAYS_IN_WEEK;
        return DAY_NAMES[dayOfWeek];
    }

    @Override
    public String toString() {
        return getYyyyMmDd();
    }

    @Override
    public Date next() {

        return plusDays(1);
    }

    @Override
    public Date previous() {
        return plusDays(-1);
    }

    @Override
    public int compareTo(Date o) {
        if (this.year != o.year) {
            return Integer.compare(this.year, o.year);
        }else if( this.month != o.month) {
            return Integer.compare(this.month, o.month);
        } else if (this.day != o.day) {
            return Integer.compare(this.day, o.day);
        } else {
            return 0;
        }
    }

    private static boolean isLeapYear(final int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    private static int getDaysInMonth(final int month, final int year) {
        return switch (month) {
            case JANUARY, MARCH, MAY, JULY, AUGUST, OCTOBER, DECEMBER -> 31;
            case APRIL, JUNE, SEPTEMBER, NOVEMBER -> 30;
            case FEBRUARY -> isLeapYear(year) ? 29 : 28;
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
    }

    private static int centuryOffset(final int year) {
        int century = year / 100;
        return switch (century) {
            case 16 -> OFFSET_VALUE_FOR_1600S;
            case 17 -> OFFSET_VALUE_FOR_1700S;
            case 18 -> OFFSET_VALUE_FOR_1800S;
            case 19 -> OFFSET_VALUE_FOR_1900S;
            case 20 -> OFFSET_VALUE_FOR_2000S;
            case 21 -> OFFSET_VALUE_FOR_2100S;
            default -> throw new IllegalArgumentException("Year out of supported range: " + year);
        };
    }

    private Date plusDays(int delta) {
        int newDay = day + delta;
        int newMonth = month;
        int newYear = year;

        if (newDay > getDaysInMonth(newMonth, newYear)) {
            newDay = 1;
            newMonth++;
            if (newMonth > DECEMBER) {
                newMonth = JANUARY;
                newYear++;
            }
        } else if (newDay < 1) {
            newMonth--;
            if (newMonth < JANUARY) {
                newMonth = DECEMBER;
                newYear--;
            }
            newDay = getDaysInMonth(newMonth, newYear);
        }
        return new Date(newDay, newMonth, newYear);
    }

}
