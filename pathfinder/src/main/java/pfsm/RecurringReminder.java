package pfsm;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class RecurringReminder {
    private final Subscription subscription;
    private final int billingDay;
    private LocalDate nextDate;

    public RecurringReminder(Subscription subscription,
                             int billingDay,
                             LocalDate nextDate) {
        this.subscription = subscription;
        this.billingDay = billingDay;
        this.nextDate = nextDate;
    }

    public void advanceOneMonth() {
        YearMonth nextMonth = YearMonth.from(nextDate).plusMonths(1);
        nextDate = nextMonth.atDay(
                Math.min(billingDay, nextMonth.lengthOfMonth()));
    }

    @Override
    public String toString() {
        return nextDate.format(DateTimeFormatter.ofPattern("dd-MM-uuuu"))
                + " | " + subscription.getName()
                + " | Rs. " + subscription.getAmount();
    }
}
