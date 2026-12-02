package club.model;

public class PremiumMembership extends Membership implements Freezable {

    private int frozendays;

    public PremiumMembership(String name, int months) {
        super(name, months);
        frozendays = 0;
    }

    public PremiumMembership(String name) {
        this(name, 1);
    }

    public String type() {
        return "PREMIUM";
    }

    double monthlyFee() {
        return 2500;
    }

    public double totalFee() {
        double total = super.totalFee();

        if (months >= 6) {
            total = total - (total * 10 / 100);
        }

        return total;
    }

    public void freeze(int days) throws FreezeLimitException {
        if (frozendays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(
                "Freeze limit exceeded: only " + (MAX_FREEZE_DAYS - frozendays) + " day(s) left"
            );
        }

        frozendays = frozendays + days;
    }

    public int getFrozenDays() {
        return frozendays;
    }
}
