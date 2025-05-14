@TS89
Feature: Create Users using Dealer Manager

  Scenario Outline: Creation of an user Dealer Admin
    Given User navigates to Administration
	When User clicks on Users
	And User clicks on CreateUser
	And User captures UserName <UserName>
	And Select the Department <Department>
	And User clicks on Next
	And User selects Organisation <Organisation>
	And User clicks on Save
	And User Logout from WFS Application 
    Then User confirms the Logout	
	
  
    Examples: 
      | UserName         | Department  | Organisation | 
      | Test_DealerAdmin | DealerAdmin | ArnoldChatz  |
