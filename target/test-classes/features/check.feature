Feature: Scam Detection   # ✅ THIS LINE IS MISSING

Scenario Outline: Scan URLs

Given user is on login page
When user logs in
And user enters url from excel row <row>
And clicks scan
Then result should match expected

Examples:
| row |
| 1   |
| 2   |
| 3   |