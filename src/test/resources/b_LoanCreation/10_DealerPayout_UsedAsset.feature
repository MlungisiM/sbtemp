@TS10
Feature: To make a Payout to Dealer after successful Loan creation

  Scenario Outline: Make a Payment to Dealer
   	Given User Launches WFS Application
  When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW		
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
    And User navigates to Payment Processing
    And User clicks on Quick Receive Payment	
	And User selects PaymentOrgType <PaymentOrgType>
		# Customer, Dealer, Supplier & Third Party
	And User captures Organisation <Organisation>
       	# Motolink, AstonCars, HavalSprings, TiffanyCars  
	And User selects DebitCredit <DebitCredit>
		# Debit, Credit
	And User captures CashPosting <CashPosting>
	And User captures GlobalSearch "<GlobalSearch>"
    And User posts the Transaction
    And User Logout from WFS Application 
    Then User confirms the Logout
  
    Examples: 
      | Schema | UserID| Password | PaymentOrgType | DebitCredit | CashPosting | GlobalSearch     | Organisation |
      | SBSA   | Lufuno| P@ssw0rd | Dealer         | Credit      | 8000        | PEC27AV569LOAN55A| Kelston      |