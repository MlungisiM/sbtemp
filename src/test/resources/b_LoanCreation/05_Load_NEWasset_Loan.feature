@TS05
Feature: To Create the Loan for New Car from Loan Management on WFS

  Scenario Outline: Creation of Loan for New Car  	
    Given User navigated to LoanManagementMenu
    And User clicks on CreateLoan
    And User selects the DealerLink <Dealer>
        # Motolink, AstonCars, HavalSprings, TiffanyCars
    And selects  IdColumn1 "<IdColumn1>"
	     #Supplier
    #And User clicks the SupplierLink <Supplier>
        # HavalSA, MahindraSA, RenaultSA, TiffanyCars    
    And User selects the FinancePlan <FP>
    	# HavalNewP, MahindraNewP
    And User captures LoanDetails <InvoiceNumber>
    And User captures ItemDetails "<Make>" "<Model>" "<Derivative>"
    And User captures DescriptiveData <Vin>
	And User captures FinancialDetails <GrossCost>
	And User captures OverrideDetails "<AlertStatus>" "<Narrative>" "<ApproverComments>"
	And User selects Overrridden on AlertStatus
	And User clicks on Accept Button	
	And User Confirms the Loan
	#And User clicks on Accept Button
	#And User Confirms the Loan
	#And User Logout from WFS Application 
    #And User confirms the Logout
    #And User Launches WFS Application
   #And Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW		
   #And User captures Login credentials "<UserID1>" "<Password1>"
   #And User logged onto WFS
   #And User navigates to CoAuthorisation
   #And User clicks on Referral Suspense
	#And User clicks on Identification in the TEXTBOX "<Identification>"
	#And User selects the StockItem
	#And User clicks on Resubmit
	#And User clicks on Continue
	#And User Logout from WFS Application 
    #Then User confirms the Logout
	

    Examples: 
      | Schema | UserID| Password|UserID1|Password1  | InvoiceNumber    | Make | Model  | Derivative | Vin              | GrossCost | Dealer   |IdColumn1| FP        | Narrative |Narrative | AlertStatus  | ApproverComments |Identification   |
      | SBSA   | Lufuno| P@ssw0rd|BEManagerT|P@ssw0rd| SBSAVersion708_A | Tata | Indigo | 16   	  | CITROENV813SBSA17| 16000	 | Kelston |MahindraSA | MahindraNewP | Override  |Override  | OVERRIDDEN   | Approved         |CITROENV813SBSA17|




