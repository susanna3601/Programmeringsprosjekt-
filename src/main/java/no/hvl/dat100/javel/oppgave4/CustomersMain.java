package no.hvl.dat100.javel.oppgave4;

import no.hvl.dat100.javel.oppgave3.Customer;
import no.hvl.dat100.javel.oppgave3.PowerAgreementType;

public class CustomersMain {

    public static void main(String[] args) {

        System.out.println("==================");
        System.out.println("OPPGAVE 4");
        System.out.println("==================");
        System.out.println();

        //a
        Customers t1 = new Customers(4);

        //d
        System.out.println(t1.addCustomer(new Customer("Alice Smith", "alice@example.com", 1001, PowerAgreementType.SPOTPRICE)));
        t1.addCustomer(new Customer("Bob Johnson", "Bob Johnson", 1002, PowerAgreementType.NORGESPRICE));
        t1.addCustomer(new Customer("Diana Prince", "diana@example.com", 1003, PowerAgreementType.POWERSUPPORT));
        t1.addCustomer(new Customer("Charlie", "charlie@example.com", 1004, PowerAgreementType.NORGESPRICE));
        System.out.println(t1.addCustomer(new Customer("Ethan Hunt", "ethan@example.com", 1005, PowerAgreementType.NORGESPRICE)));

        //b
        System.out.println(t1.countNonNull());

        //c
        System.out.println(t1.getCustomer(1004));
        System.out.println(t1.getCustomer(1000));

        //e
        System.out.println(t1.removeCustomer(1003));
        System.out.println(t1.removeCustomer(1000));
        System.out.println(t1.getCustomer(1003));

        //f
        Customers t2 = new Customers(10);
        t2.addCustomer(new Customer("Alice Smith", "alice@example.com", 1001, PowerAgreementType.SPOTPRICE));
        t2.addCustomer(new Customer("Bob Johnson", "Bob Johnson", 1002, PowerAgreementType.NORGESPRICE));
        t2.addCustomer(new Customer("Diana Prince", "diana@example.com", 1003, PowerAgreementType.POWERSUPPORT));
        t2.addCustomer(new Customer("Charlie", "charlie@example.com", 1004, PowerAgreementType.NORGESPRICE));
        t2.addCustomer(new Customer("Ethan Hunt", "ethan@example.com", 1005, PowerAgreementType.NORGESPRICE));
        System.out.println(t2.getCustomers());
    }
}
