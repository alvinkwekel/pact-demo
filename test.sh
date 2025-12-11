mvn clean test
cd ../spacecraft-parts-products
mkdir -p target/pacts/
cp ../spacecraft-parts-orders/target/pacts/ConsumerTeam-ProviderTeam.json target/pacts/
mvn test