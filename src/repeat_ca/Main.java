package repeat_ca;

import java.util.*;

/*
 Main class to run the Bank Organisation system.
 Provides menu options to manage and interact with employees.
 Main program loop presents the menu to users while processing their input. 
 Program continues to run until the user selects the exit option. The program displays menu options through an enum structure for better clarity and easier maintenance. 
 Program checks user input to confirm it matches the available menu choices. 
 Program executes different methods based on the selected menu option.
 */
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static List<Employee> employees = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== BANK ORGANISATION MENU ===");
            for (int i = 0; i < MenuOption.values().length; i++) {
                System.out.println((i + 1) + ". " + MenuOption.values()[i]);
            }

            System.out.print("Select an option (1-" + MenuOption.values().length + "): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice < 1 || choice > MenuOption.values().length) {
                System.out.println("Invalid menu option. Try again.");
                continue;
            }

            MenuOption option = MenuOption.values()[choice - 1];

            switch (option) {
                case ADD_EMPLOYEE:
                    addEmployee();
                    break;

                case GENERATE_RANDOM:
                    generateRandomEmployees(5);
                    break;

                case SORT_EMPLOYEES:
                    mergeSort(employees, 0, employees.size() - 1);
                    System.out.println("Sorted Employees:");
                    employees.forEach(System.out::println);
                    break;

                case SEARCH_EMPLOYEE:
                    System.out.print("Enter name to search: ");
                    String name = scanner.nextLine().toLowerCase();
                    binarySearch(name);
                    break;

                case DISPLAY_STATISTICS:
                    showStatistics();
                    break;

                case READ_FROM_FILE:
                    System.out.print("Enter filename to read: ");
                    String filename = scanner.nextLine();
                    readFromFile(filename);
                    break;

                case EXIT:
                    System.out.println("Exit... Goodbye!");
                    running = false;
                    break;
            }
        }
    }

    /*
      The system prompts users to enter new employee details before adding them to the database.
    This method ensures:
      - Console serves as the interface to receive user input.
      - Application uses enums to restrict Manager, Department and Job Level inputs to valid options which helps maintain data consistency.
      - Program properly clears the input buffer to prevent input skipping problems.
      - System adds the new Employee object to its in-memory list.
    
     The program requires input validation at this point to guarantee proper and secure data entry.
    */
    
    public static void addEmployee() {
        System.out.println("\n--- Add New Employee ---");

        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Gender (Male/Female): ");
        String gender = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine(); // clear buffer

        System.out.print("Job Title: ");
        String jobTitle = scanner.nextLine();

        System.out.print("Hire Date (YYYY-MM-DD): ");
        String hireDate = scanner.nextLine();

        System.out.print("Date of Birth (YYYY-MM-DD): ");
        String dob = scanner.nextLine();

        System.out.print("Branch Location: ");
        String branch = scanner.nextLine();

        // Select Manager
        System.out.println("Select Manager Type:");
        for (int i = 0; i < Manager.values().length; i++) {
            System.out.println((i + 1) + ". " + Manager.values()[i]);
        }
        int managerChoice = scanner.nextInt();
        scanner.nextLine();
        Manager manager = Manager.values()[managerChoice - 1];

        // Select Department
        System.out.println("Select Department:");
        for (int i = 0; i < Department.values().length; i++) {
            System.out.println((i + 1) + ". " + Department.values()[i]);
        }
        int deptChoice = scanner.nextInt();
        scanner.nextLine();
        Department department = Department.values()[deptChoice - 1];

        // Select Job Level
        System.out.println("Select Job Level:");
        for (int i = 0; i < JobLevel.values().length; i++) {
            System.out.println((i + 1) + ". " + JobLevel.values()[i]);
        }
        int levelChoice = scanner.nextInt();
        scanner.nextLine();
        JobLevel jobLevel = JobLevel.values()[levelChoice - 1];

        // Add to list
        Employee newEmp = new Employee(firstName, lastName, gender, email, salary, jobTitle,
                manager, department, hireDate, dob, branch, jobLevel);
        employees.add(newEmp);

        System.out.println("Employee added successfully!");
    }

    /*
     Code produces random employee information which gets stored in the employee list.
     Purpose of this code is to fill the system with test data for demonstration purposes.
     Code selects random values from predefined arrays for names and job titles and branches.
     Code randomly selects Manager, Department and JobLevel enums to ensure consistency.
     Code shows how to use the Random class and how to create objects.
     Data structure uses an ArrayList of Employee objects for efficient storage.
     */
    public static void generateRandomEmployees(int count) {
        System.out.println("\n--- Generating " + count + " Random Employees ---");

        String[] firstNames = {"John", "Emily", "Michael", "Sarah", "David", "Sophia", "James", "Olivia", "Daniel", "Emma"};
        String[] lastNames = {"Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller", "Davis", "Wilson", "Anderson"};
        String[] jobTitles = {"Clerk", "Analyst", "Developer", "Assistant", "Advisor", "Consultant"};
        String[] branches = {"Main", "Downtown", "Dundrum", "Capel street", "Stephen's Green"};

        Random rand = new Random();

        for (int i = 0; i < count; i++) {
            String firstName = firstNames[rand.nextInt(firstNames.length)];
            String lastName = lastNames[rand.nextInt(lastNames.length)];
            String gender = rand.nextBoolean() ? "Male" : "Female";
            String email = (firstName.charAt(0) + lastName + "@bank.com").toLowerCase();
            double salary = 2000 + rand.nextInt(10000);
            String jobTitle = jobTitles[rand.nextInt(jobTitles.length)];
            String hireDate = "202" + rand.nextInt(4) + "-0" + (1 + rand.nextInt(9)) + "-1" + rand.nextInt(9);
            String dob = "199" + rand.nextInt(6) + "-0" + (1 + rand.nextInt(9)) + "-2" + rand.nextInt(8);
            String branch = branches[rand.nextInt(branches.length)];

            Manager manager = Manager.values()[rand.nextInt(Manager.values().length)];
            Department dept = Department.values()[rand.nextInt(Department.values().length)];
            JobLevel jobLevel = JobLevel.values()[rand.nextInt(JobLevel.values().length)];

            Employee emp = new Employee(firstName, lastName, gender, email, salary, jobTitle,
                    manager, dept, hireDate, dob, branch, jobLevel);
            employees.add(emp);
        }

        System.out.println("Random employees added successfully!");
    }

    /*
     Recursive Merge Sort to sort employees by full name (Last, then First)
     Best suited for large datasets with predictable performance (O(n log n))
     */
    public static void mergeSort(List<Employee> list, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

               // Recursive calls to sort both halves
            mergeSort(list, left, mid);
            mergeSort(list, mid + 1, right);

            // Merge the sorted halves
            merge(list, left, mid, right);
        }
    }

    /*
     Helper method to merge two sorted sublists of employees
      The Recursive Merge Sort algorithm sorts employees based on their full names where Last names come before First names.
      The selection of this sorting algorithm was based on the following reasons:
       -It has a guaranteed time complexity of O(n log n), making it efficient for large datasets.
       -It is stable, preserving the order of employees with the same name.
       - It uses divide and conquer strategy, making it easy to implement recursively.
     */
    private static void merge(List<Employee> list, int left, int mid, int right) {
        List<Employee> temp = new ArrayList<>();

        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {
            String name1 = list.get(i).getFullName().toLowerCase();
            String name2 = list.get(j).getFullName().toLowerCase();
            if (name1.compareTo(name2) <= 0) {
                temp.add(list.get(i));
                i++;
            } else {
                temp.add(list.get(j));
                j++;
            }
        }

        while (i <= mid) {
            temp.add(list.get(i));
            i++;
        }

        while (j <= right) {
            temp.add(list.get(j));
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }

    /*
      Binary search implementation to find employee by full name
      List must be sorted before calling this method
      Displays manager type and department if found
     
      
      The system uses binary search to locate employees through their full names.
      The selection of this searching algorithm occurred because:
      - algorithm provides O(log n) search efficiency when used on sorted lists.
      - algorithm performs fewer comparisons than linear search does.
      - algorithm needs a sorted list as input which our Merge Sort implementation guarantees.
     */
    public static void binarySearch(String targetName) {
        int left = 0;
        int right = employees.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            String midName = employees.get(mid).getFullName().toLowerCase();

            int result = targetName.compareTo(midName);
            if (result == 0) {
                Employee emp = employees.get(mid);
                System.out.println("\n Employee Found:");
                System.out.println(emp.toString());
                return;
            } else if (result < 0) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(" Employee with name '" + targetName + "' not found.");
    }

    /*
      Program shows department statistics which include employee totals and average salaries and highest salaries with top earner information.
      The implementation details include:
        -program uses a HashMap to group employees by Department for fast lookup operations.
        -program processes the grouped data to determine the total values.
        -program shows collection usage and loop operations and basic mathematical operations. 
    
    Output formatting makes the display both clear and user-friendly.
    */
    public static void showStatistics() {
        System.out.println("\n--- DEPARTMENT STATISTICS ---");

        Map<Department, List<Employee>> deptMap = new HashMap<>();

        for (Employee emp : employees) {
            deptMap.computeIfAbsent(emp.getDepartment(), k -> new ArrayList<>()).add(emp);
        }

        for (Map.Entry<Department, List<Employee>> entry : deptMap.entrySet()) {
            Department dept = entry.getKey();
            List<Employee> empList = entry.getValue();

            int count = empList.size();
            double totalSalary = 0;
            double maxSalary = 0;
            Employee topEarner = null;

            for (Employee e : empList) {
                totalSalary += e.getSalary();
                if (e.getSalary() > maxSalary) {
                    maxSalary = e.getSalary();
                    topEarner = e;
                }
            }

            double avgSalary = totalSalary / count;

            System.out.println("\nDepartment: " + dept);
            System.out.println("Total Employees: " + count);
            System.out.printf("Average Salary: $%.2f%n", avgSalary);
            System.out.printf("Top Earner: %s (%s) - $%.2f%n",
                    topEarner.getFullName(), topEarner.getJobTitle(), topEarner.getSalary());
        }
    }

    /*
   Function reads employee data from a specified CSV file before adding it to the employee list.
   The function includes the following features:
        -function skips the first line of the file. 
        -function splits each line into comma-separated parts while removing all extra white space.
        -function transforms string data into appropriate data types including double for salary values. 
        -function maps string values to enums through a process that handles unknown values properly. 
        -function adds valid employee data to the in-memory list
        -function displays a message to the user when it encounters a missing file.
    
    System depends on correct file formatting with necessary columns and system depends on correct file formatting with necessary columns.
    System uses default values to handle missing or invalid data points when necessary.
    */
    public static void readFromFile(String filename) {
        System.out.println("\n--- Reading employees from file: " + filename + " ---");

        try (Scanner fileScanner = new Scanner(new java.io.File(filename))) {
            if (fileScanner.hasNextLine()) fileScanner.nextLine(); // skip header

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length < 9) {
                    System.out.println("Skipping invalid line: " + line);
                    continue;
                }

                String firstName = parts[0].trim();
                String lastName = parts[1].trim();
                String gender = parts[2].trim();
                String email = parts[3].trim();
                double salary = Double.parseDouble(parts[4].trim());

                Department department;
                String deptStr = parts[5].trim().toUpperCase().replace(" ", "_");
                try {
                    department = Department.valueOf(deptStr);
                } catch (IllegalArgumentException e) {
                    System.out.println("Unknown department '" + parts[5] + "' for employee " + firstName);
                    department = Department.OPERATIONS; // default fallback
                }

                JobLevel jobLevel;
                String pos = parts[6].trim().toUpperCase();
                switch (pos) {
                    case "INTERN": jobLevel = JobLevel.INTERN; break;
                    case "JUNIOR": jobLevel = JobLevel.JUNIOR; break;
                    case "MIDDLE": jobLevel = JobLevel.MID; break;
                    case "SENIOR": jobLevel = JobLevel.SENIOR; break;
                    case "MANAGER": jobLevel = JobLevel.MANAGER; break;
                    default: jobLevel = JobLevel.MID; break;
                }

                String jobTitle = parts[7].trim();
                String branchLocation = parts[8].trim();

                Manager manager = (jobLevel == JobLevel.MANAGER) ? Manager.BRANCH_MANAGER : Manager.TEAM_LEAD;

                // Dummy hireDate and dob (no data in file)
                String hireDate = "2023-01-01";
                String dob = "1990-01-01";

                Employee emp = new Employee(firstName, lastName, gender, email, salary, jobTitle,
                        manager, department, hireDate, dob, branchLocation, jobLevel);

                employees.add(emp);
            }

            System.out.println("File read complete. Total employees loaded: " + employees.size());
        } catch (java.io.FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
    }
}
