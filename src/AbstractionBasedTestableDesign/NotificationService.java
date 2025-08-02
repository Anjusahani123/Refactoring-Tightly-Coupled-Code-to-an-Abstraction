package AbstractionBasedTestableDesign;


	// Loosely coupled NotificationService
	class NotificationService {
	    private final AlertService alertService;

	    // Inject dependency via constructor
	    public NotificationService(AlertService alertService) {
	        this.alertService = alertService;
	    }

	    public void sendAlert(String message) {
	        alertService.send(message);
	    }
	}

