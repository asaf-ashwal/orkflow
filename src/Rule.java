import java.util.function.Predicate;
import java.util.function.Consumer;

public class Rule {

    private static int idCounter = 0;

    private final int id;
    String name;
    Predicate<Soldier> condition;
    Consumer<Soldier> actionForTrue;
    Rule nextForTrue;
    Consumer<Soldier> actionForFalse;
    Rule nextForFalse;

    public Rule(
            String name,
            Predicate<Soldier> condition,
            Consumer<Soldier> actionForTrue,
            Consumer<Soldier> actionForFalse
    ) {
        this.id = idCounter++;
        this.name = name;
        this.condition = condition;
        this.actionForTrue = actionForTrue;
        this.nextForTrue = null;
        this.actionForFalse = actionForFalse;
        this.nextForFalse = null;
    }

    //    A function that accepts a soldier and applies the rule to it;
    public Rule apply(Soldier soldier) {
        Boolean result = this.condition.test(soldier);
        if (result) {
            actionForTrue.accept(soldier);
            return nextForTrue;
        } else {
            actionForFalse.accept(soldier);
            return nextForFalse;
        }
    }
    public int getId() {
        return id;
    };
}