package no.hvl.dat100.javel.oppgave5;

import no.hvl.dat100.javel.oppgave3.Customer;
import no.hvl.dat100.javel.oppgave3.PowerAgreementType;
import no.hvl.dat100.javel.oppgave2.MonthPowerData;

public class InvoiceMain {

    public static void main(String[] args) {

        System.out.println("==============");
        System.out.println("OPPGAVE 5");
        System.out.println("==============");
        System.out.println();

        Invoice a = new Invoice(new Customer("Alice Smith", "alice@example.com", 1001, PowerAgreementType.POWERSUPPORT), "June", CustomerPowerUsageData.usage_month_customer1, MonthPowerData.powerprices_month);

        //a
        a.computeAmount();
        System.out.println("\n");

        //c
        a.printInvoice();
        System.out.println("\n");

        //d
        Invoice[] invoices = {
                new Invoice(new Customer("Alice Smith", "alice@example.com", 1001, PowerAgreementType.POWERSUPPORT), "June", CustomerPowerUsageData.usage_month_customer1, MonthPowerData.powerprices_month),
                new Invoice(new Customer("Bob Johnson", "Bob Johnson", 1002, PowerAgreementType.NORGESPRICE), "june", CustomerPowerUsageData.usage_month_customer2, MonthPowerData.powerprices_month),
                new Invoice(new Customer("Diana Prince", "charlie@example.com", 1003, PowerAgreementType.SPOTPRICE), "june", CustomerPowerUsageData.usage_month_customer3, MonthPowerData.powerprices_month),
        };
        Invoices.processInvoices(invoices);

    }
}
