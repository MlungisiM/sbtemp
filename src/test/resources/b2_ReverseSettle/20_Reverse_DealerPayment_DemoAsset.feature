@TS20
Feature: To reverse the Dealer Deposit payment by Bank for Demo Loan

  Scenario Outline: Bank Reverse the Payment from Dealer for Demo Car
    Given User clicks on ReceivePayment
    And User selects DebitCredit <DebitCredit>
		# Debit, Credit
    And User captures CashPosting <CashPosting>
    And User Selects All Transaction
    Then User posts the Transaction
  
    Examples: 
      | DebitCredit | CashPosting |
      | Credit      | 12000       |
