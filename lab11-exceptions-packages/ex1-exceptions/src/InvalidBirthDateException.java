public class InvalidBirthDateException extends Exception {
    public InvalidBirthDateException(String name, String date) {
        super(name + " birth date is wrong(" + date + "). You have to set the birth date later");
    }
}
