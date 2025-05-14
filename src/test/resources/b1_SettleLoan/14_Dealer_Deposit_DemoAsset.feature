@TS14
Feature: To Pay Dealer Deposit to Bank for Demo Loan

  Scenario Outline: Receive Payment from Dealer for Demo Car
    Given User clicks on ReceivePayment
    And User captures CashPosting <CashPosting>
    And User Selects All Transaction
    Then User posts the Transaction
  
    Examples: 
      | CashPosting |
      | 12000       |
