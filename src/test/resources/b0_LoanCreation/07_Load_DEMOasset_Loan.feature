@TS07
Feature: To Create the Loan for Demo Car from Loan Management on WFS

  Scenario Outline: Creation of Loan for Demo Car
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigated to LoanManagementMenu
    When User clicks on CreateLoan
    And User selects the dealer link "<Dealer>"
    	# Motolink, AstonCars, HavalSprings, TiffanyCars
    And selects supplier "<supplier>"
	    #Supplier
    And User selects the FinancePlan <FP>
    	# HavalDemoP, MahindraDemoP
    And User captures LoanDetails <InvoiceNumber>
    And User captures ItemDetails "<Make>" "<Model>" "<Derivative>"
    And User captures Demo Descriptive Data "<Kilometres>"
	And User captures FinancialDetails <GrossCost>
	And User captures OverrideDetails "<AlertStatus>" "<Narrative>" "<ApproverComments>"
	And User selects Overrridden on AlertStatus
	And User clicks on Accept Button
	And User Confirms the Loan

    Examples:
      | Schema | UserID | Password | InvoiceNumber  | Make | Model  | Derivative |  |  | Kilometres | GrossCost | Dealer  | supplier   | FP            | Narrative | Narrative | AlertStatus | ApproverComments |  |
      | SBSA   | Lufuno | P@ssw0rd | A002Version813 | Tata | Indigo | 16         |  |  | 35000      | 11000     | Kelston | MahindraSA | MahindraDemoP | Override  | Override  | OVERRIDDEN  | Approved         |  |
      
      




