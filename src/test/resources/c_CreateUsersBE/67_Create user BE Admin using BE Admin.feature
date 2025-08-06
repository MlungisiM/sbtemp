@TS67
Feature: To create an user BE Admin role using BE Admin profile

  Scenario Outline: Creation of an user BE Admin
	  Given User Launches WFS Application
	  When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW
	  And User captures Login credentials "<UserID>" "<Password>"
	  Then User logged onto WFS
	And User navigates to Administration
	And User clicks on Users
	And User clicks on CreateUser
	And User captures UserName
	And Select the Department <Department>
	And User clicks on Next
	And User selects Organisation <Organisation>
	And User captures Userdetails "<FirstName>" "<SurName>" "<Position>"
	Then User clicks on Save	
	
  
    Examples:
		| Schema | UserID | Password |  | Department | Organisation | FirstName | SurName |  | Position |
		| SBSA   | Lufuno | P@ssw0rd |  | BEAdmin    | ABSA         | Admin     | BE      |  | BEAdmin  |
