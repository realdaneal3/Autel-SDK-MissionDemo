package io.netty.handler.codec;

import io.netty.util.AsciiString;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import java.util.BitSet;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* loaded from: expose-release.aar:classes.jar:io/netty/handler/codec/DateFormatter.class */
public final class DateFormatter {
    private static final BitSet DELIMITERS;
    private static final String[] DAY_OF_WEEK_TO_SHORT_NAME;
    private static final String[] CALENDAR_MONTH_TO_SHORT_NAME;
    private static final FastThreadLocal<DateFormatter> INSTANCES;
    private final GregorianCalendar cal;
    private final StringBuilder sb;
    private boolean timeFound;
    private int hours;
    private int minutes;
    private int seconds;
    private boolean dayOfMonthFound;
    private int dayOfMonth;
    private boolean monthFound;
    private int month;
    private boolean yearFound;
    private int year;

    public static Date parseHttpDate(CharSequence charSequence) {
        return parseHttpDate(charSequence, 0, charSequence.length());
    }

    public static Date parseHttpDate(CharSequence charSequence, int i, int i2) {
        int i3 = i2 - i;
        if (i3 == 0) {
            return null;
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("Can't have end < start");
        }
        if (i3 <= 64) {
            return formatter().parse0((CharSequence) ObjectUtil.checkNotNull(charSequence, "txt"), i, i2);
        }
        throw new IllegalArgumentException("Can't parse more than 64 chars,looks like a user error or a malformed header");
    }

    public static String format(Date date) {
        return formatter().format0((Date) ObjectUtil.checkNotNull(date, "date"));
    }

    public static StringBuilder append(Date date, StringBuilder sb) {
        return formatter().append0((Date) ObjectUtil.checkNotNull(date, "date"), (StringBuilder) ObjectUtil.checkNotNull(sb, "sb"));
    }

    private static DateFormatter formatter() {
        DateFormatter dateFormatter = INSTANCES.get();
        dateFormatter.reset();
        return dateFormatter;
    }

    private static boolean isDelim(char c) {
        return DELIMITERS.get(c);
    }

    private static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private static int getNumericalValue(char c) {
        return c - '0';
    }

    private DateFormatter() {
        this.cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        this.sb = new StringBuilder(29);
        reset();
    }

    private boolean tryParseTime(CharSequence charSequence, int i, int i2) {
        int i3 = i2 - i;
        if (i3 < 5 || i3 > 8) {
            return false;
        }
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = 0;
        int numericalValue = 0;
        int i8 = 0;
        while (i < i2) {
            char cCharAt = charSequence.charAt(i);
            if (isDigit(cCharAt)) {
                numericalValue = (numericalValue * 10) + getNumericalValue(cCharAt);
                int i9 = i8 + 1;
                i8 = i9;
                if (i9 > 2) {
                    return false;
                }
            } else {
                if (cCharAt != ':' || i8 == 0) {
                    return false;
                }
                if (i7 == 0) {
                    i4 = numericalValue;
                } else {
                    if (i7 != 1) {
                        return false;
                    }
                    i5 = numericalValue;
                }
                numericalValue = 0;
                i7++;
                i8 = 0;
            }
            i++;
        }
        if (i8 > 0) {
            i6 = numericalValue;
        }
        if (i4 < 0 || i5 < 0 || i6 < 0) {
            return false;
        }
        this.hours = i4;
        this.minutes = i5;
        this.seconds = i6;
        return true;
    }

    private boolean tryParseDayOfMonth(CharSequence charSequence, int i, int i2) {
        int i3 = i2 - i;
        if (i3 == 1) {
            char cCharAt = charSequence.charAt(i);
            if (!isDigit(cCharAt)) {
                return false;
            }
            this.dayOfMonth = getNumericalValue(cCharAt);
            return true;
        }
        if (i3 != 2) {
            return false;
        }
        char cCharAt2 = charSequence.charAt(i);
        char cCharAt3 = charSequence.charAt(i + 1);
        if (!isDigit(cCharAt2) || !isDigit(cCharAt3)) {
            return false;
        }
        this.dayOfMonth = (getNumericalValue(cCharAt2) * 10) + getNumericalValue(cCharAt3);
        return true;
    }

    private static boolean matchMonth(String str, CharSequence charSequence, int i) {
        return AsciiString.regionMatchesAscii(str, true, 0, charSequence, i, 3);
    }

    private boolean tryParseMonth(CharSequence charSequence, int i, int i2) {
        if (i2 - i != 3) {
            return false;
        }
        if (matchMonth("Jan", charSequence, i)) {
            this.month = 0;
            return true;
        }
        if (matchMonth("Feb", charSequence, i)) {
            this.month = 1;
            return true;
        }
        if (matchMonth("Mar", charSequence, i)) {
            this.month = 2;
            return true;
        }
        if (matchMonth("Apr", charSequence, i)) {
            this.month = 3;
            return true;
        }
        if (matchMonth("May", charSequence, i)) {
            this.month = 4;
            return true;
        }
        if (matchMonth("Jun", charSequence, i)) {
            this.month = 5;
            return true;
        }
        if (matchMonth("Jul", charSequence, i)) {
            this.month = 6;
            return true;
        }
        if (matchMonth("Aug", charSequence, i)) {
            this.month = 7;
            return true;
        }
        if (matchMonth("Sep", charSequence, i)) {
            this.month = 8;
            return true;
        }
        if (matchMonth("Oct", charSequence, i)) {
            this.month = 9;
            return true;
        }
        if (matchMonth("Nov", charSequence, i)) {
            this.month = 10;
            return true;
        }
        if (!matchMonth("Dec", charSequence, i)) {
            return false;
        }
        this.month = 11;
        return true;
    }

    private boolean tryParseYear(CharSequence charSequence, int i, int i2) {
        int i3 = i2 - i;
        if (i3 == 2) {
            char cCharAt = charSequence.charAt(i);
            char cCharAt2 = charSequence.charAt(i + 1);
            if (!isDigit(cCharAt) || !isDigit(cCharAt2)) {
                return false;
            }
            this.year = (getNumericalValue(cCharAt) * 10) + getNumericalValue(cCharAt2);
            return true;
        }
        if (i3 != 4) {
            return false;
        }
        char cCharAt3 = charSequence.charAt(i);
        char cCharAt4 = charSequence.charAt(i + 1);
        char cCharAt5 = charSequence.charAt(i + 2);
        char cCharAt6 = charSequence.charAt(i + 3);
        if (!isDigit(cCharAt3) || !isDigit(cCharAt4) || !isDigit(cCharAt5) || !isDigit(cCharAt6)) {
            return false;
        }
        this.year = (getNumericalValue(cCharAt5) * 10) + (getNumericalValue(cCharAt4) * 100) + (getNumericalValue(cCharAt3) * 1000) + getNumericalValue(cCharAt6);
        return true;
    }

    private boolean parseToken(CharSequence charSequence, int i, int i2) {
        if (!this.timeFound) {
            boolean zTryParseTime = tryParseTime(charSequence, i, i2);
            this.timeFound = zTryParseTime;
            if (zTryParseTime) {
                return this.dayOfMonthFound && this.monthFound && this.yearFound;
            }
        }
        if (!this.dayOfMonthFound) {
            boolean zTryParseDayOfMonth = tryParseDayOfMonth(charSequence, i, i2);
            this.dayOfMonthFound = zTryParseDayOfMonth;
            if (zTryParseDayOfMonth) {
                return this.timeFound && this.monthFound && this.yearFound;
            }
        }
        if (!this.monthFound) {
            boolean zTryParseMonth = tryParseMonth(charSequence, i, i2);
            this.monthFound = zTryParseMonth;
            if (zTryParseMonth) {
                return this.timeFound && this.dayOfMonthFound && this.yearFound;
            }
        }
        if (!this.yearFound) {
            this.yearFound = tryParseYear(charSequence, i, i2);
        }
        return this.timeFound && this.dayOfMonthFound && this.monthFound && this.yearFound;
    }

    private Date parse0(CharSequence charSequence, int i, int i2) {
        if (parse1(charSequence, i, i2) && normalizeAndValidate()) {
            return computeDate();
        }
        return null;
    }

    private boolean parse1(CharSequence charSequence, int i, int i2) {
        int i3 = -1;
        while (i < i2) {
            if (isDelim(charSequence.charAt(i))) {
                if (i3 == -1) {
                    continue;
                } else {
                    if (parseToken(charSequence, i3, i)) {
                        return true;
                    }
                    i3 = -1;
                }
            } else if (i3 == -1) {
                i3 = i;
            }
            i++;
        }
        if (i3 != -1) {
            if (parseToken(charSequence, i3, charSequence.length())) {
                return true;
            }
        }
        return false;
    }

    private boolean normalizeAndValidate() {
        int i = this.dayOfMonth;
        if (i < 1 || i > 31 || this.hours > 23 || this.minutes > 59 || this.seconds > 59) {
            return false;
        }
        int i2 = this.year;
        if (i2 >= 70 && i2 <= 99) {
            this.year = i2 + 1900;
            return true;
        }
        if (i2 < 0 || i2 >= 70) {
            return i2 >= 1601;
        }
        this.year = i2 + 2000;
        return true;
    }

    private Date computeDate() {
        this.cal.set(5, this.dayOfMonth);
        this.cal.set(2, this.month);
        this.cal.set(1, this.year);
        this.cal.set(11, this.hours);
        this.cal.set(12, this.minutes);
        this.cal.set(13, this.seconds);
        return this.cal.getTime();
    }

    private String format0(Date date) {
        append0(date, this.sb);
        return this.sb.toString();
    }

    private StringBuilder append0(Date date, StringBuilder sb) {
        this.cal.setTime(date);
        sb.append(DAY_OF_WEEK_TO_SHORT_NAME[this.cal.get(7) - 1]).append(", ");
        sb.append(this.cal.get(5)).append(' ');
        sb.append(CALENDAR_MONTH_TO_SHORT_NAME[this.cal.get(2)]).append(' ');
        sb.append(this.cal.get(1)).append(' ');
        appendZeroLeftPadded(this.cal.get(11), sb).append(':');
        appendZeroLeftPadded(this.cal.get(12), sb).append(':');
        return appendZeroLeftPadded(this.cal.get(13), sb).append(" GMT");
    }

    private static StringBuilder appendZeroLeftPadded(int i, StringBuilder sb) {
        if (i < 10) {
            sb.append('0');
        }
        return sb.append(i);
    }

    static {
        BitSet bitSet = new BitSet();
        DELIMITERS = bitSet;
        bitSet.set(9);
        char c = ' ';
        while (true) {
            char c2 = c;
            if (c2 > '/') {
                break;
            }
            DELIMITERS.set(c2);
            c = (char) (c2 + 1);
        }
        char c3 = ';';
        while (true) {
            char c4 = c3;
            if (c4 > '@') {
                break;
            }
            DELIMITERS.set(c4);
            c3 = (char) (c4 + 1);
        }
        char c5 = '[';
        while (true) {
            char c6 = c5;
            if (c6 > '`') {
                break;
            }
            DELIMITERS.set(c6);
            c5 = (char) (c6 + 1);
        }
        char c7 = '{';
        while (true) {
            char c8 = c7;
            if (c8 > '~') {
                DAY_OF_WEEK_TO_SHORT_NAME = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
                CALENDAR_MONTH_TO_SHORT_NAME = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
                INSTANCES = new FastThreadLocal<DateFormatter>() { // from class: io.netty.handler.codec.DateFormatter.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // io.netty.util.concurrent.FastThreadLocal
                    public DateFormatter initialValue() {
                        return new DateFormatter();
                    }
                };
                return;
            }
            DELIMITERS.set(c8);
            c7 = (char) (c8 + 1);
        }
    }

    public void reset() {
        this.timeFound = false;
        this.hours = -1;
        this.minutes = -1;
        this.seconds = -1;
        this.dayOfMonthFound = false;
        this.dayOfMonth = -1;
        this.monthFound = false;
        this.month = -1;
        this.yearFound = false;
        this.year = -1;
        this.cal.clear();
        this.sb.setLength(0);
    }
}
