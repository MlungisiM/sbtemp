@TS17
Feature: To Reverse the Settled Loan of New asset  

  Scenario Outline: Reverse Settle Loan of the New asset
    Given User Launches WFS Application
    When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
    And User captures Login credentials "<UserID>" "<Password>"
    And User logged onto WFS
    And User navigated to LoanManagementMenu
    And User clicks on StockList
    And User searches Identification <Identification>
    And User selects the StockItem
    And User clicks on ReverseSettle
    And User selects alert status
    Then User clicks on Reverse

  
    Examples: 
      | Schema | UserID    | Password | Identification    |AlertStatus|
      | SBSA   | Lufuno    | P@ssw0rd | CITROENV813SBSA17 | OVERRIDDEN|
