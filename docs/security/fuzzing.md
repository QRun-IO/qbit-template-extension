# Extension starter input review

Reviewed on 2026-12-17 for the QQQ 4.3 candidate. Review again by 2027-03-17 or before the next minor or major release, whichever comes first.

## Scope of K22-TEST-25

The extension customizes metadata on a table named by the host. It accepts a Java configuration object and reads fixed packaged properties. No file or protocol input comes from a user.

ExampleExtensionQBitProducer loads /example-extension.properties from the classpath. ExampleTableCustomizer receives table metadata. The target name and feature switch come from the host application.

No complex parser of untrusted input was identified in this starter. No fuzz campaign is claimed.
The [integration tests](../../src/test/java/com/kingsrook/qbits/example/ExampleExtensionQBitTest.java) exercise the example behavior. They do not establish parser coverage for applications built from this starter.

## When to review again

Reassess if a new customizer accepts user-supplied configuration, expressions, uploads or serialized data.
Ask the [code owner](../../.github/CODEOWNERS) to review the boundary when it changes. If a complex parser accepts untrusted input, add bounded pull request and main-branch tests, weekly and pre-release runs, and replay instructions before shipping it.
