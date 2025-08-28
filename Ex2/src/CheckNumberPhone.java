public class CheckNumberPhone {
    private static NumberPhone numberPhone;

    public static String[] valid = new String[]{"(84)-(0978489648)"};
    public static String[] invalid = new String[]{"(a8)-(22222222)","(84)-(22b22222)","(84)-(9978489648)"};

    public static void main(String[] args) {
        numberPhone = new NumberPhone();
        for(String valid : valid) {
            boolean isValid = numberPhone.validateNumberPhone(valid);
            System.out.println("Number phone "+ valid +" is "+ isValid );
        }
        for(String invalid: invalid) {
            boolean isValid = numberPhone.validateNumberPhone(invalid);
            System.out.println("Number phone "+ invalid+" is "+ isValid );
        }
    }
}
