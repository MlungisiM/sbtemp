@Reporting
Feature: pulling of reports

@Reporting 
 Scenario Outline: pulling report LMS
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    Given User navigated to ReportsMenu
	And Clicks Reporting
	And Clicks Excel on Loan Movement Summary Report
	And Clicks generated
	Then Clicks Download
	  
   
	

	
Examples: 
| Schema | UserID    | Password |Name                           |
| SBSA   | Lufuno    | P@ssw0rd |Excel on LOAN MOVEMENT SUMMARY |

@Reporting
Scenario Outline: pulling report CUE
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    Given User navigated to ReportsMenu
	And Clicks Reporting
	And Clicks Excel on Credit Utilisation Extract Report
	And Clicks generated
	Then Clicks Download


	
	
Examples: 
| Schema | UserID    | Password |Name                               |
| SBSA   | Lufuno    | P@ssw0rd |Excel on CREDIT_UTILISATION_EXTRACT|

@Reporting
	Scenario Outline: pulling report DAG
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    Given User navigated to ReportsMenu
	And Clicks Reporting
	And Clicks Excel on Delinquency and Ageing Report
	And Clicks generated
	Then Clicks Download
	 
    
	
	
Examples: 
| Schema | UserID    | Password |Name                           |	
| SBSA   | Lufuno    | P@ssw0rd |Excel on DELINQUENCY AND AGEING|

@Reporting
	Scenario Outline: pulling report RA
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    Given User navigated to ReportsMenu
	And Clicks Reporting
	And Clicks PDF on Remittance Advice Report
	And Clicks generated
	Then Clicks Download
	 
    
	
	
Examples: 
| Schema | UserID    | Password |Name                    |
| SBSA   | Lufuno    | P@ssw0rd |PDF on REMITTANCE ADVICE|

@Reporting
	Scenario Outline: pulling report RADC
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    Given User navigated to ReportsMenu
	And Clicks Reporting
	And Clicks PDF on Remittance Advice Dealer Credit Only Report
	And Clicks generated
	Then Clicks Download
	 

	
	
Examples: 
| Schema | UserID    | Password |Name                                       |
| SBSA   | Lufuno    | P@ssw0rd |PDF on REMITTANCE ADVICE DEALER CREDIT ONLY|


@Reporting
	Scenario Outline: pulling report DSM
   Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	Then User logged onto WFS
    Given User navigated to ReportsMenu
	And Clicks Reporting
	And Clicks Excel on Daily Stock Movement Report	
	And Clicks generated
	Then Clicks Download
   

	
	
Examples: 
| Schema | UserID    | Password |Name                         |
| SBSA   | Lufuno    | P@ssw0rd |Excel on DAILY STOCK MOVEMENT|


