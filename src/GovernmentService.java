public abstract class GovernmentService {

    private int serviceId;
    private String serviceName;
    private String description;
    private String category;
    private boolean isActive;
    private double fee;

    public GovernmentService(int serviceId, String serviceName, String description, String category, boolean isActive, double fee) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.description = description;
        this.category = category;
        this.isActive = isActive;
        this.fee = fee;

    }

    public int getServiceId() {
        return serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public boolean isActive() {
        return isActive;
    }

    public double getFee() {
        return fee;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public abstract String getServiceType();

    @Override
    public String toString() {
        return serviceName + " ; Fee: " + fee;
    }
}