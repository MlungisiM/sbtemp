@PostBatch500
Feature: To Post Batch with 500 items

  Scenario Outline: Dealer Payment of over 500 items
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And User navigates to Payment Processing
	And Clicks Dealer Payment
	And Clicks Create
	And Clicks globalSearch OrganisationTable
	And User captures DealerName in the TEXTBOX "<DealerName>"
	And Clicks on OrganisationTable Column "<HERTZ>"
	And Clicks Select Organisation Button
    Then User adds items to payment basket 
 

   
  
    Examples: 
      | Schema | UserID    | Password | DealerName   |IdColumn   |PageSizeSelection|PageRecordsInfo |
      | SBSA   | Lufuno    | P@ssw0rd | HERTZ        |HERTZ      |100		       |   >500         |

  