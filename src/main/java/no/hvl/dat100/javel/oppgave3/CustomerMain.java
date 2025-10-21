package no.hvl.dat100.javel.oppgave3;

import no.hvl.dat100.javel.oppgave4.Customers;

public class CustomerMain {

    public static void main(String[] args) {

        System.out.println("==============");
        System.out.println("OPPGAVE 3");
        System.out.println("==============");
        System.out.println();

        //a,b,c,d,
        Customer a = new Customer("ola", "ola@123.com", 1, PowerAgreementType.SPOTPRICE);
        System.out.println(a.getName() + " " + a.getEmail() + " " + a.getCustomer_id() + " " + a.getAgreement());
        a.setName("Ole");
        a.setEmail("ole@124.com");
        a.setCustomer_id(2);
        a.setAgreement(PowerAgreementType.NORGESPRICE);
        System.out.println(a.getName() + " " + a.getEmail() + " " + a.getCustomer_id() + " " + a.getAgreement());

        //e
        //System.out.println(a.toString());
    }
}
