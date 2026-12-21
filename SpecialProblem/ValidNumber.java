public class ValidNumber {
public boolean isNumber(String s) {
    boolean seenDigit = false, seenDot = false, seenExp = false;

    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);

        if (c >= '0' && c <= '9') {
            seenDigit = true;
        } else if (c == '+' || c == '-') {
            if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') return false;
        } else if (c == '.') {
            if (seenDot || seenExp) return false;
            seenDot = true;
        } else if (c == 'e' || c == 'E') {
            if (seenExp || !seenDigit) return false;
            seenExp = true;
            seenDigit = false; // exponent needs its own digits
        } else {
            return false;
        }
    }
    return seenDigit;
}

}


/*
Double.parseDouble() with try-catch can validate and convert
numeric strings, but Java accepts formats like NaN, Infinity, 
and hexadecimal floating-point numbers, which may violate strict 
input requirements. Use explicit validation when the required number 
format is more restrictive than Java's parsing rules.
*/
