import java.util.ArrayList;

public class Workflow {
    ArrayList<Soldier> soldierArrayList;
    ArrayList<Rule> roleArrayList;

    public Workflow() {
        this.soldierArrayList = new ArrayList<>();
        this.roleArrayList = new ArrayList<>();
    }

    // A function that receives a soldier and adds him to the list of soldiers;
    public void addSoldier(Soldier soldier) {
        this.soldierArrayList.add(soldier);
    }


    // A function that receives a role and adds him to the list of roles;
    public void addRule(Rule rule, Integer relatedId, Boolean relatedState) {


        //  if the new rule related to other rule;
        if (relatedId != null) {
            Rule relatedRule = findRuleById(relatedId);


            // if the related State is true;
            if (relatedState) {
                rule.nextForFalse = relatedRule.nextForTrue;
                rule.nextForTrue = relatedRule.nextForTrue;
                relatedRule.nextForTrue = rule;
            }

            // if the related State is false;
            rule.nextForFalse = relatedRule.nextForFalse;
            rule.nextForTrue = relatedRule.nextForFalse;
            relatedRule.nextForFalse = rule;
        }


        //  if the new rule not related to any rule;

        Rule lastRule = findLastRule();

        // if the list is empty;
        if (lastRule == null) {
            this.roleArrayList.add(rule);
            return;
        }

        // gets the last rule and connect them;
        else {
            lastRule.nextForTrue = rule;
            lastRule.nextForFalse = rule;
        }
        this.roleArrayList.add(rule);
    }

    // A function that find rule by id;
    public Rule findRuleById(int targetId) {
        return this.roleArrayList.stream()
                .filter(rule -> rule.getId() == targetId)
                .findFirst()
                .orElse(null);
    }

    // A function that returns tha last rule;
    public Rule findLastRule() {
        for (Rule fRule : this.roleArrayList) {
            if (fRule.nextForTrue == null) {
                return fRule;
            }
        }
        return null;
    }

    // A function that gets a soldier and apply all rule to him;
    public void applyRules(Soldier soldier) {

        Rule currentRule = findRuleById(0);
        if (currentRule == null) {
            currentRule = this.roleArrayList.get(0);
        }

        while (currentRule != null) {
            Rule nextRule = currentRule.apply(soldier);
            currentRule = nextRule;
        }

    }

    // A function that apply all rules to all soldiers;
    public void apply() {
        for (Soldier soldier : this.soldierArrayList) {
            System.out.print("Before: \n");
            soldier.printer();
            applyRules(soldier);
            System.out.print("\nAfter: \n");
            soldier.printer();

        }
    }

}
