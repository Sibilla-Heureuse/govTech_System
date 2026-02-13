public class BirthCertificateService extends GovernmentService {

    public BirthCertificateService (){
        super(101, "Birth certificate", "get your birth certificate", "certifications",true ,25000);
    }


    @Override
    public String getServiceType() {
        return "Birth Certificate Service";
    }



}
