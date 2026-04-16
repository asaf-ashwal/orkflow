//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) {
    Soldier s1 = new Soldier(5, "full stuack");

    Role r1 = new Role(
            "uniform Color checker",
            soldier -> soldier.yearsOfService >= 5,
            soldier -> soldier.uniformColor = "blue",
            null,
            soldier -> System.out.printf("hahah good !"),
            null
    ); Role r2 = new Role(
            "uniform Color checker",
            soldier -> soldier.yearsOfService >= 5,
            soldier -> soldier.uniformColor = "blue",
            null,
            soldier -> System.out.printf("hahah good !"),
            null
    );
    System.out.printf(s1.typeOfTraining);
    int n = r2.getId();
    System.out.print(n);

}
