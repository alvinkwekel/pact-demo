Inventory service running on port 8080
Order service running on poort 8081

The inventory service has an operation to get the details and stock of a product.
The order service has an operation to create a new order.
When creating an order the order service is invoking the inventory service to 
check if there is enough stock and enrich the order lines with product details.

There is a pact broker available to run as docker compose in pact-broker/.
Its web UI is available at http://localhost:9292/

There is a simple Bruno project to validate the APIs.
You can start the apps with `.\mvnw spring-boot:run`

The order service (as consumer) creates a pact contact and publishes it to the broker using `.\mvnw pact:publish`.
The inventory service (as provider) downloads the pact contract from the broker and verifies it.
After verification the results are published to the broker.

You can run the tests with `.\mvnw test`