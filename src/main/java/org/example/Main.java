package org.example;

import java.util.Scanner;
import org.example.dataPack.Calculator;

public class Main {

    public static void main(String[] args) {

        Calculator cal = new Calculator();
        // Initialize Scanner for user input
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bank Loan Eligibility System ===");

        // --- 1. Take Applicant Details ---

        System.out.print("Enter Applicant Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Monthly Income (in Currency): ");
        double monthlyIncome = scanner.nextDouble();

        System.out.print("Enter Credit Score (300-900): ");
        int creditScore = scanner.nextInt();

        System.out.print("Enter Requested Loan Amount: ");
        double loanAmount = scanner.nextDouble();

        // --- 2. Define Eligibility Rules ---

        // Rule 1: Minimum income requirement (e.g., 30,000)
        boolean isIncomeValid = monthlyIncome >= 30000;

        // Rule 2: Minimum credit score (e.g., 700)
        boolean isCreditScoreValid = creditScore >= 700;

        // Rule 3: Loan amount cannot exceed 15x monthly income
        double maxLoanLimit = monthlyIncome * 15;

//        boolean isLoanAmountValid = loanAmount <= maxLoanLimit;
        boolean isLoanAmountValid = cal.process(loanAmount,maxLoanLimit);
        // --- 3. Approve or Reject Logic ---

        System.out.println("\n--- Application Status ---");

        if (isIncomeValid && isCreditScoreValid && isLoanAmountValid) {
            // Success Case
            System.out.println("Congratulations " + name + ", your loan is APPROVED.");
            System.out.println("Approved Amount: " + loanAmount);
            System.out.println("Interest Rate: 8.5% (Standard)");

        } else {
            // Rejection Case with specific reasons
            System.out.println("Sorry " + name + ", your loan application is REJECTED.");
            System.out.println("Reasons:");

            if (!isIncomeValid) {
                System.out.println(" - Monthly income is below the minimum requirement of 30,000.");
            }
            if (!isCreditScoreValid) {
                System.out.println(" - Credit score is below the threshold of 700.");
            }
            if (!isLoanAmountValid) {
                System.out.println(" - Requested amount exceeds your limit of " + maxLoanLimit + " (15x income).");
            }
        }

        scanner.close();
    }
}