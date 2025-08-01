package repeat_ca;

/**
 * Represents an employee in the bank organization.
 * Contains personal and work-related details.
 */
public class Employee {
    // ===== Personal Information =====
    private String firstName;
    private String lastName;
    private String gender;
    private String email;
    private String dateOfBirth;

    // ===== Job Information =====
    private double salary;
    private String jobTitle;
    private String hireDate;
    private String branchLocation;
    private Manager manager;       // Enum type (BRANCH_MANAGER)
    private Department department; // Enum type (FINANCE)
    private JobLevel jobLevel;     // Enum type (INTERN)

    /**
     * Constructor to initialize an Employee object.
     */
    public Employee(String firstName, String lastName, String gender, String email,
                    double salary, String jobTitle, Manager manager, Department department,
                    String hireDate, String dateOfBirth, String branchLocation, JobLevel jobLevel) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;
        this.salary = salary;
        this.jobTitle = jobTitle;
        this.manager = manager;
        this.department = department;
        this.hireDate = hireDate;
        this.dateOfBirth = dateOfBirth;
        this.branchLocation = branchLocation;
        this.jobLevel = jobLevel;
    }

    // ======= Getters and Setters =======

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public double getSalary() {
        return salary;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public Manager getManager() {
        return manager;
    }

    public Department getDepartment() {
        return department;
    }

    public String getHireDate() {
        return hireDate;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getBranchLocation() {
        return branchLocation;
    }

    public JobLevel getJobLevel() {
        return jobLevel;
    }

    // ======= Utility Methods =======

    /**
     * Returns full name in "LastName FirstName" format.
     */
    public String getFullName() {
        return lastName + " " + firstName;
    }

    /**
     * Displays employee details in a readable format.
     */
    @Override
    public String toString() {
        return getFullName() +
                " | Gender: " + gender +
                " | Email: " + email +
                " | Salary: $" + salary +
                " | Job: " + jobTitle + " (" + jobLevel + ")" +
                " | Manager: " + manager +
                " | Department: " + department +
                " | Branch: " + branchLocation +
                " | Hired: " + hireDate +
                " | DOB: " + dateOfBirth;
    }
}
