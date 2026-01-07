# FlowCloudDSL (Starter Package)

FlowCloudDSL is a small Xtext-based DSL for describing CI/CD pipelines at a high level and generating GitHub Actions YAML.

## Project modules

- `org.flowcloud.dsl`      Runtime language (grammar + MWE2 workflow)
- `org.flowcloud.dsl.ide`  IDE support (content assist, etc.)
- `org.flowcloud.dsl.web`  Web support (starter web server scaffolding)
- `org.flowcloud.dsl.tests` JUnit parsing tests
- `org.flowcloud.dsl.generator` Groovy compiler (CLI) that generates GitHub Actions YAML

## Quick commands

From the parent folder:

```bash
./gradlew clean build

# generate YAML from sample input
./gradlew :org.flowcloud.dsl.generator:run --args="org.flowcloud.dsl.generator/src/main/resources/ci.fcdsl generated/.github/workflows/ci.yml"
```

## File extension

- DSL scripts: `*.fcdsl`
