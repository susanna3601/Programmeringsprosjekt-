package no.hvl.dat100.javel.oppgave4;

import no.hvl.dat100.javel.oppgave3.Customer;
import no.hvl.dat100.javel.oppgave3.PowerAgreementType;

public class CustomersMain {

    public static void main(String[] args) {

        System.out.println("==============");
        System.out.println("OPPGAVE 4");
        System.out.println("==============");
        System.out.println();

        /*
        TODO

         Write code that uses and tests the methods implemented in the Customers class

        */
        Customers t1 = new Customers(15);
        System.out.println(t1.addCustomer(new Customer("Ola","ola@hotmail.com",2,PowerAgreementType.SPOTPRICE)));
        System.out.println(t1.addCustomer(new Customer("Olga","ola@hotmail.com",1,PowerAgreementType.SPOTPRICE)));
        System.out.println(t1.addCustomer(new Customer("Ole","ola@hotmail.com",4,PowerAgreementType.SPOTPRICE)));
        System.out.println(t1.addCustomer(new Customer("Olaus","ola@hotmail.com",5,PowerAgreementType.SPOTPRICE)));
        System.out.println(t1.getCustomer(1));
        System.out.println(t1.removeCustomer(9));
        System.out.println(t1.getCustomers());
        System.out.println(t1.countNonNull());




    }
}
