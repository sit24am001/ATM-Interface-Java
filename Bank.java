public class Bank {

    private Account account;

    public Bank() {

        // Default Account
        account = new Account("admin", "1234", "Mahalakshmi", 10000.0);

    }

    // Login Verification
    public Account login(String userId, String pin) {

        if (account.getUserId().equals(userId) &&
            account.getPin().equals(pin)) {

            return account;
        }

        return null;
    }

}