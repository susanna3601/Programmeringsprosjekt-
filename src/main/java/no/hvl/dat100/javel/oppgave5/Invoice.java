package no.hvl.dat100.javel.oppgave5;

import no.hvl.dat100.javel.oppgave3.Customer;
import no.hvl.dat100.javel.oppgave2.MonthlyPower;
import no.hvl.dat100.javel.oppgave3.PowerAgreementType;

import java.util.Arrays;

public class Invoice {

    private Customer c; // customer associated with this invoice
    private String month; // month that the invoice covers
    private double[][] usage; // power usage this month (per day and per hour)
    private double[][] prices; // power prices for this month

    private double amount; // power price for this month


    public Invoice(Customer c, String month, double[][] usage, double[][] prices) {

        this.c = c;
        this.month = month;
        this.usage = usage;
        this.prices = prices;
        this.amount = 0;

    }

    public void computeAmount() {

        if (c.getAgreement() == PowerAgreementType.SPOTPRICE) {
            for (int r = 0; r < usage.length; r++) {
                for (int k = 0; k < usage[r].length; k++) {
                    amount += usage[r][k] * prices[r][k];
                }
            }
        } else if (c.getAgreement() == PowerAgreementType.POWERSUPPORT) {

            double support = 0;
            double THRESHOLD = 0.9375;
            double PERCENTAGE = 0.9;

            for (int r = 0; r < usage.length; r++) {
                for (int k = 0; k < usage[r].length; k++) {

                    amount += usage[r][k] * prices[r][k];

                    if (prices[r][k] > THRESHOLD) {
                        support += (prices[r][k] - THRESHOLD) * usage[r][k] * PERCENTAGE;
                    }
                }
            }
            amount = amount - support;
        } else {
            for (int r = 0; r < usage.length; r++) {
                for (int k = 0; k < usage[r].length; k++) {

                    amount += usage[r][k] * 0.5;
                }
            }
        }
        System.out.printf("%.2f NOK", amount);
    }

    public void printInvoice() {

        System.out.println("Customer number " + c.getCustomer_id() + "\nName " + c.getName() + "\nEmail " + c.getEmail() + "\nAgreement " + c.getAgreement());

        System.out.print("\nMonth " + month + "\nUsage:   ");

        System.out.printf("%.2f KWh", MonthlyPower.computePowerUsage(usage));

        System.out.print("\nAmount:  ");
    }
}
