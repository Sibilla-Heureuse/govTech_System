public class DrivingTestService extends GovernmentService  {

    public DrivingTestService(){
        super(102, "Driving Test Service", "Requesting driving test", "Tests", true, 10000);
    }

    @Override
    public String getServiceType() {
        return "Driving Test Service";
    }

}
