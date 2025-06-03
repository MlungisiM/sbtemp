@DayEndRunner
Feature: Day End Runner



Scenario Outline: Launching the WFS Application
Given User Launches WFS Application
When Select the DealingCompany <Schema>
#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
And User captures Login credentials "<UserID>" "<Password>"
And User logged onto WFS
And User clicks Dealing Company Selection
And User clicks SBSA
And Clicks Select Organisation Button
And User navigates to SystemAdmin
And User clicks on DayEndRunner
And User clicks on CloseSystem
And User clicks IncrementSystemDate 
#And User waits for EODProgress
Then User clicks on OpenSystem




Examples:
| Schema | UserID     | Password |
| SBSA   | A159225    | Passc0de1|	
	