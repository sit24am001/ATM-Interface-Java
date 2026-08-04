import java.util.Scanner;

public class ATM {

    Scanner sc = new Scanner(System.in);

    public void start() {

        Bank bank = new Bank();

        while (true) {

            int attempts = 3;
            Account account = null;

            while (attempts > 0) {

                System.out.println("\n========== ATM LOGIN ==========");

                System.out.print("Enter User ID : ");
                String userId = sc.nextLine().trim();

                System.out.print("Enter PIN : ");
                String pin = sc.nextLine().trim();


                account = bank.login(userId, pin);


                if (account != null) {

                    System.out.println("\n=================================");
                    System.out.println(" Login Successful!");
                    System.out.println(" Welcome " + account.getName());
                    System.out.println(" Balance : Rs." + account.getBalance());
                    System.out.println("=================================");

                    break;

                } 
                else {

                    attempts--;

                    System.out.println("\nInvalid User ID or PIN!");

                    if (attempts > 0) {
                        System.out.println("Attempts Remaining : " + attempts);
                    }
                }

            }


            if (account == null) {

                System.out.println("\nYour account has been locked.");
                return;

            }


            boolean logout = showMenu(account);


            if (logout) {

                System.out.println("\nLogged out successfully!");

                continue;

            }

        }

    }



    public boolean showMenu(Account account) {


        while (true) {


            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Transaction History");
            System.out.println("5. Check Balance");
            System.out.println("6. Logout");
            System.out.println("7. Exit");


            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();



            switch(choice) {


                case 1:

                    System.out.print("Enter amount to deposit: Rs.");
                    double depositAmount = sc.nextDouble();

                    if(depositAmount > 0){

                        account.deposit(depositAmount);

                        System.out.println("--------------------------------");
                        System.out.println("Deposit Successful!");
                        System.out.println("Updated Balance : Rs." 
                                           + account.getBalance());
                        System.out.println("--------------------------------");

                    }
                    else{
                        System.out.println("Invalid Amount!");
                    }

                    break;



                case 2:

                    System.out.print("Enter amount to withdraw: Rs.");
                    double withdrawAmount = sc.nextDouble();


                    if(account.withdraw(withdrawAmount)){

                        System.out.println("--------------------------------");
                        System.out.println("Withdrawal Successful!");
                        System.out.println("Remaining Balance : Rs."
                                           + account.getBalance());
                        System.out.println("--------------------------------");

                    }
                    else{

                        System.out.println("Insufficient Balance!");

                    }

                    break;




                case 3:

                    sc.nextLine();

                    System.out.print("Enter Receiver User ID: ");
                    String receiver = sc.nextLine();


                    System.out.print("Enter Amount to Transfer: Rs.");
                    double transferAmount = sc.nextDouble();


                    if(account.transfer(transferAmount)){


                        System.out.println("--------------------------------");
                        System.out.println("Transfer Successful!");
                        System.out.println("Transferred To : " + receiver);
                        System.out.println("Remaining Balance : Rs."
                                           + account.getBalance());
                        System.out.println("--------------------------------");

                    }
                    else{

                        System.out.println("Insufficient Balance!");

                    }


                    break;




                case 4:

                    System.out.println("\n====== Transaction History ======");


                    if(account.getHistory().isEmpty()){

                        System.out.println("No Transactions Yet.");

                    }
                    else{

                        for(Transaction t : account.getHistory()){

                            System.out.println(t);

                        }

                    }

                    break;




                case 5:

                    System.out.println("\n========== ACCOUNT DETAILS ==========");
                    System.out.println("Account Holder : "
                                       + account.getName());
                    System.out.println("Current Balance : Rs."
                                       + account.getBalance());
                    System.out.println("=====================================");

                    break;




                case 6:

                    return true;



                case 7:

                    System.out.println("\nThank you for using our ATM.");
                    System.exit(0);



                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }

}