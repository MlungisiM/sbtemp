@TS83
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain a Users through BE support for Resetting password of the user
    Given User navigates to Administration
    When User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on ResetPassword
    And User clicks on Save
    Then User verifies that new password is saved
	
  
    Examples:
      | SelectedUser | Maintain |
      | Aubrey       | Edit     |
