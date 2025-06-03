@TS247
Feature: To Write Off Interest for Demo Asset from Payment Processing on WFS

  Scenario Outline: Write off Interest for Demo Asset.  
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
	And User captures WriteOffInterest <WriteOffInterest>
	And User captures GlobalSearch1 "<GlobalSearch1>"
    Then User posts the Transaction
  Examples: 
      | Schema | UserID| Password | PaymentOrgType|PaymentCategory|DebitCredit| WriteOffInterest|GlobalSearch1 | Organisation |VINNumber        |
      | SBSA   | Lufuno| P@ssw0rd | Dealer        |Goodwill       |Debit      | 2619.66         |31109518	        | Kelston      |DEJDE1V706LOAN55B |