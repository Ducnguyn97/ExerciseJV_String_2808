import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassStudent {

    private static final String CLASS_REGEX = "^[CAP]\\d{4}[GHIK]$";

    public  ClassStudent(){};

    public boolean validateClassStudent(String classStudent){
        Pattern pattern = Pattern.compile(CLASS_REGEX);
        Matcher matcher = pattern.matcher(classStudent);
        return matcher.matches();
    }
}
