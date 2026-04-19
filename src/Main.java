
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
void main(String[] args) {
    Soldier s1 = new Soldier(5, "full stack");


    // TO DO --- ADD NEW RULE  - AND RELATE HIM TO  ONE STATE OF OTHER RULE
    // AND CHECK IT


    Rule r1 = new Rule(
            "uniform Color checker 1",
            soldier -> soldier.yearsOfService >= 1,
            soldier -> soldier.uniformColor = "black",
            soldier -> {
            }
    );
    Rule r2 = new Rule(
            "uniform Color checker 2 ",
            soldier -> soldier.yearsOfService >= 3,
            soldier -> soldier.uniformColor = "blue",
            soldier -> {
            }
    );

    Workflow w1 = new Workflow();
    w1.addSoldier(s1);
    w1.addRule(r1, null, null);
    w1.addRule(r2, null, null);
    w1.apply();
}