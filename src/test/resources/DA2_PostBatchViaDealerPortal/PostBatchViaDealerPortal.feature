@PostBatchViaDealerPortal
Feature: To Post Batch via Dealer Portal

  Scenario Outline:Post Batch via  Dealer Portal
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Account Enquiry
    And Clicks Dealer Selection
   	And Clicks Dealer from idColumn "<WOODFORD >"
	And User navigates to Payment Processing
	And Clicks Dealer Payment
	And Clicks Create
	Then Clicks Make payment
 

   
  
    Examples: 
      | Schema | UserID    | Password |Dealer  |PageRecordsInfo|
      | SBSA   | Lufuno    | P@ssw0rd |WOODFORD|  >1000        |

  