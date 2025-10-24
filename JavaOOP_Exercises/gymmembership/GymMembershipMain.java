package gymmembership;

public class GymMembershipMain {
    public static void main(String[] args) {
        GymMembership basicMember = new GymMembership("Timothy Gonzaga", "Basic", 6);
        PremiumMembership premiumMember = new PremiumMembership("Leon Jimeniz", 12, true, true);

        System.out.println("Basic Membership Details:");
        basicMember.displayDetails();

        System.out.println("\nPremium Membership Details:");
        premiumMember.displayDetails();
    }
}



