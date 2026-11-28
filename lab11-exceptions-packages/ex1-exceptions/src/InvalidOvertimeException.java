public class InvalidOvertimeException extends Exception {
    public InvalidOvertimeException() {
        super("Overtime cannot be negative or exceed 80 hours. Overtime will be set to 0.");
    }
}
