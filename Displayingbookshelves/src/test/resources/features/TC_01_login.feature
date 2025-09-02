Feature: Login Functionality Validation
 
  Scenario: Validate login using credentials from external Excel
    Given User loads login data
    When User logs in with the following credentials:
      | email                | password     | scenario |
      |                      | Nagaraju@5200  | missing_email |
      | nagaraju@gmail.com |              | missing_password |
      | nagaraju@gmail.com | WrongPass123 | invalid_login |
      | nagaraju@gmail.com | Nagaraju@5200  | valid_login |
 