@TS26
Feature: To Deconsign the Demo asset Loan 

  Scenario Outline: Deconsign the Demo asset Loan
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigated to LoanManagementMenu
    And User clicks on StockList
    And User searches Identification <Identification>
    And User selects the StockItem
    And  User clicks on DeconsignAgreement
    And User selects alert status
    Then User clicks on Deconsign
  
    Examples: 
      | Schema | UserID    | Password | Identification   |
      | SBSA   | Lufuno    | P@ssw0rd | CIVICH133SBSA1116| 

