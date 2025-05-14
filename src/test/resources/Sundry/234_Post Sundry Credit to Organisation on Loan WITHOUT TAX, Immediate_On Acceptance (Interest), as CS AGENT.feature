@TS234
Feature: To Post Interest sundry credit to Loan on Supplier directly on WFS

  Scenario Outline:Post Interest sundry credit to Loan on Supplier directly
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And Enter Loan VIN number  <VINNumber>  
	And User Clicks Loan VIN Number 
	And User Clicks Options
	And User clicks Sundry Options
	And User selects To <To>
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
    Then Clicks Submit For Review Button
	
	
 Examples: 
      | Schema | UserID       | Password |VINNumber	       |To	|DebitCredit1| Cost |Taxable|Timing                 |ItemCategory|
      | SBSA   | TesterCSAgent| P@ssw0rd|LNBRCFBK4PB348546|BAIC|Credit      | 1200 |Yes    |Immediate/On Acceptance|Interest    | 
      
@Assign
Feature: To Assign Post Interest sundry credit to Loan on Supplier directly to approver.

  Scenario Outline:Assign Post Interest sundry credit to Loan on Supplier directly to approver.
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
Feature: To Approve assigned Post Interest sundry credit to Loan on Supplier directly to approver.


  Scenario Outline:Approve Post Interest sundry credit to Loan on Supplier directly to approver.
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