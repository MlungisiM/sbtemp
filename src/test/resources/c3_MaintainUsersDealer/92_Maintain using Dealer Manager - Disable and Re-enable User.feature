@TS92
Feature: Maintain Users using Dealer Manager

  Scenario Outline: Maintain a Users through Dealer Manager for Disable and Re-enable the user from users list
    Given User navigates to Administration
	When User clicks on Users
	And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on Enable to disable
    And User clicks on Save
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on Enable to enable
    And User clicks on Save



    Examples:
      | SelectedUser | Maintain |  |  |  |
      | Aubrey         | Edit     |  |  |  |
