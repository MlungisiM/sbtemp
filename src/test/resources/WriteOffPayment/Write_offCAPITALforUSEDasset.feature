@TS249
Feature: To Write Off Capital for USED Asset from Payment Processing on WFS

  Scenario Outline: Write off Capital for Used Asset.  
  	Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW		
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
    And User navigates to Payment Processing
    And User clicks on Quick Write Off	
	And User selects PaymentOrgType <PaymentOrgType>
		# Customer, Dealer, Supplier & Third Party
	And User captures Organisation <Organisation>
		# Motolink, AstonCars
   And User selects PaymentCategory <PaymentCategory2>
		# Goodwill, Irrecoverable, Other
   And User clicks enter on effective date
	And User selects DebitCredit <DebitCredit>
		# Debit, Credit
	And User captures WriteOffAmount <WriteOffAmount>
	And User captures GlobalSearch "<GlobalSearch>"
    Then User posts the Transaction
  Examples: 
      | Schema | UserID| Password | PaymentOrgType|PaymentCategory2|DebitCredit| WriteOffAmount|GlobalSearch     | Organisation |
      | SBSA   | Lufuno| P@ssw0rd | Dealer        |Other           |Debit      | 9000          |ACC96DV579LOAN43B| Motolink     |