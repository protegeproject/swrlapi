package org.swrlapi.factory;

import org.junit.Test;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.*;
import org.semanticweb.owlapi.vocab.OWL2Datatype;
import org.swrlapi.builtins.arguments.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;

import static org.junit.Assert.*;

public class SWRLBuiltInArgumentContractTest
{
  private final OWLDataFactory df = OWLManager.getOWLDataFactory();
  private final SWRLBuiltInArgumentFactory af = SWRLAPIInternalFactory
    .createSWRLBuiltInArgumentFactory(SWRLAPIFactory.createIRIResolver());
  private final IRI iri = IRI.create("urn:test#same");
  private final OWLClass cls = df.getOWLClass(iri);
  private final OWLObjectProperty op = df.getOWLObjectProperty(iri);
  private final OWLDataProperty dp = df.getOWLDataProperty(iri);
  private final OWLAnnotationProperty ap = df.getOWLAnnotationProperty(iri);
  private final OWLNamedIndividual individual = df.getOWLNamedIndividual(iri);
  private final OWLDatatype datatype = df.getOWLDatatype(iri);

  private List<SWRLBuiltInArgument> examples() throws Exception
  {
    List<SWRLBuiltInArgument> values = new ArrayList<>(Arrays.asList(
      af.getVariableBuiltInArgument(iri), af.getUnboundVariableBuiltInArgument(iri),
      af.getMultiValueVariableBuiltInArgument(iri),
      af.getMultiValueVariableBuiltInArgument(iri, Arrays.asList(af.getClassBuiltInArgument(cls))),
      af.getMultiValueVariableBuiltInArgument(iri, Arrays.asList(af.getClassBuiltInArgument(cls), af.getLiteralBuiltInArgument(2))),
      af.getSQWRLCollectionVariableBuiltInArgument(iri, "q", "c", "g1"),
      af.getSQWRLCollectionVariableBuiltInArgument(iri, "q", "c", "g2"),
      af.getSQWRLCollectionVariableBuiltInArgument(iri, "q", "d", "g1"),
      af.getSQWRLCollectionVariableBuiltInArgument(iri, "r", "c", "g1"),
      af.getLiteralBuiltInArgument(2), af.getLiteralBuiltInArgument(10),
      af.getLiteralBuiltInArgument(BigInteger.valueOf(2)), af.getLiteralBuiltInArgument(new BigDecimal("2.0")),
      af.getLiteralBuiltInArgument(df.getOWLLiteral("02", OWL2Datatype.XSD_INTEGER)),
      af.getLiteralBuiltInArgument(df.getOWLLiteral("INF", OWL2Datatype.XSD_DOUBLE)),
      af.getLiteralBuiltInArgument(df.getOWLLiteral("NaN", OWL2Datatype.XSD_DOUBLE)),
      af.getLiteralBuiltInArgument(df.getOWLLiteral("-INF", OWL2Datatype.XSD_FLOAT)),
      af.getLiteralBuiltInArgument(df.getOWLLiteral("invalid", OWL2Datatype.XSD_INTEGER)),
      af.getLiteralBuiltInArgument("2"), af.getLiteralBuiltInArgument("10"),
      af.getLiteralBuiltInArgument(df.getOWLLiteral("chat", "fr")),
      af.getLiteralBuiltInArgument(df.getOWLLiteral("chat", "en")),
      af.getClassBuiltInArgument(cls), af.getClassExpressionBuiltInArgument(cls),
      af.getClassExpressionBuiltInArgument(df.getOWLObjectSomeValuesFrom(op, cls)),
      af.getObjectPropertyBuiltInArgument(op), af.getObjectPropertyExpressionBuiltInArgument(op),
      af.getObjectPropertyExpressionBuiltInArgument(df.getOWLObjectInverseOf(op)),
      af.getDataPropertyBuiltInArgument(dp), af.getDataPropertyExpressionBuiltInArgument(dp),
      af.getNamedIndividualBuiltInArgument(individual), af.getAnnotationPropertyBuiltInArgument(ap),
      af.getDatatypeBuiltInArgument(datatype)));
    SWRLVariableBuiltInArgument bound = af.getUnboundVariableBuiltInArgument(iri);
    bound.setBuiltInResult(af.getClassBuiltInArgument(cls));
    values.add(bound);
    SWRLVariableBuiltInArgument otherBound = af.getUnboundVariableBuiltInArgument(iri);
    otherBound.setBuiltInResult(af.getLiteralBuiltInArgument(2));
    values.add(otherBound);
    return values;
  }

  @Test public void everyArgumentKindHonorsNullableEqualsAndVisitorResults() throws Exception
  {
    List<SWRLBuiltInArgument> values = examples();
    assertFalse(values.isEmpty());
    OWLObjectVisitorEx<Object> owlVisitor = new OWLObjectVisitorEx<Object>() { };
    SWRLObjectVisitorEx<Object> swrlVisitor = new SWRLObjectVisitorEx<Object>() { };
    for (SWRLBuiltInArgument value : values) {
      assertFalse(value.equals(null));
      assertNull(value.accept(owlVisitor));
      assertNull(value.accept(swrlVisitor));
    }
  }

  @Test public void comparisonIsReflexiveAntisymmetricTransitiveAndConsistentWithEquals() throws Exception
  {
    List<SWRLBuiltInArgument> values = examples();
    values.addAll(examples()); // Independently constructed equal values, not just identical references.
    for (SWRLBuiltInArgument a : values) {
      assertEquals(0, a.compareTo(a));
      for (SWRLBuiltInArgument b : values) {
        int ab = Integer.signum(a.compareTo(b));
        assertEquals(-ab, Integer.signum(b.compareTo(a)));
        assertEquals(a.equals(b), ab == 0);
        if (a.equals(b))
          assertEquals(a.hashCode(), b.hashCode());
        for (SWRLBuiltInArgument c : values)
          if (ab <= 0 && b.compareTo(c) <= 0)
            assertTrue(a.compareTo(c) <= 0);
      }
    }
  }

  @Test public void sortedAndHashedCollectionsKeepTheSameDistinctArguments() throws Exception
  {
    List<SWRLBuiltInArgument> values = examples();
    values.addAll(examples());
    Set<SWRLBuiltInArgument> expected = new HashSet<>(values);
    for (int seed = 0; seed < 5; seed++) {
      Collections.shuffle(values, new Random(seed));
      assertEquals(expected, new HashSet<>(new TreeSet<>(values)));
    }
  }

  @Test public void nativeOWLObjectsAndCustomArgumentsSortInBothDirections() throws Exception
  {
    List<OWLObject> values = new ArrayList<>(examples());
    values.addAll(Arrays.asList(cls, op, dp, individual, datatype, iri,
      df.getSWRLVariable(iri), df.getSWRLLiteralArgument(df.getOWLLiteral(2))));
    for (OWLObject a : values)
      for (OWLObject b : values)
        assertEquals(-Integer.signum(a.compareTo(b)), Integer.signum(b.compareTo(a)));
    assertEquals(new HashSet<>(values).size(), new TreeSet<>(values).size());
  }

  @Test public void nullComparisonIsRejectedForEveryArgumentKind() throws Exception
  {
    for (SWRLBuiltInArgument value : examples()) {
      try {
        value.compareTo(null);
        fail("compareTo(null) must throw");
      } catch (NullPointerException expected) { }
    }
  }

  @Test public void literalOrderingRemainsNumericAcrossDatatypes()
  {
    SWRLBuiltInArgument two = af.getLiteralBuiltInArgument(BigInteger.valueOf(2));
    SWRLBuiltInArgument ten = af.getLiteralBuiltInArgument(10);
    assertTrue(two.compareTo(ten) < 0);
    assertTrue(af.getLiteralBuiltInArgument(2).compareTo(af.getLiteralBuiltInArgument(10)) < 0);
    assertNotEquals(0, two.compareTo(af.getLiteralBuiltInArgument(2)));
  }

  @Test public void nonNumericOrderingRetainsValueComparisonAndStructuralTieBreaking()
  {
    SWRLBuiltInArgument earlier = af.getLiteralBuiltInArgument(
      df.getOWLLiteral("2026-01-01T08:00:00Z", OWL2Datatype.XSD_DATE_TIME));
    SWRLBuiltInArgument later = af.getLiteralBuiltInArgument(
      df.getOWLLiteral("2026-01-01T09:00:00Z", OWL2Datatype.XSD_DATE_TIME));
    SWRLBuiltInArgument sameInstant = af.getLiteralBuiltInArgument(
      df.getOWLLiteral("2026-01-01T08:00:00.000Z", OWL2Datatype.XSD_DATE_TIME));
    assertTrue(earlier.compareTo(later) < 0);
    assertTrue(sameInstant.compareTo(later) < 0);
    assertNotEquals(0, earlier.compareTo(sameInstant));
    assertEquals(3, new TreeSet<>(Arrays.asList(earlier, later, sameInstant)).size());
    SWRLBuiltInArgument uriZ = af.getLiteralBuiltInArgument(
      df.getOWLLiteral("HTTP://example.org/z", OWL2Datatype.XSD_ANY_URI));
    SWRLBuiltInArgument uriA = af.getLiteralBuiltInArgument(
      df.getOWLLiteral("http://example.org/a", OWL2Datatype.XSD_ANY_URI));
    assertTrue(uriZ.compareTo(uriA) > 0); // URI schemes are case-insensitive.
  }

  @Test public void namedEntitiesContributeTheirActualEntityType()
  {
    List<SWRLBuiltInArgument> args = Arrays.asList(af.getClassBuiltInArgument(cls),
      af.getObjectPropertyBuiltInArgument(op), af.getDataPropertyBuiltInArgument(dp),
      af.getAnnotationPropertyBuiltInArgument(ap), af.getNamedIndividualBuiltInArgument(individual),
      af.getDatatypeBuiltInArgument(datatype));
    List<OWLEntity> entities = Arrays.asList(cls, op, dp, ap, individual, datatype);
    for (int i = 0; i < args.size(); i++) {
      assertEquals(Collections.singleton(entities.get(i)), args.get(i).getSignature());
      assertTrue(args.get(i).containsEntityInSignature(entities.get(i)));
      assertAccessorsAgree(args.get(i));
    }
    assertEquals(Collections.singleton(cls), args.get(0).getClassesInSignature());
    assertEquals(Collections.singleton(op), args.get(1).getObjectPropertiesInSignature());
    assertEquals(Collections.singleton(dp), args.get(2).getDataPropertiesInSignature());
    assertEquals(Collections.singleton(ap), args.get(3).getAnnotationPropertiesInSignature());
    assertEquals(Collections.singleton(individual), args.get(4).getIndividualsInSignature());
    assertEquals(Collections.singleton(datatype), args.get(5).getDatatypesInSignature());
    assertFalse(args.get(0).containsEntityInSignature(op)); // Same IRI, different entity kind.
  }

  @Test public void expressionSignaturesIncludeNestedClassesDatatypesAndAnonymousIndividuals()
  {
    OWLAnonymousIndividual anonymous = df.getOWLAnonymousIndividual();
    OWLClassExpression restriction = df.getOWLObjectSomeValuesFrom(op, cls);
    OWLClassExpression expression = df.getOWLObjectIntersectionOf(restriction,
      df.getOWLObjectOneOf(anonymous, individual), df.getOWLDataSomeValuesFrom(dp, datatype));
    SWRLBuiltInArgument argument = af.getClassExpressionBuiltInArgument(expression);
    assertEquals(new HashSet<>(Arrays.asList(cls, op, dp, datatype, individual)), argument.getSignature());
    assertEquals(Collections.singleton(anonymous), argument.getAnonymousIndividuals());
    assertEquals(expression.getNestedClassExpressions(), argument.getNestedClassExpressions());
    assertTrue(argument.getNestedClassExpressions().contains(expression));
    assertTrue(argument.getNestedClassExpressions().contains(restriction));
    assertAccessorsAgree(argument);
  }

  @Test public void propertyExpressionAndLiteralSignaturesExposeTheirContents()
  {
    SWRLBuiltInArgument inverse = af.getObjectPropertyExpressionBuiltInArgument(df.getOWLObjectInverseOf(op));
    SWRLBuiltInArgument data = af.getDataPropertyExpressionBuiltInArgument(dp);
    SWRLBuiltInArgument literal = af.getLiteralBuiltInArgument(df.getOWLLiteral("value", datatype));
    assertEquals(Collections.singleton(op), inverse.getObjectPropertiesInSignature());
    assertEquals(Collections.singleton(dp), data.getDataPropertiesInSignature());
    assertEquals(Collections.singleton(datatype), literal.getDatatypesInSignature());
    for (SWRLBuiltInArgument argument : Arrays.asList(inverse, data, literal))
      assertAccessorsAgree(argument);
  }

  @Test public void bareVariableIRIsAndCollectionNamesAreNotEntities()
  {
    for (SWRLBuiltInArgument argument : Arrays.asList(af.getVariableBuiltInArgument(iri),
      af.getUnboundVariableBuiltInArgument(iri), af.getMultiValueVariableBuiltInArgument(iri),
      af.getSQWRLCollectionVariableBuiltInArgument(iri, "q", "c", "g"))) {
      assertTrue(argument.getSignature().isEmpty());
      assertTrue(argument.getNestedClassExpressions().isEmpty());
      assertAccessorsAgree(argument);
    }
  }

  @Test public void bindingSignaturesReflectCurrentContentsAndReturnIndependentSets() throws Exception
  {
    SWRLVariableBuiltInArgument variable = af.getUnboundVariableBuiltInArgument(iri);
    Set<OWLEntity> beforeBinding = variable.getSignature();
    variable.setBuiltInResult(af.getAnnotationPropertyBuiltInArgument(ap));
    assertTrue(beforeBinding.isEmpty());
    assertEquals(Collections.singleton(ap), variable.getAnnotationPropertiesInSignature());
    SWRLMultiValueVariableBuiltInArgument multi = af.getMultiValueVariableBuiltInArgument(iri);
    multi.addArgument(variable);
    multi.addArgument(af.getClassBuiltInArgument(cls));
    assertEquals(new HashSet<>(Arrays.asList(ap, cls)), multi.getSignature());
    multi.getSignature().clear();
    assertEquals(2, multi.getSignature().size());
    multi.setArguments(Collections.singletonList(af.getObjectPropertyBuiltInArgument(op)));
    assertEquals(Collections.singleton(op), multi.getSignature());
    assertAccessorsAgree(multi);
  }

  @Test public void signatureTraversalTerminatesOnCyclicBindings() throws Exception
  {
    SWRLMultiValueVariableBuiltInArgument multi = af.getMultiValueVariableBuiltInArgument(iri);
    SWRLVariableBuiltInArgument variable = af.getUnboundVariableBuiltInArgument(iri);
    variable.setBuiltInResult(multi);
    multi.addArgument(variable);
    multi.addArgument(af.getClassBuiltInArgument(cls));
    assertEquals(Collections.singleton(cls), multi.getSignature());
    assertEquals(Collections.singleton(cls), variable.getSignature());
    assertAccessorsAgree(multi);
  }

  @Test public void enclosingOWLAPIBuiltInAtomSeesWrappedEntityAndExpressionSignatures()
  {
    SWRLBuiltInArgument entity = af.getAnnotationPropertyBuiltInArgument(ap);
    SWRLBuiltInArgument expression = af.getClassExpressionBuiltInArgument(df.getOWLObjectSomeValuesFrom(op, cls));
    SWRLBuiltInAtom atom = df.getSWRLBuiltInAtom(IRI.create("urn:test#builtin"), Arrays.asList(entity, expression));
    assertEquals(new HashSet<>(Arrays.asList(ap, op, cls)), atom.getSignature());
  }

  @Test public void enclosingOWLAPIBuiltInAtomSeesBoundAndMultiValueContents() throws Exception
  {
    SWRLVariableBuiltInArgument variable = af.getUnboundVariableBuiltInArgument(iri);
    variable.setBuiltInResult(af.getClassBuiltInArgument(cls));
    SWRLMultiValueVariableBuiltInArgument multi = af.getMultiValueVariableBuiltInArgument(iri,
      Arrays.asList(variable, af.getAnnotationPropertyBuiltInArgument(ap)));
    SWRLBuiltInAtom atom = df.getSWRLBuiltInAtom(IRI.create("urn:test#builtin"), Collections.singletonList(multi));
    assertEquals(new HashSet<>(Arrays.asList(ap, cls)), atom.getSignature());
  }

  private void assertAccessorsAgree(SWRLBuiltInArgument a)
  {
    assertEquals(a.getSignature(), a.signature().collect(Collectors.toSet()));
    assertEquals(a.getSignature(), a.unsortedSignature().collect(Collectors.toSet()));
    assertEquals(a.getAnonymousIndividuals(), a.anonymousIndividuals().collect(Collectors.toSet()));
    assertEquals(a.getNestedClassExpressions(), a.nestedClassExpressions().collect(Collectors.toSet()));
    assertEquals(a.getClassesInSignature(), a.classesInSignature().collect(Collectors.toSet()));
    assertEquals(a.getObjectPropertiesInSignature(), a.objectPropertiesInSignature().collect(Collectors.toSet()));
    assertEquals(a.getDataPropertiesInSignature(), a.dataPropertiesInSignature().collect(Collectors.toSet()));
    assertEquals(a.getIndividualsInSignature(), a.individualsInSignature().collect(Collectors.toSet()));
    assertEquals(a.getDatatypesInSignature(), a.datatypesInSignature().collect(Collectors.toSet()));
    assertEquals(a.getAnnotationPropertiesInSignature(), a.annotationPropertiesInSignature().collect(Collectors.toSet()));
  }

  @Test public void signatureStreamsCaptureBindingsBeforeTerminalOperations() throws Exception
  {
    SWRLMultiValueVariableBuiltInArgument multi = af.getMultiValueVariableBuiltInArgument(iri,
      Arrays.asList(af.getClassBuiltInArgument(cls), af.getObjectPropertyBuiltInArgument(op),
        af.getClassBuiltInArgument(cls)));
    java.util.stream.Stream<OWLEntity> signature = multi.signature();
    java.util.stream.Stream<OWLClass> classes = multi.classesInSignature();
    multi.setArguments(Collections.singletonList(af.getAnnotationPropertyBuiltInArgument(ap)));

    assertEquals(Arrays.asList(cls, op), signature.collect(Collectors.toList()));
    assertEquals(Collections.singletonList(cls), classes.collect(Collectors.toList()));
    assertEquals(Collections.singletonList(ap), multi.signature().collect(Collectors.toList()));
  }

  @Test public void wrappedSignatureRetainsTheCollectionAccessorsEncounterOrder()
  {
    OWLClassExpression expression = new uk.ac.manchester.cs.owl.owlapi.OWLObjectSomeValuesFromImpl(op, cls) {
      @Override public java.util.stream.Stream<OWLEntity> signature()
      {
        return java.util.stream.Stream.of(cls, op);
      }

      @Override public java.util.stream.Stream<OWLEntity> unsortedSignature()
      {
        return java.util.stream.Stream.of(op, cls);
      }
    };
    SWRLBuiltInArgument argument = af.getClassExpressionBuiltInArgument(expression);
    assertEquals(Arrays.asList(op, cls), new ArrayList<>(expression.getSignature()));
    assertEquals(Arrays.asList(op, cls), new ArrayList<>(argument.getSignature()));
    assertEquals(Arrays.asList(op, cls), argument.signature().collect(Collectors.toList()));
  }

  @Test public void cyclicBindingStreamsAreFiniteIndependentSnapshots() throws Exception
  {
    SWRLMultiValueVariableBuiltInArgument multi = af.getMultiValueVariableBuiltInArgument(iri);
    SWRLVariableBuiltInArgument variable = af.getUnboundVariableBuiltInArgument(iri);
    variable.setBuiltInResult(multi);
    multi.addArgument(variable);
    multi.addArgument(af.getClassBuiltInArgument(cls));
    java.util.stream.Stream<OWLEntity> snapshot = variable.signature();
    multi.addArgument(af.getObjectPropertyBuiltInArgument(op));

    assertEquals(Collections.singletonList(cls), snapshot.collect(Collectors.toList()));
    assertEquals(Arrays.asList(cls, op), variable.signature().collect(Collectors.toList()));
  }

  @Test public void signatureStreamCreationRetainsEagerFailures()
  {
    SWRLBuiltInArgument broken = new DefaultSWRLClassExpressionBuiltInArgument(cls) {
      @Override protected Collection<? extends OWLObject> getSignatureObjects()
      {
        throw new IllegalStateException("invalid binding");
      }
    };
    assertThrows(IllegalStateException.class, broken::signature);
    assertThrows(IllegalStateException.class, broken::classesInSignature);
    assertThrows(IllegalStateException.class, () -> broken.containsEntityInSignature(null));
    assertThrows(NullPointerException.class, () -> af.getClassBuiltInArgument(cls).containsEntityInSignature(null));
  }
  @Test public void durationArgumentsKeepAConsistentTotalOrder() {
    List<SWRLBuiltInArgument> values = new ArrayList<>();
    OWLDatatype duration = df.getOWLDatatype(IRI.create("http://www.w3.org/2001/XMLSchema#duration"));
    for (String value : Arrays.asList("P1M", "P30D", "P1Y", "P12M", "PT0.125S", "PT0.126S", "-P1M"))
      values.add(af.getLiteralBuiltInArgument(df.getOWLLiteral(value, duration)));
    assertEquals(new HashSet<>(values), new HashSet<>(new TreeSet<>(values)));
    for (SWRLBuiltInArgument a : values)
      for (SWRLBuiltInArgument b : values) {
        assertEquals(a.equals(b), a.compareTo(b) == 0);
        for (SWRLBuiltInArgument c : values)
          if (a.compareTo(b) <= 0 && b.compareTo(c) <= 0) assertTrue(a.compareTo(c) <= 0);
      }
  }

}
