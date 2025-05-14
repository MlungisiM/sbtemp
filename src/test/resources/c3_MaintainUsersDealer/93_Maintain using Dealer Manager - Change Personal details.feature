@TS93
Feature: Maintain Users using Dealer Manager

  Scenario Outline: Maintain a Users through Dealer Manager for changing Personal details of the user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
	And User logged onto WFS
    And User navigates to Administration
	And User clicks on Users
	And User searches for SelectUser <ViewUser> 
    And User clicks on Maintain <Maintain>
	And User captures Userdetails "<FirstName>" "<SurName>" "<Email>" "<Position>"
	Then User clicks on Save	
	
  
    Examples: 
      | Schema | UserID     | Password | ViewUser  | Maintain|  FirstName | SurName | Email                   | Position      |
      | SBSA   | Carol.Nolo | P@ssw0rd | CarolNolo | Edit    |  Carol     | Nolo    | Carol.Nolo@Woodford.com | DealerManager |
