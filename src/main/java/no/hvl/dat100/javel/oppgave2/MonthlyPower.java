package no.hvl.dat100.javel.oppgave2;

import no.hvl.dat100.javel.oppgave1.DailyPower;

public class MonthlyPower {

    // a) print power usage for a month
    public static void print_PowerUsage(double[][] usage) {
        int day = 1;
        for (double[] rad : usage) {
            System.out.print("day " + day + ": ");
            for (double verdi : rad) {
                System.out.printf("%.2f KWh ", verdi);
            }
            System.out.println();
            day++;
        }


    }

    // b) print power prices for a month
    public static void print_PowerPrices(double[][] prices) {
        int day = 1;
        for (double[] rad : prices) {
            System.out.print("day " + day + ": ");
            for (double verdi : rad) {
                System.out.printf("%.2f Kr ", verdi);
            }
            System.out.println();
            day++;
        }

    }

    // c) compute total power usage for a month
    public static double computePowerUsage(double[][] usage) {

        double sum = 0;

        for (double[] rad : usage) {
            for (double verdi : rad) {
                sum += verdi;
            }
        }

        return sum;
    }

    // d) determine whether a given threshold in powerusage for the month has been exceeded
    public static boolean exceedThreshold(double[][] powerusage, double threshold) {

        double usage = 0;
        usage = computePowerUsage(powerusage);

        while (usage > threshold) {
            return true;
        }

        return false;
    }

    // e) compute spot price
    public static double computeSpotPrice(double[][] usage, double[][] prices) {

        double price = 0;

        for (int r = 0; r < usage.length; r++) {
            for (int k = 0; k < usage[r].length; k++) {
                price += usage[r][k] * prices[r][k];
            }
        }


        return price;
    }

    // f) power support for the month
    public static double computePowerSupport(double[][] usage, double[][] prices) {

        double support = 0;
        double THRESHOLD = 0.9375;
        double PERCENTAGE = 0.9;

        for (int r = 0; r < usage.length; r++) {
            for (int k = 0; k < usage[r].length; k++) {
                support += (prices[r][k] - THRESHOLD) * usage[r][k] * PERCENTAGE;
            }
        }


        return support;
    }

    // g) Norgesprice for the month
    public static double computeNorgesPrice(double[][] usage) {

        double price = 0;
        double NORGESPRICE = 0.5;

        for (double[] r : usage) {
            for (double u : r) {
                price += u * NORGESPRICE;
            }
        }


        return price;
    }
}
