Feature: Recruitment

  Background:
    Given I am logged in as an admin

  Scenario: Add a new candidate
    When I navigate to the recruitment page
    And I click on the add button
    And I fill the candidate details
    And I save the candidate
    Then I should see the candidate in the list
