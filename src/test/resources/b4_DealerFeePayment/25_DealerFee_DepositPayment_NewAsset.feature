@TS25
Feature: To request Dealer to Pay the fees by Deposit payment to Bank for NEW Loan

  Scenario Outline: Dealer pay fees by Deposit Payment to Bank for New Car  	
    Given User navigates to SystemAdmin
    When User clicks on DayEndRunner
    And User clicks on CloseSystem
    And User captures IncrementDate <IncrementDate>
    And User waits for EODProgress <IncrementDate>
    And User clicks on OpenSystem  
    #And User navigates to Payment Processing
    #And User clicks on Quick Receive Payment	
	#And User selects PaymentOrgType <PaymentOrgType>
		# Customer, Dealer, Supplier & Third Party
	#And User captures Organisation <Organisation>
		# HavalSA, 
    #And User selects DebitCredit <DebitCredit>
		# Debit, Credit
    #And User captures CashPosting <CashPosting>
    #And User searches the GlobalTransaction <GlobalTransaction>
    #Then User posts the Transaction
  
    Examples: 
      | DebitCredit | CashPosting | IncrementDate |
      | Debit       | 15000       | 2             |
