@TS13
Feature: To Settle-up the Demo asset Loan 

  Scenario Outline: Settle the Demo asset Loan
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigated to LoanManagementMenu
    And User clicks on StockList
    And User searches Identification <Identification>
    And User selects the StockItem
    Then User clicks on Settle
  
    #Given User navigated to LoanManagementMenu
    #When User clicks on StockList
    #And User searches Identification <Identification>
    #And User selects the StockItem
    #Then User clicks on Settle

  
    Examples: 
      | Schema | UserID    | Password | Identification   |
      | SBSA   | Lufuno    | P@ssw0rd | CIVICH133SBSA1126| 
