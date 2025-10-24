package gymmembership;

public class GymMembership {
     private String memberName;
    private String membershipType; 
    private int duration; 

    public GymMembership(String memberName, String membershipType, int duration) {
        this.memberName = memberName;
        this.membershipType = membershipType;
        this.duration = duration;
    }

    public String getMemberName() { return memberName; }
    public String getMembershipType() { return membershipType; }
    public int getDuration() { return duration; }

    public void setMemberName(String memberName) { this.memberName = memberName; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }
    public void setDuration(int duration) { this.duration = duration; }
    public double calculateFee() {
        double monthlyRate;
        switch (membershipType.toLowerCase()) {
            case "basic": monthlyRate = 500; break;
            case "standard": monthlyRate = 800; break;
            case "premium": monthlyRate = 1200; break;
            default: monthlyRate = 600; 
        }
        return monthlyRate * duration;
    }

    public boolean hasSpecialOffer() {
        return duration >= 12; // 
    }

    public void displayDetails() {
        System.out.println("Member Name: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Total Fee: ₱" + calculateFee());
        System.out.println("Eligible for Special Offer: " + (hasSpecialOffer() ? "Yes" : "No"));
    }
}
    class PremiumMembership extends GymMembership {
    private boolean personalTrainer;
    private boolean spaAccess;

    public PremiumMembership(String memberName, int duration, boolean personalTrainer, boolean spaAccess) {
        super(memberName, "Premium", duration);
        this.personalTrainer = personalTrainer;
        this.spaAccess = spaAccess;
    }

   
    public boolean hasPersonalTrainer() { return personalTrainer; }
    public boolean hasSpaAccess() { return spaAccess; }

    public void setPersonalTrainer(boolean personalTrainer) { this.personalTrainer = personalTrainer; }
    public void setSpaAccess(boolean spaAccess) { this.spaAccess = spaAccess; }

    @Override
    public double calculateFee() {
        double baseFee = super.calculateFee();
        if (personalTrainer) baseFee += 1000 * getDuration();
        if (spaAccess) baseFee += 500 * getDuration();
        return baseFee;
    }
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Personal Trainer: " + (personalTrainer ? "Included" : "Not Included"));
        System.out.println("Spa Access: " + (spaAccess ? "Included" : "Not Included"));
    }
}
    




    

