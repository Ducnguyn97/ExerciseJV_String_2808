import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberPhone {

    private static final String NUMBERPHONE_REGEX = "^\\(\\d{2}\\)-\\([0]\\d{9}\\)";

    public NumberPhone() {};

    public boolean validateNumberPhone(String numberPhone) {
        Pattern pattern = Pattern.compile(NUMBERPHONE_REGEX);
        Matcher matcher = pattern.matcher(numberPhone);
        return matcher.matches();
    }
}
