@TS16
Feature: To Pay Dealer Deposit to Bank for Used Loan

  Scenario Outline: Receive Payment from Dealer for a Used car
    Given User clicks on ReceivePayment
    And User captures CashPosting <CashPosting>
    And User Selects All Transaction
    And User posts the Transaction
    And User Logout from WFS Application 
    Then User confirms the Logout
  
    Examples: 
      | CashPosting |
      | 9000        |
