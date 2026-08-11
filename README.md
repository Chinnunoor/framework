# Company Framework

Small Maven multi-module project that contains reusable libraries shared by the microservices.

## Modules

- `common-models` - shared response/data classes
- `common-utils` - small reusable utility methods

## Build

```bash
mvn clean install
```

`mvn install` places both library JARs in your local Maven repository so the separate microservice repositories can use them.
