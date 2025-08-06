@TS09
Feature: To Create the Loan for Used Car from Loan Management on WFS

  Scenario Outline: Creation of Loan for Used Car
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigated to LoanManagementMenu
   And User clicks on CreateLoan
   And User selects the dealer link "<Dealer>"
       	# Motolink, AstonCars, HavalSprings, TiffanyCars   
   And User clicks on No Supplier   	
   And User selects the FinancePlan <FP>
    	# UsedP   
   And User captures LoanDetails <InvoiceNumber>
    And User clicks skipButton
    And User captures used car loan ItemDetails "<Make>" "<Model>" "<Variant>" "<ModelYear>"
    And User captures Used Descriptive Data "<ModelYear>" "<Kilometres>"
	And User captures FinancialDetails <GrossCost>	
	And User captures OverrideDetails "<AlertStatus>" "<Narrative>" "<ApproverComments>"
    And User selects Overrridden on AlertStatus
    And User clicks on Accept Button
    Then User Confirms the Loan

    Examples:

      | Schema | UserID | Password | Dealer  | FP    | InvoiceNumber  | Make    | Model | Variant             | Kilometres | GrossCost | AlertStatus | Narrative | ApproverComments | ModelYear |
      | SBSA   | Lufuno | P@ssw0rd | Kelston | UsedP | J003VERSION813 | HYUNDAI | 2020  | VENUE 1.6 EXECUTIVE | 10000      | 8000      | OVERRIDDEN  | Override  | Approved         |2020       |




