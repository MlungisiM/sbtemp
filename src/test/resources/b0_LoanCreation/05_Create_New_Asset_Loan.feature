@TS05
Feature: To Create the Loan for New Car from Loan Management on WFS

  Scenario Outline: Creation of Loan for New Car
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigated to LoanManagementMenu
    And User clicks on CreateLoan
    And User selects the dealer link "<Dealer>"
        # Motolink, AstonCars, HavalSprings, TiffanyCars
    And selects supplier "<supplier>"
	     #Supplier
    #And User clicks the SupplierLink <Supplier>
        # HavalSA, MahindraSA, RenaultSA, TiffanyCars    
    And User selects the FinancePlan <FP>
    	# HavalNewP, MahindraNewP
    And User captures LoanDetails <InvoiceNumber>
    And User captures ItemDetails "<Make>" "<Model>" "<Derivative>"
    And User captures Descriptive Data
	And User captures FinancialDetails <GrossCost>
	And User captures OverrideDetails "<AlertStatus>" "<Narrative>" "<ApproverComments>"
	And User selects Overrridden on AlertStatus
	And User clicks on Accept Button	
	Then User Confirms the Loan
	

    Examples:
      | Schema | UserID | Password |  |  | InvoiceNumber    | Make | Model  | Derivative |  | GrossCost | Dealer  | supplier   | FP           | Narrative | Narrative | AlertStatus | ApproverComments |  |
      | SBSA   | Lufuno | P@ssw0rd |  |  | SBSAVersion813_A | Tata | Indigo | 16         |  | 18000     | Kelston | MahindraSA | MahindraNewP | Override  | Override  | OVERRIDDEN  | Approved         |  |




