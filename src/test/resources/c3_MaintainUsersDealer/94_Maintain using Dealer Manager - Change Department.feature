@TS94
Feature: Maintain Users using Dealer Manager

  Scenario Outline: Maintain a Users through Dealer Manager for changing Department of the user
    Given User navigates to Administration
	When User clicks on Users
	And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
	And User updates Department <Department>
	Then User clicks on Save	
	
  
    Examples:
      | SelectedUser | Maintain | Department     |
      | Aubrey       | Edit     | Dealer Manager |
