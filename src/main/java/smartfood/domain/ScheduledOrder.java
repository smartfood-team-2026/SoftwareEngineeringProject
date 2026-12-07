package smartfood.domain;

public class ScheduledOrder extends Order {
    private String scheduledTime;

    public ScheduledOrder(String id, Customer customer, String scheduledTime) {
        super(id, customer);
        if (scheduledTime == null || scheduledTime.trim().isEmpty()) {
            throw new IllegalArgumentException("Scheduled time is required for Scheduled Orders");
        }
        this.scheduledTime = scheduledTime;
    }

    public String getScheduledTime() {
        return scheduledTime;
    }

	@Override
	public String getOrderType() {
		
		return null;
	}
}