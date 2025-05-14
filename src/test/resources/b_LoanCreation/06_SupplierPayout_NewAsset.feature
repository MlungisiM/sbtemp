@TS06
Feature: To make a Payout to Supplier after successful Loan creation

  Scenario Outline: Make a Payment to Supplier
  	#Given User Launches WFS Application
    #When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW		
    #And User captures Login credentials "<UserID>" "<Password>"
	#And User logged onto WFS
    And User navigates to Payment Processing
    And User clicks on Quick Receive Payment	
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
      | Schema | UserID| Password| PaymentOrgType | DebitCredit | CashPosting |GlobalSearch     | Organisation |
      | SBSA   | Lufuno| P@ssw0rd| Supplier       | Credit      | 16000       |CITROENV813SBSA17| MahindraSA      |