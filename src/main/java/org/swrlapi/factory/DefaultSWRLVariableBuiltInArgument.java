package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.dataflow.qual.Deterministic;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLObject;
import org.semanticweb.owlapi.model.OWLObjectVisitor;
import org.semanticweb.owlapi.model.OWLObjectVisitorEx;
import org.semanticweb.owlapi.model.SWRLObjectVisitor;
import org.semanticweb.owlapi.model.SWRLObjectVisitorEx;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentType;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitor;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitorEx;
import org.swrlapi.builtins.arguments.SWRLLiteralBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLMultiValueVariableBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLNamedBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLVariableBuiltInArgument;
import org.swrlapi.exceptions.SWRLAPIException;
import org.swrlapi.exceptions.SWRLBuiltInException;

import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

class DefaultSWRLVariableBuiltInArgument extends DefaultSWRLBuiltInArgument implements SWRLVariableBuiltInArgument
{
  // There is an equals methods defined for this class.
  private static final long serialVersionUID = 1L;

  private final @NonNull IRI variableIRI;
  private final @NonNull String variableName;

  private @Nullable SWRLBuiltInArgument builtInResult; // Used to store result of binding for unbound arguments
  private boolean isBound;

  public DefaultSWRLVariableBuiltInArgument(@NonNull IRI variableIRI)
  {
    this.variableIRI = variableIRI;

    Optional<String> remainder = variableIRI.getRemainder();

    if (remainder.isPresent())
      variableName = remainder.get();
    else
      throw new IllegalArgumentException("SWRL variable with IRI " + variableIRI + " has no remainder");

    this.builtInResult = null;
    this.isBound = true;
  }

  @Override public @NonNull SWRLBuiltInArgumentType<?> getSWRLBuiltInArgumentType()
  {
    return SWRLBuiltInArgumentType.VARIABLE;
  }

  @Override public @NonNull IRI getIRI()
  {
    return this.variableIRI;
  }

  @Override public @NonNull SWRLVariableBuiltInArgument asVariable()
  {
    return this;
  }

  @Override public @NonNull SWRLMultiValueVariableBuiltInArgument asMultiValueVariable()
  {
    throw new SWRLAPIException("not a SWRLMultiVariableBuiltInArgument");
  }

  @Override public @NonNull SWRLLiteralBuiltInArgument asSWRLLiteralBuiltInArgument()
  {
    throw new SWRLAPIException("Not a SWRLLiteralBuiltInArgument");
  }

  @Override public @NonNull SWRLNamedBuiltInArgument asSWRLNamedBuiltInArgument()
  {
    throw new SWRLAPIException("Not a SWRLNamedBuiltInArgument");
  }

  @Override public @NonNull String getVariableName()
  {
    return this.variableName;
  }

  @Override public void setBuiltInResult(@NonNull SWRLBuiltInArgument builtInResult) throws SWRLBuiltInException
  {
    if (!isUnbound())
      throw new SWRLBuiltInException("attempt to bind value to bound argument " + this.toString());

    setBound();

    this.builtInResult = builtInResult;
  }

  @Override public @NonNull Optional<@NonNull SWRLBuiltInArgument> getBuiltInResult()
  {
    if (this.builtInResult != null)
      return Optional.of(this.builtInResult);
    else
      return Optional.<@NonNull SWRLBuiltInArgument>empty();
  }

  @Override public boolean hasBuiltInResult()
  {
    return this.builtInResult != null;
  }

  @Override public boolean isUnbound()
  {
    return !this.isBound;
  }

  @Override public boolean isBound()
  {
    return this.isBound;
  }

  @Override public void setUnbound()
  {
    this.isBound = false;
  }

  @Override public void setBound()
  {
    this.isBound = true;
  }

  @Override public @NonNull <@NonNull T> T accept(@NonNull SWRLBuiltInArgumentVisitorEx<@NonNull T> visitor)
  {
    return visitor.visit(this);
  }

  @Override public void accept(@NonNull SWRLBuiltInArgumentVisitor visitor)
  {
    visitor.visit(this);
  }

  @Override public void accept(@NonNull SWRLObjectVisitor visitor)
  {
    visitor.visit(this);
  }

  @Override public <O> O accept(@NonNull SWRLObjectVisitorEx<O> visitor)
  {
    return visitor.visit(this);
  }

  @Override public void accept(@NonNull OWLObjectVisitor visitor)
  {
    visitor.visit(this);
  }

  @Override public <O> O accept(@NonNull OWLObjectVisitorEx<O> visitor)
  {
    return visitor.visit(this);
  }

  @Override protected int compareValue(DefaultSWRLBuiltInArgument other)
  {
    DefaultSWRLVariableBuiltInArgument variable = (DefaultSWRLVariableBuiltInArgument)other;
    int difference = this.variableIRI.compareTo(variable.variableIRI);
    if (difference != 0)
      return difference;
    difference = Boolean.compare(this.isBound, variable.isBound);
    if (difference != 0)
      return difference;
    if (this.builtInResult == variable.builtInResult)
      return 0;
    if (this.builtInResult == null)
      return -1;
    if (variable.builtInResult == null)
      return 1;
    return this.builtInResult.compareTo(variable.builtInResult);
  }

  @Override public Stream<?> components()
  {
    return Stream.concat(Stream.of(this.variableIRI), getSignatureObjects().stream());
  }

  @Override protected Collection<? extends OWLObject> getSignatureObjects()
  {
    return this.builtInResult == null ? Collections.emptyList()
      : Collections.singleton(this.builtInResult);
  }

  @SideEffectFree @Deterministic @Override public boolean equals(@Nullable Object o)
  {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;

    DefaultSWRLVariableBuiltInArgument that = (DefaultSWRLVariableBuiltInArgument)o;

    if (isBound != that.isBound)
      return false;
    if (!Objects.equals(variableIRI, that.variableIRI))
      return false;
    if (!Objects.equals(variableName, that.variableName))
      return false;
    return Objects.equals(builtInResult, that.builtInResult);

  }

  @SideEffectFree @Deterministic @Override public int hashCode()
  {
    int result = variableIRI != null ? variableIRI.hashCode() : 0;
    result = 31 * result + (variableName != null ? variableName.hashCode() : 0);
    result = 31 * result + (builtInResult != null ? builtInResult.hashCode() : 0);
    result = 31 * result + (isBound ? 1 : 0);
    return result;
  }

}
