@TS95
Feature: Maintain Users using Dealer Manager

  Scenario Outline: Maintain a Users through Dealer Manager for Resetting password of the user
    Given User navigates to Administration
	When User clicks on Users
	And User searches for SelectUser <ViewUser> 
    And User clicks on Maintain <Maintain>
	And User clicks on ResetPassword	
	And User clicks on Save
	And User Logout from WFS Application 
    Then User confirms the Logout	
	
  
    Examples: 
      | ViewUser  | Maintain|
      | CarolNolo | Edit    |
