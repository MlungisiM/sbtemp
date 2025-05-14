@TS09
Feature: To Create the Loan for Used Car from Loan Management on WFS

  Scenario Outline: Creation of Loan for Used Car
    Given User navigated to LoanManagementMenu
   When User clicks on CreateLoan
   And User selects the DealerLink <Dealer>
       	# Motolink, AstonCars, HavalSprings, TiffanyCars   
   And User clicks on No Supplier   	
   And User selects the FinancePlan <FP>
    	# UsedP   
   And User captures LoanDetails <InvoiceNumber>
    #And User captures MMCode
    And User clicks skipButton
    And User captures ItemDetails "<Make>" "<Model>" "<Variant>" 
    And User captures UsedDescriptiveData "<Vin>" "<RegistrationNumber>" "<ModelYear>""<Kilometres>"
	And User captures FinancialDetails <GrossCost>	
	And User captures OverrideDetails "<AlertStatus>" "<Narrative>" "<ApproverComments>"
	And User selects Overrridden on AlertStatus
	And User clicks on Accept Button	
	And User Confirms the Loan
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
      | Schema | UserID| Password |UserID1    | Password1 | Dealer   | FP    |InvoiceNumber |MMCode   | Vin              | RegistrationNumber| ModelYear|Kilometres |GrossCost  | TitleReference | Narrative | Make     | Model | Variant             |  Narrative | AlertStatus  | ApproverComments |Identification|
      | SBSA   | Lufuno| P@ssw0rd |BEManagerT|P@ssw0rd  | Kelston | UsedP |J002VERSION708  |26530380 | MAZDACV823SBSA113| HPR389GP		   |  2020    |100000     |9000	    | Used0003       | Override  | HYUNDAI  | VENUE | VENUE 1.6 EXECUTIVE |  Override  | OVERRIDDEN   | Approved         |MAZDACV823SBSA113|
      




