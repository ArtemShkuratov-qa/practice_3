public class Company {
    static String companyName;
    final int employeeID;
    String employeeName;

    static {
        companyName = "ООО 'Тех'";
    }

    public Company (int someEmployeeID, String someEmployeeName) {
        this.employeeID = someEmployeeID;
        this.employeeName = someEmployeeName;
    }

    public static void printCompanyName() {
        System.out.println(companyName);
        System.out.println();
    }

    //геттеры и сеттеры для employeeName
    public String getEmployeeName () {
        return this.employeeName;
    }

    public void setEmployeeName (String newEmployeeName) {
        this.employeeName = newEmployeeName;
    }
}
