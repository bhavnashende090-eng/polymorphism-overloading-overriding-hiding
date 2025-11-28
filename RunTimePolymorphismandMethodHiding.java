package polymorphism;

class Ride{
	
	void calculatefare() {
		
		System.out.println("Paretnt class Ride");
		
	}
}

class Ola extends Ride {
	
	
    void calculatefare() {
		System.out.println("Ola class Ride");
		
	}
}

class Uber extends Ride {
	
	 void calculatefare() {
			
			System.out.println("Uber class Ride");
			
		}
}

public class RunTimePolymorphismandMethodHiding {
	

	public static void main(String[] args) {
		
		Ride r = new Ride();
		r.calculatefare();
		
		Ola o = new Ola();
		o.calculatefare();
		
		Uber u = new Uber();
		u.calculatefare();
		
// method hiding---if using static method and try to call parent method with child reference it will hide the child method and always print parent method
		Ride r2 = new Uber();
		r2.calculatefare();     // class method run because in run time it referred to object creation
		
		Ride d = new Ola();    // if static method reference is imp so object reference concern doesnt matter
		d.calculatefare();
		

	}

}
