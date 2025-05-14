@TS36
Feature: To recover the Dealer payout for Used Loan

  Scenario Outline: Bank Recover the Payment from Dealer for Used Car    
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
    And User posts the Transaction
    And User Logout from WFS Application 
    Then User confirms the Logout
  
    Examples: 
      | Schema | UserID    | Password | PaymentOrgType | DebitCredit | CashPosting | GlobalSearch     | Organisation|
      | SBSA   | Lufuno    | P@ssw0rd | Dealer         | Debit       | 9000        | MAZDACV823SBSA112| Kelston     |
