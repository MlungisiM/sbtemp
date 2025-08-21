@TS86
Feature: Create Users using Dealer Manager

  Scenario Outline: Creation of an user Dealer Finance
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
	When User clicks on Users
	And User clicks on CreateUser
	And User captures UserName
	And Select the Department <Department>
	And User clicks on Next
	And User selects Organisation <Organisation>
	And User captures Userdetails "<FirstName>" "<SurName>" "<Position>"
	Then User clicks on Save	
	
  
    Examples:
      | Department    | Organisation | FirstName | SurName |  Position |Schema|UserID|Password|
	  | DealerFinance | ABSA         | Finance   | Dealer  |  DEFinan  |SBSA  |Lufuno|P@ssw0rd|

  Scenario Outline: Creation of an user Dealer Manager
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    When User clicks on Users
    And User clicks on CreateUser
    And User captures UserName
    And Select the Department <Department>
    And User clicks on Next
    And User selects Organisation <Organisation>
    And User captures Userdetails "<FirstName>" "<SurName>" "<Position>"
    Then User clicks on Save


    Examples:
  | Department    | Organisation | FirstName | SurName | Schema | Position |UserID|Password|
  | DealerManager | ABSA         | Admin     | Dealer  |  SBSA  | DEAdmin  |Lufuno|P@ssw0rd|


  Scenario Outline: Creation of an user Dealer Stock
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    When User clicks on Users
    And User clicks on CreateUser
    And User captures UserName
    And Select the Department <Department>
    And User clicks on Next
    And User selects Organisation <Organisation>
    And User captures Userdetails "<FirstName>" "<SurName>" "<Position>"
    Then User clicks on Save


    Examples:
      | Schema|UserID|Password | Department  | Organisation | FirstName | SurName | Position |
      | SBSA  |Lufuno|P@ssw0rd | DealerStock | ABSA         | Stock     | Dealer  | DEStock  |


  Scenario Outline: Creation of an user Dealer Admin
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigates to Administration
    When User clicks on Users
    And User clicks on CreateUser
    And User captures UserName
    And Select the Department <Department>
    And User clicks on Next
    And User selects Organisation <Organisation>
    And User clicks on Save



    Examples:
      |Schema|UserID|Password  | Department  | Organisation |
      |SBSA  |Lufuno|P@ssw0rd  | DealerAdmin | ABSA         |
