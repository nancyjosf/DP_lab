public class User {
    private String name;
    private boolean isPremium;

    private User(UserBuilder builder) {
        this.name = builder.name;
        this.isPremium = builder.isPremium;
    }

    public String getName() { return name; }
    public boolean isPremium() { return isPremium; }

    public static class UserBuilder {
        private String name;
        private boolean isPremium;

        public UserBuilder(String name) { this.name = name; }
        public UserBuilder setPremium(boolean premium) {
            this.isPremium = premium;
            return this;
        }
        public User build() { return new User(this); }
    }
}