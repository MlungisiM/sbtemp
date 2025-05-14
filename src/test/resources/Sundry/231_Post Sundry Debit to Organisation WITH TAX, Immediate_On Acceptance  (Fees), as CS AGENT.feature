@TS231
Feature: To Post Fees sundry debit to Supplier directly on WFS

  Scenario Outline:Post Fees sundry debit to Supplier directly
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And User navigates to Payment Processing Menu
	And User clicks on Sundry
	And selects  IdColumn "<IdColumn>"
	     #Dealer,Supplier
	And User Clicks Select Organisation
	And User captures Invoice Number in the TEXTBOX "<InvoiceNumber>"
	And User selects DebitCredit1 <DebitCredit1>
		# Debit, Credit
	And User selects Taxable <Taxable>
		# No,Yes
	And User selects Timing <Timing>
		#Immediate/on Acceptance,Within Rollup
	And User selects Item Category <ItemCategory>
	#Administration Fee,Conversion Fee,Initial Documentation Fee,Interest,Sundry    
    And User captures Cost <Cost>
    And Clicks Add Item
	Then User clicks on Apply
	
	
 Examples: 
      | Schema | UserID         | Password|IdColumn   |InvoiceNumber|DebitCredit1| Cost|Taxable|Timing                 |ItemCategory |
      | SBSA   | TesterCSAgent  | P@ssw0rd|MahindraSA|RegularFee1  |Debit       | 800 |Yes    |Immediate/On Acceptance|Regular Fee 1|
      
@Assign
Feature: To Assign Post Fees sundry debit to Supplier directly to approver.

  Scenario Outline:Assign Post Fees sundry debit to Supplier directly to approver.
    Given User Launches WFS Application
        And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
        And User navigates to Work Menu
       And User clicks Work Admin Submenu	
	And User Clicks on Work category table 
	And User Clicks Edit
And User selects Assigned To <TesterCSManager>
       And User Clicks Assign
   And User Logout from WFS Application 
   Then User confirms the Logout
	
	
	
	
 Examples: 
      | Schema | UserID    | Password|To	|
      | SBSA   | BEManagerT| P@ssw0rd|TesterCSManager|
      
@Approve
Feature: To Approve assigned Post Fees sundry debit to Supplier directly to approver.


  Scenario Outline:Approve Post Fees sundry debit to Supplier directly to approver.
    Given User Launches WFS Application
        And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
        And User navigates to Work Menu
       And User clicks Work Admin Submenu	
	And User Clicks on Work category table 
	And User Clicks Edit
	And User selects Status "<Accepted>"
       And User Clicks Change
   And User Logout from WFS Application 
   Then User confirms the Logout
	
	
	
	
 Examples: 
      | Schema | UserID         |Password|Status|
      | SBSA   | TesterCSManager|P@ssw0rd|Accepted|   