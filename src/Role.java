import java.util.function.Predicate;
import java.util.function.Consumer;

public class Role {
    String name;
    Predicate<Soldier> condition;
    Consumer<Soldier> actionForTrue;
    Integer nextForTrue;
    Consumer<Soldier> actionForFalse;
    Integer nextForFalse;

    public Role(
            String name,
            Predicate<Soldier> condition,
            Consumer<Soldier> actionForTrue,
            Integer nextForTrue,
            Consumer<Soldier> actionForFalse,
            Integer nextForFalse
    ) {
        this.name = name;
        this.condition = condition;
        this.actionForTrue = actionForTrue;
        this.nextForTrue = nextForTrue;
        this.actionForFalse = actionForFalse;
        this.nextForFalse = nextForFalse;
    }

    //    A function that accepts a soldier and applies the rule to it;
    public Integer apply(Soldier soldier) {
        Boolean result = this.condition.test(soldier);
        if (result) {
            actionForTrue.accept(soldier);
            return nextForTrue;
        } else {
            actionForFalse.accept(soldier);
            return nextForFalse;
        }
    }
}
