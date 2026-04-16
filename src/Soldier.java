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
}
