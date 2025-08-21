@TS90
Feature: Maintain Users using Dealer Manager

  Scenario Outline: Maintain a Users through Dealer Manager for Viewing user lists and user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
	When User clicks on Users	
    And User searches for SelectUser <SelectedUser>
    Then User clicks on Maintain <Maintain>

      
    Examples:
      | SelectedUser | Maintain |Schema|UserID|Password|
      | lastuser     | View     |SBSA  |Lufuno|P@ssw0rd|

  Scenario Outline: Maintain a Users through Dealer Manager for Delete the user from the list
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    When User clicks on Users
    And User searches for SelectUser <SelectedUser>
    Then User clicks on Maintain <Maintain>

    Examples:
      | SelectedUser | Maintain |Schema|UserID|Password|
      | lastuser     | Delete   |SBSA  |Lufuno|P@ssw0rd|

  Scenario Outline: Maintain a Users through Dealer Manager for Disable and Re-enable the user from users list
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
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
      | SelectedUser | Maintain | Schema|UserID|Password|
      | Aubrey       | Edit     |SBSA   |Lufuno|P@ssw0rd|

  Scenario Outline: Maintain a Users through Dealer Manager for changing Personal details of the user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    And User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User captures Userdetails "<Position>" "<FirstName>" "<SurName>"
    Then User clicks on Save


    Examples:
      | Schema | UserID | Password | SelectedUser | Maintain | FirstName | SurName | Position       |
      | SBSA   | Lufuno | P@ssw0rd | Aubrey       | Edit     | Tony      | Stark   | Dealer Manager |

  Scenario Outline: Maintain a Users through Dealer Manager for changing Department of the user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    When User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User updates Department <Department>
    Then User clicks on Save


    Examples:
      | SelectedUser | Maintain | Department     |Schema | UserID | Password |
      | aubrey       | Edit     | Dealer Manager |SBSA   | Lufuno | P@ssw0rd |



  Scenario Outline: Maintain a Users through Dealer Manager for Resetting password of the user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    And User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on ResetPassword
    And User clicks on Save
    Then User verifies that the changes are saved

    Examples:
      | SelectedUser | Maintain |Schema | UserID | Password |
      | Aubrey       | Edit     |SBSA   | Lufuno | P@ssw0rd |