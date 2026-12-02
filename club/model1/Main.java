package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] members = new Membership[4];

        try {
            members[0] = new BasicMembership("Asha", 3);
            members[1] = new BasicMembership("Ravi");
            members[2] = new PremiumMembership("Meera", 6);
            members[3] = new PremiumMembership("Karan", 12);

            for (int i = 0; i < members.length; i++) {
                System.out.println("Created: " + members[i].receipt());
            }

        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            BasicMembership tina = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            for (int i = 0; i < members.length; i++) {

                Membership member = members[i];

                if (member instanceof Freezable) {

                    Freezable f = (Freezable) member;

                    int days = 0;

                    if (member.getName().equals("Meera") && f.getFrozenDays() == 0) {
                        days = 20;
                    } else if (member.getName().equals("Meera")) {
                        days = 15;
                    } else if (member.getName().equals("Karan")) {
                        days = 30;
                    }

                    try {
                        f.freeze(days);
                        System.out.println(member.getName() + ": frozen " + f.getFrozenDays() + " day(s)");
                    } catch (FreezeLimitException e) {
                        System.out.println(member.getName() + ": " + e.getMessage());
                    }

                } else {
                    System.out.println(member.getName() + ": freezing not available for " + member.type());
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        double total = 0;

        for (int i = 0; i < members.length; i++) {
            total = total + members[i].totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }
}
