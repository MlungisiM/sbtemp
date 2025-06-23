@TS76
Feature: To create an user SupplierAdmin role using BE Admin profile

  Scenario Outline: Creation of an user Supplier Admin
    Given User navigates to Administration
	When User clicks on Users
	And User clicks on CreateUser
	And User captures UserName
	And Select the Department <Department>
	And User clicks on Next
	And User selects Organisation <Organisation>
	And User captures Userdetails "<FirstName>" "<SurName>" "<Email>" "<Position>"
	And User clicks on Save	
	And User Logout from WFS Application 
    Then User confirms the Logout
	
  
    Examples:
		|  | Department    | Organisation | FirstName | SurName | Email             | Position |
		|  | SupplierAdmin | ABSA         | Admin     | Supplir | BE.Suplr@SBSA.com | BESupler |
