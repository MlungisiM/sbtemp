@Attachments
Feature: To Attach same name documents on a Loan

  Scenario Outline: Attaching of same name documents on a loan
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    And Enter VINNumber <VINNumber>  
	And Clicks StockHeader 
	And User Clicks View
	And User Clicks Add Note
	And User Add File 
    Then User Clicks save
   
  
    Examples: 
      | Schema | UserID    | Password | VINNumber        |FilPath                                                          |
      | SBSA   | Lufuno    | P@ssw0rd |TATAOENV833SBSA29 |"C:\Users\a159225\OneDrive - Standard Bank\Pictures\TESTDOC1.jpg"|