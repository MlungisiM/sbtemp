@TS82
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain a Users through BE support for changing Department of the user
    Given User navigates to Administration
    When User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User updates Department <Department>
    Then User clicks on Save


    Examples:
      | SelectedUser | Maintain | Department |
      | Aubrey       | Edit     | BEManager  |
