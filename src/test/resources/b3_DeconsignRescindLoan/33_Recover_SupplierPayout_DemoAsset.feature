@TS33
Feature: To recover the supplier payout for Demo Loan

  Scenario Outline: Bank Recover the Payment from Supplier for Demo Car
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS   
    And User navigates to Payment Processing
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
      | Schema | UserID    | Password | PaymentOrgType | DebitCredit | CashPosting | GlobalSearch     | Organisation |
      | SBSA   | Lufuno    | P@ssw0rd | Supplier       | Debit       | 12000       | DEJDE1V706LOAN54B| MahindraSA      |
