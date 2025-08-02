package AbstractionBasedTestableDesign;

	
	// Concrete SMS implementation
	class SMSService1 implements AlertService {
	    public void send(String message) {
	        System.out.println("Sending SMS: " + message);
	    }
	}

	// Concrete Email implementation
	class EmailService implements AlertService {
	    public void send(String message) {
	        System.out.println("Sending Email: " + message);
	    }
	}

