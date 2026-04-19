public class Soldier {
    String role;
    String uniformColor;
    String section;
    String typeOfTraining;
    int classificationLevel;
    int yearsOfService ;
    public Soldier(int yearsOfService, String typeOfTraining ) {
        this.role = "soldier";
        this.uniformColor = "green";
        this.section = "";
        this.yearsOfService = yearsOfService;
        this.typeOfTraining = typeOfTraining;
        this.classificationLevel = 5;
    }
    public void printer() {
        String soldier =  "----- Soldier -----\n" +
                "Role: " + role + "\n" +
                "Uniform Color: " + uniformColor + "\n" +
                "Section: " + section + "\n" +
                "Training Type: " + typeOfTraining + "\n" +
                "Classification Level: " + classificationLevel + "\n" +
                "Years of Service: " + yearsOfService + "\n" +
                "-------------------";
        System.out.print(soldier);
    }
}