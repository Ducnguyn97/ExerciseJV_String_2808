public class CheckClass {

    private static ClassStudent classStudent ;

    public static final String[] validClasses = new String[]{"C0223G","A0323K"};
    public static final String[] invalidClasses = new String[]{"M0318G","P0323A"};

    public static void main(String[] args) {
        classStudent = new ClassStudent();
        for(String validClass : validClasses){
            boolean isValid = classStudent.validateClassStudent(validClass);
            System.out.println(validClass + " " + isValid);
        }
        for(String invalidClass : invalidClasses){
            boolean isValid = classStudent.validateClassStudent(invalidClass);
            System.out.println(invalidClass + " " + isValid);
        }
    }


}
