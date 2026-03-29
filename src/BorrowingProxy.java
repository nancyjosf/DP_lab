public class BorrowingProxy {
    private final NotificationService notifier;

    public BorrowingProxy(NotificationService notifier) {
        this.notifier = notifier;
    }

    public void attemptBorrow(Borrowable item, User user) {
        if (!item.isAvailable()) {
            notifier.send("Sorry, " + item.getTitle() + " is already out.");
            return;
        }

        if (!item.canBeBorrowedBy(user)) {
            notifier.send("Access Denied: " + user.getName() + " cannot borrow " + item.getBookType() + ".");
        } else {
            item.setAvailable(false);
            notifier.send(user.getName() + " successfully borrowed " + item.getTitle());
        }
    }
}