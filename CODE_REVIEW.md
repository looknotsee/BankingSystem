# BankingSystem.java Code Review

## Finding 1
The parameter a in deposit() and withdraw() is not descriptive.

## Finding 2
The display() method has a vague name, it does not say anything about what it is displaying.

## Finding 3
The variable sc used for the scanner is not descriptive.

## Finding 4
No validation for negative deposit amounts, negative deposits decrease account balance.

## Finding 5
No validation for negative withdraw amounts, negative withdrawals increase account balance.

## Finding 6
No validation for zero values, zero values are accepted in deposits and withdraws and are considered successful transactions.

## Finding 7
No exception handling for non-numeric values for the initial menu choices as well as any of the banking operation choices themselves.

## Finding 8
The variables accountName and balance are not private, allowing other classes in the same package to modify them directly.

## Finding 9
The account variables are static, making them have a shared mutable state across all instances of the class.

## Finding 10
Account name and initial balance are hardcoded.

## Finding 11
The deposit() method handles both operation logic and display output.

## Finding 12
The withdraw() method handles both operation logic and display output.

## Finding 13
Scanner is never closed, risks leaking resources.