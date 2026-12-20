# Run all scenarios
mvn test

# Run smoke tests
mvn test "-Dcucumber.filter.tags=@smoke"

# Run regression tests
mvn test "-Dcucumber.filter.tags=@regression"

# Run negative tests
mvn test "-Dcucumber.filter.tags=@negative"

# Exclude negative tests
mvn test "-Dcucumber.filter.tags=not @negative"