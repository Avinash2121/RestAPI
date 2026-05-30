Feature:Validating the AddPlaceAPI is working successfully
  Scenario: Validate the AddPlaceAPI
    Given call AddPlaceAPI with body using POST method
    When Place should be added with statuscode "200"
    Then "status" in response body should have "OK"
    And  "scope" in respomse body should have "APP"