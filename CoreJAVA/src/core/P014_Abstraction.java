package core;

abstract class RBI {
	public abstract void interest();

	public abstract void HL(); // abstract

	public void policy() {
		System.out.println("policy of RBI");
	}
	
	public static void repoRate() {
		System.out.println("repoRate = +-4%");
	}
}

class HDFC extends RBI {

	@Override
	public void interest() {
		// TODO Auto-generated method stub
		System.out.println("HDFC interest = 5%");
	}

	@Override
	public void HL() {
		// TODO Auto-generated method stub
		System.out.println("HDFC HL 6%");
	}

}

class JAVA extends RBI {

	@Override
	public void interest() {
		// TODO Auto-generated method stub
		System.out.println("JAVA interest = 7%");
	}

	@Override
	public void HL() {
		// TODO Auto-generated method stub
		System.out.println("java HL 8%");
	}

}

public class P014_Abstraction {
	public static void main(String[] args) {
		HDFC h = new HDFC();
		h.interest();
		h.HL();
		h.policy();
		h.repoRate();
		HDFC.repoRate();
		JAVA j = new JAVA();
		j.interest();
		j.HL();
	}
}
