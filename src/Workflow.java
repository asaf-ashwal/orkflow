import java.util.ArrayList;

public class Workflow {
    ArrayList<Soldier> soldierArrayList;
    ArrayList<Rule> roleArrayList;

    // A function that receives a soldier and adds him to the list of soldiers;
    public void addSoldier(Soldier soldier) {
        soldierArrayList.add(soldier);
    }


    // A function that receives a role and adds him to the list of roles;
    public void addRule(Rule role, Integer relatedId, Boolean relatedState) {
    // TO DO   ---   IF:  relatedId IS NULL FIND THE LAST RULE AND UPDATE HIS NEXT TO THE NEW ID,
    //                    ELSE: FIND THE related RULE AND UPDATE HIS NEXT ACCORDION TO THE STATE AND UPDATE THE NEW RULE
    //                        THE LAST relatedId IN BOTH NEXTS
    }

    // A function that returns tha last rule;
    public Rule findLastRule(int id) {
        for (Rule fRule : this.roleArrayList) {
            if (fRule.nextForTrue == null) {
                return fRule;
            }
        }
        return null;
    }


}
