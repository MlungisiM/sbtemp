@TS65
Feature: To Amend Interest free Period on New Asset to maturity date on WFS

  Scenario Outline:To Amend charging profile on New Asset
   Launching the WFS Application
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
	And Enter Loan VIN number  <VINNumber>  
	And User Clicks Loan VIN Number 
	And User Clicks View
	And User Clicks Charging Profile Amend
	And user Selects Maturity Date
	And User clicks on Apply
	
	
	
	
 Examples:
| Schema | UserID | Password |VINNumber	       |Month|Year|
| SBSA   | Lufuno | P@ssw0rd |PECNV539LOAN42114|June |2025|
