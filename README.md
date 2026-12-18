# QBit Template: Extension

Template repository for creating QQQ Extension QBits - infrastructure extensions, customizers, and action handlers.

## What is an Extension QBit?

Extension QBits extend or enhance how QQQ operates at the infrastructure/framework level. They provide:
- New backend implementations
- Authentication mechanisms
- Audit capabilities
- Table customizers
- Action handlers

## Quick Start

This local candidate uses **Java 21**, Maven 3.9.11 and **QQQ 4.3.0-RC.1**. Install `qbit-build-parent` and its guardrails at `3.0.0-RC.1` and the matching QQQ artifacts locally first. Keep the example unpublished. Create your repository, customize its Maven coordinates and Java package/classes, implement the table customizer, then run `mvn clean verify`. See [Getting Started](docs/00-getting-started.md).

## Structure

```
src/main/java/com/kingsrook/qbits/example/
├── ExampleExtensionQBitConfig.java    # Configuration
├── ExampleExtensionQBitProducer.java  # Entry point
└── customizers/
    └── ExampleTableCustomizer.java    # Table customization
```

## Key Characteristics

- **No QAppSection** - Pure infrastructure
- **No user-facing tables** (or minimal operational)
- **Wraps existing tables/processes** with new behavior
- **Validates dependencies** on other QQQ components

## Documentation

- [Getting Started](docs/00-getting-started.md)
- [Extension Patterns](docs/01-extension-patterns.md)

## License

See [LICENSE](LICENSE) and [NOTICE](NOTICE).

## Build, install and use the QQQ 4.3 candidate

Use Java 21. Make sure Maven can resolve QQQ 4.3.0-RC.1 and qbit-build-parent 3.0.0-RC.1.
Run `mvn -B install` from the repository root to test and install the candidate locally.
Copy the example into a new project and give it a distinct Maven artifact ID, Java package and QBit identifier before combining it with other starters.

The release target is the Product tier of KofTwentyTwo standards 1.2.1. Certification is pending.
See [contribution guidelines](CONTRIBUTING.md) and [security reporting and support](SECURITY.md).
