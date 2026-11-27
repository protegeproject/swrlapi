# SWRLAPI

SWRLAPI is a Java library for OWL-based SWRL rules and SQWRL queries, with Swing
components for editing and running them. The `protege-6` development branch targets
**OWLAPI 5.5.1 / SWRLAPI 2.1.5-SNAPSHOT**. It uses Java 11 bytecode and is validated
with JDK 17. The internal OWLAPI streams migration preserves the public SWRLAPI API;
applications moving from OWLAPI 4 must recompile against OWLAPI 5.

## Run a query

Include both `edu.stanford.swrl:swrlapi:2.1.5-SNAPSHOT` and
`edu.stanford.swrl:swrlapi-drools-engine:2.1.5-SNAPSHOT` in your application.
Build/install the sibling snapshot sources first using the build guide below;
these coordinates do not imply that this branch has been published to Maven Central.

```java
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLOntology;
import org.swrlapi.factory.SWRLAPIFactory;
import org.swrlapi.sqwrl.SQWRLQueryEngine;
import org.swrlapi.sqwrl.SQWRLResult;

public class QueryExample {
  public static void main(String[] args) throws Exception {
    OWLOntology ontology = OWLManager.createOWLOntologyManager().createOntology();
    SQWRLQueryEngine engine = SWRLAPIFactory.createSQWRLQueryEngine(ontology);
    SQWRLResult result = engine.runSQWRLQuery("sum", "swrlb:add(?sum, 2, 2) -> sqwrl:select(?sum)");
    while (result.next()) {
      System.out.println(result.getLiteral("sum").getInteger()); // 4
    }
  }
}
```

For an ontology containing rules, create a rule engine with
`SWRLAPIFactory.createSWRLRuleEngine(ontology)` and call `infer()` to export inferred
axioms. Its `getOWLReasoner()` accessor instead queries an isolated materialization
without adding inferred axioms to the source ontology; dispose that reasoner when finished.

## Build and test

Use sibling checkouts of the parent, library, engine, example, integration tests
and build project on `protege-6`. From their workspace root:

```sh
mvn -B -f swrlapi-project/pom.xml -Pcore,nullness,static-analysis clean verify
```

The core gate includes public rule/query/reasoner integration tests and needs no
Protégé installation. The parent owns dependency versions. See the
[migration guide](https://github.com/protegeproject/swrlapi-project/blob/protege-6/docs/owlapi5-migration.md)
for OWLAPI compatibility and the exact datatype/reasoner support boundary.

## UI and extensions

The [standalone SWRLTab](https://github.com/protegeproject/swrltab/tree/protege-6)
and [Protégé 6 plugin](https://github.com/protegeproject/swrltab-plugin/tree/protege-6)
provide rule and query editors. For third-party built-ins, follow the
[registration guide](https://github.com/protegeproject/swrltab-plugin/blob/protege-6/docs/built-in-registration.md),
including library-declared prefixes, lifecycle and shared OSGi API identity.
The [wiki](https://github.com/protegeproject/swrlapi/wiki) contains the SWRL/SQWRL language reference.

[Build guide](https://github.com/protegeproject/swrlapi-project/blob/protege-6/README.md) · [Runbook](https://github.com/protegeproject/swrlapi-project/blob/protege-6/ops/runbook.md) · [Roadmap](https://github.com/protegeproject/swrlapi-project/blob/protege-6/ops/roadmap.md)

## License

[BSD 2-Clause](license.txt), copyright Stanford University.
