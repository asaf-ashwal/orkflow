
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) {
    Soldier s1 = new Soldier(5, "full stack");

    Rule r1 = new Rule(
            "uniform Color checker",
            soldier -> soldier.yearsOfService >= 5,
            soldier -> soldier.uniformColor = "blue",
            soldier -> {}
    );
    Rule r2 = new Rule(
            "uniform Color checker",
            soldier -> soldier.yearsOfService >= 5,
            soldier -> soldier.uniformColor = "blue",
            soldier -> {}
    );
    System.out.printf(s1.typeOfTraining);
    int n = r2.getId();
    System.out.print(n);
}