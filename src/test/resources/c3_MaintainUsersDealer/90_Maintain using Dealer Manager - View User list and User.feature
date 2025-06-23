@TS90
Feature: Maintain Users using Dealer Manager

  Scenario Outline: Maintain a Users through Dealer Manager for Viewing user lists and user 
    Given User navigates to Administration
	When User clicks on Users	
    And User searches for SelectUser <SelectedUser>
    Then User clicks on Maintain <Maintain>

      
    Examples:
      | SelectedUser | Maintain |
      | a105579      | View      |
