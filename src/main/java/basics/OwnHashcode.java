package basics;

/**
 * Overriding {@code Object.hashCode()} to return {@code aadharNum} (101). Every class
 * inherits hashCode from Object; a custom implementation lets equal-identity objects map to
 * the same bucket. NOTE: this class overrides hashCode but not equals (and ignores
 * {@code name}), so the equals/hashCode contract is incomplete for real collection use.
 */
public class OwnHashcode {

//Object class has hashCode method
//every class extends Object class and hence has access to hashCode method
//In below example we are overriding it.
//hashcode method is a native method and has return type as integer
//In below example we are Overriding hashCode() method of Object class to return our own logic

	int aadharNum;
	String name;
public OwnHashcode(int aadharNum, String name) {
		this.aadharNum = aadharNum;
		this.name = name;
	}

	@Override
	public int hashCode() {
		return aadharNum;
		}

	public static void main(String[] args) {
		OwnHashcode hs = new OwnHashcode(101, "sumit");
		System.out.println(hs.hashCode());//101
	}
}
