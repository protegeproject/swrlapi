package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLAnnotationProperty;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLDataProperty;
import org.semanticweb.owlapi.model.OWLDataPropertyExpression;
import org.semanticweb.owlapi.model.OWLDatatype;
import org.semanticweb.owlapi.model.OWLLiteral;
import org.semanticweb.owlapi.model.OWLNamedIndividual;
import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLObjectPropertyExpression;
import org.swrlapi.builtins.arguments.SQWRLCollectionVariableBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLAnnotationPropertyBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLClassBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLClassExpressionBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLDataPropertyBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLDataPropertyExpressionBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLDatatypeBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLLiteralBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLMultiValueVariableBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLNamedIndividualBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLObjectPropertyBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLObjectPropertyExpressionBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLVariableBuiltInArgument;
import org.swrlapi.core.IRIResolver;
import org.swrlapi.literal.XSDDate;
import org.swrlapi.literal.XSDDateTime;
import org.swrlapi.literal.XSDDuration;
import org.swrlapi.literal.XSDTime;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.util.List;
import java.util.Optional;

class DefaultSWRLBuiltInArgumentFactory implements SWRLBuiltInArgumentFactory
{
  private final @NonNull IRIResolver iriResolver;
  private final @NonNull OWLLiteralFactory owlLiteralFactory;

  public DefaultSWRLBuiltInArgumentFactory(@NonNull IRIResolver iriResolver)
  {
    this.iriResolver = iriResolver;
    this.owlLiteralFactory = SWRLAPIInternalFactory.createOWLLiteralFactory();
  }

  @Override public @NonNull SWRLVariableBuiltInArgument getUnboundVariableBuiltInArgument(@NonNull IRI variableIRI)
  {
    SWRLVariableBuiltInArgument argument = new DefaultSWRLVariableBuiltInArgument(variableIRI);
    argument.setUnbound();
    return argument;
  }

  @Override public @NonNull SWRLVariableBuiltInArgument getVariableBuiltInArgument(@NonNull IRI variableIRI)
  {
    return new DefaultSWRLVariableBuiltInArgument(variableIRI);
  }

  @Override public @NonNull SWRLClassBuiltInArgument getClassBuiltInArgument(OWLClass cls)
  {
    return new DefaultSWRLClassBuiltInArgument(cls);
  }

  @Override public @NonNull SWRLClassExpressionBuiltInArgument getClassExpressionBuiltInArgument(OWLClassExpression ce)
  {
    if (ce.isAnonymous())
      return new DefaultSWRLClassExpressionBuiltInArgument(ce);
    else
      return new DefaultSWRLClassBuiltInArgument(ce.asOWLClass());
  }

  @Override public @NonNull SWRLObjectPropertyBuiltInArgument getObjectPropertyBuiltInArgument(
    @NonNull OWLObjectProperty property)
  {
    return new DefaultSWRLObjectPropertyBuiltInArgument(property);
  }

  @Override public @NonNull SWRLObjectPropertyExpressionBuiltInArgument getObjectPropertyExpressionBuiltInArgument(
    @NonNull OWLObjectPropertyExpression propertyExpression)
  {
    if (propertyExpression.isAnonymous())
      return new DefaultSWRLObjectPropertyExpressionBuiltInArgument(propertyExpression);
    else
      return new DefaultSWRLObjectPropertyBuiltInArgument(propertyExpression.asOWLObjectProperty());
  }

  @Override public @NonNull SWRLDataPropertyBuiltInArgument getDataPropertyBuiltInArgument(
    @NonNull OWLDataProperty property)
  {
    return new DefaultSWRLDataPropertyBuiltInArgument(property);
  }

  @Override public @NonNull SWRLDataPropertyExpressionBuiltInArgument getDataPropertyExpressionBuiltInArgument(
    @NonNull OWLDataPropertyExpression propertyExpression)
  {
    if (propertyExpression.isAnonymous())
      return new DefaultSWRLDataPropertyExpressionBuiltInArgument(propertyExpression);
    else
      return new DefaultSWRLDataPropertyBuiltInArgument(propertyExpression.asOWLDataProperty());
  }

  @Override public @NonNull SWRLAnnotationPropertyBuiltInArgument getAnnotationPropertyBuiltInArgument(
    @NonNull OWLAnnotationProperty property)
  {
    return new DefaultSWRLAnnotationPropertyBuiltInArgument(property);
  }

  @Override public @NonNull SWRLDatatypeBuiltInArgument getDatatypeBuiltInArgument(@NonNull OWLDatatype datatype)
  {
    return new DefaultSWRLDatatypeBuiltInArgument(datatype);
  }

  @Override public @NonNull SWRLNamedIndividualBuiltInArgument getNamedIndividualBuiltInArgument(
    @NonNull OWLNamedIndividual individual)
  {
    return new DefaultSWRLNamedIndividualBuiltInArgument(individual);
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(@NonNull OWLLiteral literal)
  {
    return new DefaultSWRLLiteralBuiltInArgument(literal);
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(@NonNull String s)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(s));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(boolean b)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(b));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(short s)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(s));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(byte b)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(b));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(int i)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(i));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(long l)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(l));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(float f)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(f));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(double d)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(d));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(@NonNull BigDecimal d)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(d));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(@NonNull BigInteger i)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(i));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(@NonNull URI uri)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(uri));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(@NonNull XSDDate date)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(date));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(@NonNull XSDTime time)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(time));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(@NonNull XSDDateTime datetime)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(datetime));
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument getLiteralBuiltInArgument(@NonNull XSDDuration duration)
  {
    return new DefaultSWRLLiteralBuiltInArgument(getOWLLiteralFactory().getOWLLiteral(duration));
  }

  @Override public @NonNull SWRLMultiValueVariableBuiltInArgument getMultiValueVariableBuiltInArgument(
    @NonNull IRI variableIRI)
  {
    return new DefaultSWRLMultiValueVariableBuiltInArgument(variableIRI);
  }

  @Override public @NonNull SWRLMultiValueVariableBuiltInArgument getMultiValueVariableBuiltInArgument(
    @NonNull IRI variableIRI, List<@NonNull SWRLBuiltInArgument> arguments)
  {
    return new DefaultSWRLMultiValueVariableBuiltInArgument(variableIRI, arguments);
  }

  @Override public @NonNull SQWRLCollectionVariableBuiltInArgument getSQWRLCollectionVariableBuiltInArgument(
    @NonNull IRI variableIRI, @NonNull String queryName, @NonNull String collectionName,
    @NonNull String collectionGroupID)
  {
    return new DefaultSQWRLCollectionVariableBuiltInArgument(variableIRI, queryName, collectionName, collectionGroupID);
  }

  private @NonNull OWLLiteralFactory getOWLLiteralFactory()
  {
    return this.owlLiteralFactory;
  }

  private @NonNull String iri2PrefixedName(IRI iri)
  {
    Optional<@NonNull String> prefixedName = this.iriResolver.iri2PrefixedName(iri);

    if (prefixedName.isPresent())
      return prefixedName.get();
    else
      throw new IllegalArgumentException("could not get prefixed name for IRI " + iri);
  }
}
