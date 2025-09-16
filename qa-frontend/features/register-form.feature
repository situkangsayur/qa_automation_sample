Feature: Register Form CRUD Operations

  Scenario: User can register successfully
    Given I am on the register page
    When I fill in "name" with "John Doe"
    And I fill in "email" with "john.doe@example.com"
    And I fill in "password" with "password123"
    And I click the "Add Register" button
    Then I should see "John Doe" with email "john.doe@example.com" in the list of registered users

  Scenario: User can edit an existing register
    Given I am on the register page
    And I have a registered user with name "Jane Doe", email "jane.doe@example.com", and password "securepassword"
    When I click the "Edit" button for "Jane Doe" with email "jane.doe@example.com"
    And I fill in "name" with "Jane Smith"
    And I fill in "email" with "jane.smith@example.com"
    And I click the "Update Register" button
    Then I should see "Jane Smith" with email "jane.smith@example.com" in the list of registered users
    And I should not see "Jane Doe" with email "jane.doe@example.com" in the list of registered users

  Scenario: User can delete an existing register
    Given I am on the register page
    And I have a registered user with name "Peter Pan", email "peter.pan@example.com", and password "neverland"
    When I click the "Delete" button for "Peter Pan" with email "peter.pan@example.com"
    Then I should not see "Peter Pan" with email "peter.pan@example.com" in the list of registered users

  Scenario: User cannot register with empty fields
    Given I am on the register page
    When I click the "Add Register" button
    Then I should see a validation error for "name"
    And I should see a validation error for "email"
    And I should see a validation error for "password"

  Scenario: User cannot register with invalid email format
    Given I am on the register page
    When I fill in "name" with "Invalid Email"
    And I fill in "email" with "invalid-email"
    And I fill in "password" with "password123"
    And I click the "Add Register" button
    Then I should see a validation error for "email"