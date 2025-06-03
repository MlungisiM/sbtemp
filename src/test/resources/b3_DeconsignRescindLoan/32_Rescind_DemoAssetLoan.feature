@TS32
Feature: To Rescind the Demo asset Loan 

  Scenario Outline: Rescind the Demo asset Loan
 Given User Launches WFS Application
   When Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW	
   And User captures Login credentials "<UserID>" "<Password>"
   And User logged onto WFS
   And User navigated to LoanManagementMenu
   And User clicks on StockList
   And User searches Identification <Identification>
   And User selects the StockItem
   And User clicks on RescindAgreement
   And User selects alert status
   And User clicks on Rescind
   And User clicks on SubmitReview
   And User Logout from WFS Application 
   And User confirms the Logout
   And User Launches WFS Application
   And Select the DealingCompany <Schema>
    	#List of Schemas are SBSA, SBNA, SBSZ, SBSAIA, SBKE, SBBW		
   And User captures Login credentials "<UserID1>" "<Password1>"
   #And User logged onto WFS
   And User navigates to CoAuthorisation
   And User clicks on BusinessProcessReview
   And User clicks Global Process review "<GlobalSearch>"
   And User selects the StockItem
   And User clicks Reprocess Business Process
   And User selects alert status
   And User selects the RescindTransaction
   #And User Captures Override
   And User clicks on Rescindsubmit
   And User Logout from WFS Application 
   Then User confirms the Logout     

  
    Examples: 
      | Identification   | Schema|UserID|Password|UserID1   | Password1|GlobalSearch     |
      | QACDE2V649LOAN64A| SBSA  |Lufuno|P@ssw0rd|BEManagerT| P@ssw0rd |QACDE2V649LOAN64A|
