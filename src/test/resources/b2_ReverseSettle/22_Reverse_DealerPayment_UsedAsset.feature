@TS22
Feature: To reverse the Dealer Deposit payment by Bank for Used Loan

  Scenario Outline: Bank Reverse the Payment from Dealer for a Used car
    Given User clicks on ReceivePayment
    And User selects DebitCredit <DebitCredit>
		# Debit, Credit
    And User captures CashPosting <CashPosting>
    And User Selects All Transaction
    And User posts the Transaction
    And User Logout from WFS Application 
    Then User confirms the Logout
  
    Examples: 
      | DebitCredit | CashPosting |
      | Credit      | 9000        |
