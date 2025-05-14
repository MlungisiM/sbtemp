@TS246
Feature: To Write Off Capital for Demo Asset from Payment Processing on WFS

  Scenario Outline: Write off Capital for Demo Asset.  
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
   And User selects PaymentCategory <PaymentCategory >
		# Goodwill, Irrecoverable, Other
   And User clicks enter on effective date
	And User selects DebitCredit <DebitCredit>
		# Debit, Credit
	And User captures WriteOffAmount <WriteOffAmount>
	And User captures GlobalSearch "<GlobalSearch>"
    Then User posts the Transaction
  Examples: 
      | Schema | UserID| Password | PaymentOrgType|PaymentCategory |DebitCredit| WriteOffAmount|GlobalSearch     | Organisation |
      | SBSA   | Lufuno| P@ssw0rd | Dealer        |Other           |Debit      | 190000         |NPNISS222SBSA1111| Motolink     |