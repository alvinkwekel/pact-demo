https://editor.swagger.io/

```
<plugin>
				<groupId>org.springframework.cloud</groupId>
				<artifactId>spring-cloud-contract-maven-plugin</artifactId>
				<version>4.3.0</version>
				<!-- <extensions>true</extensions> -->
				<configuration>
					<baseClassForTests>
						com.example.BaseTestClass
					</baseClassForTests>
					<!-- <assertJsonSize>true</assertJsonSize> -->
					<contractsMode>REMOTE</contractsMode>

					<contractsRepositoryUrl>pact://${pactflow.url}</contractsRepositoryUrl>
					<contractsProperties>
						<pactBrokerToken>${pactflow.token}</pactBrokerToken>
					</contractsProperties>
					<!-- <publishStubsToScm>true</publishStubsToScm> -->
					<contractDependency>
						<groupId>com.example</groupId>
						<artifactId>consumer-name</artifactId>
						<version>+</version>
					</contractDependency>
				</configuration>
				<!-- <dependencies>
					<dependency>
						<groupId>org.springframework.cloud</groupId>
						<artifactId>spring-cloud-contract-pact</artifactId>
						<version>3.1.10</version>
					</dependency>
				</dependencies> -->
				<executions>
					<execution>
						<goals>
							<goal>convert</goal>
							<goal>generateTests</goal>
						</goals>
					</execution>
				</executions>
			</plugin>
```