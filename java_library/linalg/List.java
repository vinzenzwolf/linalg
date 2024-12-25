package linalg;

public interface List<F>
{
    int size();
    
    // action on entry i
    interface Action {
	void perform (int i);
    }

    // perform action for all entries
    default void forEach (Action action) {
	for (int i=0; i<size(); ++i)
	    action.perform (i);
    }

    // condition on entry i
    interface Condition {
	boolean check (int i);
    }

    // check condition for all entries
    default boolean checkEach (Condition condition) {
	for (int i=0; i<size(); ++i)
	    if (!condition.check (i)) return false;
	return true;
    }

    // boolean expressions of the form IF(a).THEN(b) (a implies b)
    class Implication {
	private boolean premise;
	Implication (boolean p) {
	    premise = p;
	}
	boolean THEN (boolean conclusion) {
	    return !premise | conclusion;
	}
    }

    default Implication IF (boolean premise) {
	return new Implication (premise);
    }

}
