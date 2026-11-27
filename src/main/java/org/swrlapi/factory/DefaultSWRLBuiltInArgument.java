package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.semanticweb.owlapi.model.OWLAnnotationProperty;
import org.semanticweb.owlapi.model.OWLAnonymousIndividual;
import org.semanticweb.owlapi.model.OWLClass;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLDataProperty;
import org.semanticweb.owlapi.model.OWLDatatype;
import org.semanticweb.owlapi.model.OWLEntity;
import org.semanticweb.owlapi.model.OWLNamedIndividual;
import org.semanticweb.owlapi.model.OWLObject;
import org.semanticweb.owlapi.model.OWLObjectProperty;
import org.semanticweb.owlapi.model.OWLObjectVisitor;
import org.semanticweb.owlapi.model.OWLObjectVisitorEx;
import org.semanticweb.owlapi.model.SWRLObjectVisitor;
import org.semanticweb.owlapi.model.SWRLObjectVisitorEx;
import org.swrlapi.builtins.arguments.SQWRLCollectionVariableBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLAnnotationPropertyBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentType;
import org.swrlapi.builtins.arguments.SWRLClassBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLClassExpressionBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLDataPropertyBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLDataPropertyExpressionBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLDatatypeBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLLiteralBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLMultiValueVariableBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLNamedBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLNamedIndividualBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLObjectPropertyBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLObjectPropertyExpressionBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLVariableBuiltInArgument;
import org.swrlapi.exceptions.SWRLAPIException;
import org.swrlapi.exceptions.SWRLBuiltInException;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;
import javax.annotation.Nonnull;

import static org.semanticweb.owlapi.util.OWLAPIStreamUtils.asSet;

abstract class DefaultSWRLBuiltInArgument implements SWRLBuiltInArgument
{
  private static final long serialVersionUID = 1L;

  private @Nullable String boundVariableName = null;

  @Override public boolean isVariable()
  {
    return getSWRLBuiltInArgumentType() == SWRLBuiltInArgumentType.VARIABLE ||
      getSWRLBuiltInArgumentType() == SWRLBuiltInArgumentType.MULTI_VALUE_VARIABLE ||
      getSWRLBuiltInArgumentType() == SWRLBuiltInArgumentType.COLLECTION_VARIABLE;
  }

  @Override public @NonNull SWRLVariableBuiltInArgument asVariable()
  {
    throw new SWRLAPIException("Not a SWRLVariableBuiltInArgument");
  }

  @Override public @NonNull SWRLMultiValueVariableBuiltInArgument asMultiValueVariable()
  {
    throw new SWRLAPIException("Not a SWRLMultiVariableBuiltInArgument");
  }

  @Override public boolean wasBoundVariable()
  {
    return this.boundVariableName != null;
  }

  @Override public @NonNull Optional<@NonNull String> getBoundVariableName()
  {
    if (this.boundVariableName != null)
      return Optional.of(this.boundVariableName);
    else
      return Optional.<@NonNull String>empty();
  }

  @Override public void setBoundVariableName(@NonNull String boundVariableName)
  {
    this.boundVariableName = boundVariableName;
  }

  @Override public @NonNull SQWRLCollectionVariableBuiltInArgument asCollectionVariable() throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(
      getClass().getName() + " is not an " + SQWRLCollectionVariableBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument asSWRLLiteralBuiltInArgument() throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(getClass().getName() + " is not an " + SWRLLiteralBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLNamedBuiltInArgument asSWRLNamedBuiltInArgument() throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(getClass().getName() + " is not an " + SWRLNamedBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLNamedIndividualBuiltInArgument asSWRLNamedIndividualBuiltInArgument()
    throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(
      getClass().getName() + " is not an " + SWRLNamedIndividualBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLClassBuiltInArgument asSWRLClassBuiltInArgument() throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(getClass().getName() + " is not an " + SWRLClassBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLClassExpressionBuiltInArgument asSWRLClassExpressionBuiltInArgument()
    throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(
      getClass().getName() + " is not an " + SWRLClassExpressionBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLObjectPropertyBuiltInArgument asSWRLObjectPropertyBuiltInArgument()
    throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(
      getClass().getName() + " is not an " + SWRLObjectPropertyBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLObjectPropertyExpressionBuiltInArgument asSWRLObjectPropertyExpressionBuiltInArgument()
    throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(
      getClass().getName() + " is not an " + SWRLObjectPropertyExpressionBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLDataPropertyBuiltInArgument asSWRLDataPropertyBuiltInArgument()
    throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(
      getClass().getName() + " is not an " + SWRLDataPropertyBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLDataPropertyExpressionBuiltInArgument asSWRLDataPropertyExpressionBuiltInArgument()
    throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(
      getClass().getName() + " is not an " + SWRLDataPropertyExpressionBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLDatatypeBuiltInArgument asSWRLDatatypeBuiltInArgument() throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(getClass().getName() + " is not an " + SWRLDatatypeBuiltInArgument.class.getName());
  }

  @Override public @NonNull SWRLAnnotationPropertyBuiltInArgument asSWRLAnnotationPropertyBuiltInArgument()
    throws SWRLBuiltInException
  {
    throw new SWRLBuiltInException(
      getClass().getName() + " is not an " + SWRLAnnotationPropertyBuiltInArgument.class.getName());
  }

  /** OWL objects represented by this argument, including current binding values. */
  protected abstract Collection<? extends OWLObject> getSignatureObjects();

  // Bindings are mutable and may refer back to a variable. Do not cache results or
  // use value-based equality to detect cycles in the binding graph.
  private <T> Set<T> collectSignatureObjects(Function<OWLObject, Stream<T>> extractor)
  {
    Set<T> result = new LinkedHashSet<>();
    Set<OWLObject> visited = Collections.newSetFromMap(new IdentityHashMap<>());
    Deque<OWLObject> pending = new ArrayDeque<>();
    pending.add(this);
    while (!pending.isEmpty()) {
      OWLObject object = pending.removeFirst();
      if (!visited.add(object))
        continue;
      if (object instanceof DefaultSWRLBuiltInArgument)
        pending.addAll(((DefaultSWRLBuiltInArgument)object).getSignatureObjects());
      else
        extractor.apply(object).forEachOrdered(result::add);
    }
    return result;
  }

  private <T extends OWLEntity> Set<T> signatureOfType(Class<T> type)
  {
    return signature().filter(type::isInstance).map(value -> Objects.requireNonNull(type.cast(value)))
      .collect(java.util.stream.Collectors.toCollection(LinkedHashSet::new));
  }

  @Override public boolean containsEntityInSignature(@NonNull OWLEntity owlEntity)
  {
    return asSet(signature()).contains(Objects.requireNonNull(owlEntity));
  }

  @Override public @NonNull Set<OWLEntity> getSignature()
  {
    return collectSignatureObjects(OWLObject::unsortedSignature);
  }

  @Override public @NonNull Set<OWLAnonymousIndividual> getAnonymousIndividuals()
  {
    return collectSignatureObjects(OWLObject::anonymousIndividuals);
  }

  @Override public @NonNull Set<OWLClassExpression> getNestedClassExpressions()
  {
    return collectSignatureObjects(OWLObject::nestedClassExpressions);
  }

  @Override public @NonNull Set<OWLClass> getClassesInSignature()
  {
    return signatureOfType(OWLClass.class);
  }

  @Override public @NonNull Set<OWLDataProperty> getDataPropertiesInSignature()
  {
    return signatureOfType(OWLDataProperty.class);
  }

  @Override public @NonNull Set<OWLObjectProperty> getObjectPropertiesInSignature()
  {
    return signatureOfType(OWLObjectProperty.class);
  }

  @Override public @NonNull Set<OWLNamedIndividual> getIndividualsInSignature()
  {
    return signatureOfType(OWLNamedIndividual.class);
  }

  @Override public @NonNull Set<OWLDatatype> getDatatypesInSignature()
  {
    return signatureOfType(OWLDatatype.class);
  }

  @Override public @NonNull Set<OWLAnnotationProperty> getAnnotationPropertiesInSignature()
  {
    return signatureOfType(OWLAnnotationProperty.class);
  }

  // Capture mutable bindings eagerly, including traversal failures, before returning a stream.
  // Keep the collection methods as dispatch points for overrides and detached mutable results.
  @Override public Stream<OWLEntity> signature()
  {
    return getSignature().stream();
  }

  @Override public Stream<OWLAnonymousIndividual> anonymousIndividuals()
  {
    return getAnonymousIndividuals().stream();
  }

  @Override public Stream<OWLClassExpression> nestedClassExpressions()
  {
    return getNestedClassExpressions().stream();
  }

  @Override public Stream<OWLClass> classesInSignature()
  {
    return getClassesInSignature().stream();
  }

  @Override public Stream<OWLDataProperty> dataPropertiesInSignature()
  {
    return getDataPropertiesInSignature().stream();
  }

  @Override public Stream<OWLObjectProperty> objectPropertiesInSignature()
  {
    return getObjectPropertiesInSignature().stream();
  }

  @Override public Stream<OWLNamedIndividual> individualsInSignature()
  {
    return getIndividualsInSignature().stream();
  }

  @Override public Stream<OWLDatatype> datatypesInSignature()
  {
    return getDatatypesInSignature().stream();
  }

  @Override public Stream<OWLAnnotationProperty> annotationPropertiesInSignature()
  {
    return getAnnotationPropertiesInSignature().stream();
  }

  @Override public void accept(@NonNull SWRLObjectVisitor swrlObjectVisitor)
  {
    swrlObjectVisitor.doDefault(this);
  }

  @Override public <O> O accept(@NonNull SWRLObjectVisitorEx<O> swrlObjectVisitorEx)
  {
    return swrlObjectVisitorEx.doDefault(this);
  }

  @Override public void accept(@NonNull OWLObjectVisitor owlObjectVisitor)
  {
    owlObjectVisitor.doDefault(this);
  }

  @Override public <O> O accept(@NonNull OWLObjectVisitorEx<O> owlObjectVisitorEx)
  {
    return owlObjectVisitorEx.doDefault(this);
  }

  /** Compare instances of the same concrete argument class. */
  protected abstract int compareValue(DefaultSWRLBuiltInArgument other);

  @Override public final int typeIndex()
  {
    // Distinct from native OWLAPI objects, including SWRLVariable/SWRLLiteralArgument.
    return 7000 + SWRLBuiltInArgumentType.VALUES.indexOf(getSWRLBuiltInArgumentType());
  }

  @Override public final int compareTo(OWLObject other)
  {
    Objects.requireNonNull(other, "other");
    if (this == other)
      return 0;
    int difference = Integer.compare(typeIndex(), other.typeIndex());
    if (difference != 0)
      return difference;
    difference = getClass().getName().compareTo(other.getClass().getName());
    if (difference != 0)
      return difference;
    return compareValue((DefaultSWRLBuiltInArgument)other);
  }

  @Override public boolean isTopEntity()
  {
    return false;
  }

  @Override public boolean isBottomEntity()
  {
    return false;
  }
}
