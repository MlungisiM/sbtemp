@TS07
Feature: To Create the Loan for Demo Car from Loan Management on WFS

  Scenario Outline: Creation of Loan for Demo Car
    Given User navigated to LoanManagementMenu
    When User clicks on CreateLoan
    And User selects the DealerLink <Dealer>
    	# Motolink, AstonCars, HavalSprings, TiffanyCars
    And selects  IdColumn1 "<IdColumn1>"
	    #Supplier
    And User selects the FinancePlan <FP>
    	# HavalDemoP, MahindraDemoP
    And User captures LoanDetails <InvoiceNumber>
    And User captures ItemDetails "<Make>" "<Model>" "<Derivative>"
    And User captures DemoDescriptiveData "<Vin>" "<RegistrationNumber>" "<Kilometres>"
	And User captures FinancialDetails <GrossCost>
	And User captures OverrideDetails "<AlertStatus>" "<Narrative>" "<ApproverComments>"
	And User selects Overrridden on AlertStatus
	And User clicks on Accept Button
	And User Confirms the Loan
	#And User Launches WFS Application
    #And Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW		
    #And User captures Login credentials "<UserID>" "<Password>"
	#And User logged onto WFS
	#And User navigates to CoAuthorisation
	#And User clicks on Alert Override
	And User selects the Transaction
	#And User captures OverrideAll <Narrative>
	#And User clicks on Resubmit
	##And User Logout from WFS Application 
    ##Then User confirms the Logout


    Examples:
      | Schema | UserID | Password | InvoiceNumber  | Make | Model  | Derivative | Vin               | RegistrationNumber | Kilometres | GrossCost | Dealer  | IdColumn1  | FP            | Narrative | Narrative | AlertStatus | ApproverComments | Identification    |
      | SBSA   | Lufuno | P@ssw0rd | A002Version813 | Tata | Indigo | 16         | QACDE4V659LOAN6FG | HHH5P9             | 35000      | 11000     | Kelston | MahindraSA | MahindraDemoP | Override  | Override  | OVERRIDDEN  | Approved         | QACDE4V659LOAN64A |
      
      




