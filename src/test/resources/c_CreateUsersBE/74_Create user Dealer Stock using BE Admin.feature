@TS74
Feature: To create an user DealerStock role using BE Admin profile

  Scenario Outline: Creation of an user Dealer Stock
    Given User navigates to Administration
	When User clicks on Users
	And User clicks on CreateUser
	And User captures UserName
	And Select the Department <Department>
	And User clicks on Next
	And User selects Organisation <Organisation>
	And User captures Userdetails "<FirstName>" "<SurName>" "<Email>" "<Position>"
	Then User clicks on Save	
	
  
    Examples:
		|  | Department  | Organisation | FirstName | SurName | Email             | Position |
		|  | DealerStock | ABSA         | Stock     | Dealer  | DE.Stock@SBSA.com | DEStock  |
