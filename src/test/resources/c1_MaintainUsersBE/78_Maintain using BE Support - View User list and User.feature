@TS78
Feature: Maintain Users using BE Support

  Scenario Outline: Maintain a Users through BE support for Viewing user lists and user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
	And User clicks on Users
    And User searches for SelectUser <SelectedUser>
    Then User clicks on Maintain <Maintain>
      
    Examples:
      | SelectedUser | Maintain | UserID | Password | Schema |
      | lastuser      | View     | Lufuno | P@ssw0rd | SBSA   |


  Scenario Outline: Maintain a Users through BE support for Delete the user from the list
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    And User clicks on Users
    And User searches for SelectUser <ViewUser>
    Then User clicks on Maintain <Maintain>

    Examples:
      | ViewUser   | Maintain |Schema|UserID|Password|
      | lastuser   | Delete   |SBSA  |Lufuno|P@ssw0rd|


  Scenario Outline: Maintain a Users through BE support for Disable and Re-enable the user from users list
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    And User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on Enable to disable
    And User clicks on Save
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on Enable to enable
    And User clicks on Save


    Examples:
      | SelectedUser | Maintain | UserID   | Password   | Schema |
      | OBJ_UserSelect_Entry_1       | Edit     | Lufuno | P@ssw0rd | SBSA   |


  Scenario Outline: Maintain a Users through BE support for changing Personal details of the user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    And User clicks on Users
    And User searches for SelectUser <ViewUser>
    And User clicks on Maintain <Maintain>
    And User captures Userdetails "<FirstName>" "<SurName>" "<Position>"
    Then User clicks on Save


    Examples:
      | Schema | UserID   | Password   | ViewUser | Maintain | FirstName | SurName |  | Position                     |
      | SBSA   | Lufuno | P@ssw0rd | Aubrey   | Edit     | Manager   | BE      |  | Business Enablement EManager |


  Scenario Outline: Maintain a Users through BE support for changing Department of the user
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
      | SelectedUser | Maintain | Department |Schema|UserID|Password|
      | Aubrey       | Edit     | BEManager  |SBSA  |Lufuno|P@ssw0rd|


  Scenario Outline: Maintain a Users through BE support for Resetting password of the user
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    When User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on ResetPassword
    And User clicks on Save
    Then User verifies that the changes are saved


    Examples:
      | SelectedUser | Maintain |Schema|UserID|Password|
      | Aubrey       | Edit     |SBSA  |Lufuno|P@ssw0rd|


  Scenario Outline: Maintain any Users and Lock user with Incorrect password
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And user confirms user has been locked out
    And User captures Login credentials "<UserID1>" "<Password1>"
    And User logged onto WFS
    And User navigates to Administration
    And User clicks on Users
    And User searches for SelectUser <SelectedUser>
    And User clicks on Maintain <Maintain>
    And User clicks on Enable to enable
    Then User clicks on Save


    Examples:
      | Schema | UserID            | Password | UserID1 | Password1 | SelectedUser             | Maintain |
      | SBSA   | Charne.Terblanche | 12345    | Lufuno  | P@ssw0rd  | CharneTerblanche         | Edit     |


#  Scenario Outline: Maintain any Users and Forgot and self reset password
#    Given User clicks on ForgotPassword
#    When User captures username <UserID>
#    And User captures SecretQnA <SecreteQnA>
#    Then User clicks on Submit
#
#
#    Examples:
#      | UserID | SecreteQnA |
#      | DAGQLRUL | JHB      |
