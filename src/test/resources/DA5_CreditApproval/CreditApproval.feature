@CreditApproval
Feature: To Load a Credit Approval 

  Scenario Outline: To Load a Credit Approval
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to LoanManagementMenu
	And Clicks on Credit Approval
	And Clicks on Create
	And Selects Dealer  from idColumn "<DealerName>"
	And selects  IdColumn2 "<IdColumn2>"
	     #Supplier
	#And Clicks globalSearch OrganisationTable
	#And User captures SupplierName in the TEXTBOX "<SupplierName>"
	And Selects Finance Plan  from PlanRefId "<FP>"
	And User captures ItemDetails "<Make>" "<Model>" "<Derivative>"
	And User captures DemoDescriptiveData "<Vin>" "<RegistrationNumber>"
	And User captures FinancialDetails <GrossCost>
	Then User clicks on Update
	
	
	
Examples: 
| Schema | UserID  | Password |DealerName   |IdColumn2  |FP              |Make  | Model   |Derivative |Vin                 |RegistrationNumber| GrossCost|   
| SBSA   |Lufuno   | P@ssw0rd |Kelston      |MahindraSA |MahindraDem-P  |Haval |H2       |1.6   	 |CREDIT123SBSA21111    |HP98HHGP          | 30000	 |
  
