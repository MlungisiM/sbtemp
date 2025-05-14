@TS24
Feature: To recover the supplier payout for NEW Loan

  Scenario Outline: Bank Recover the Payment from Supplier for New Car    
    Given User navigates to Payment Processing
    When User clicks on Quick Receive Payment	
	And User selects PaymentOrgType <PaymentOrgType>
		# Customer, Dealer, Supplier & Third Party
	And User captures Organisation <Organisation>
		# HavalSA, MahindraSA
	And User selects DebitCredit <DebitCredit>
		# Debit, Credit
	And User captures CashPosting <CashPosting>
    And User captures GlobalSearch "<GlobalSearch>"
    Then User posts the Transaction
  
    Examples: 
      | PaymentOrgType | DebitCredit | CashPosting | GlobalSearch     | Organisation |
      | Supplier       | Debit       | 16000       | CITROENV813SBSA13| MahindraSA      |
