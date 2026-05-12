Feature: OrangeHRM Login

  Scenario: Admin User Login
    Given I am on the OrangeHRM login page
    When I login with username "Admin" and password "admin123"
    Then I should be on the dashboard page

  Scenario Outline: Unsuccessful Login Attempts
    Given I am on the OrangeHRM login page
    When I login with username "<username>" and password "<password>"
    Then I should see an error message "<message>"

    Examples:
      | username | password   | message             |
      | invalid  | admin123   | Invalid credentials |
      | Admin    | invalid123 | Invalid credentials |
      |          | admin123   | Required            |
      | Admin    |            | Required            |
