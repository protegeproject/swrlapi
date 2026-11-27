package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.semanticweb.owlapi.model.OWLDataPropertyExpression;
import org.semanticweb.owlapi.model.OWLObject;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentType;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitor;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitorEx;
import org.swrlapi.builtins.arguments.SWRLDataPropertyExpressionBuiltInArgument;
import org.swrlapi.exceptions.SWRLBuiltInException;

import java.util.Collection;
import java.util.Collections;
import java.util.stream.Stream;

class DefaultSWRLDataPropertyExpressionBuiltInArgument extends DefaultSWRLBuiltInArgument
  implements SWRLDataPropertyExpressionBuiltInArgument
{
  private static final long serialVersionUID = 1L;

  private final OWLDataPropertyExpression propertyExpression;

  public DefaultSWRLDataPropertyExpressionBuiltInArgument(@NonNull OWLDataPropertyExpression propertyExpression)
  {
    this.propertyExpression = propertyExpression;
  }

  @Override public @NonNull SWRLBuiltInArgumentType<?> getSWRLBuiltInArgumentType()
  {
    return SWRLBuiltInArgumentType.DATA_PROPERTY_EXPRESSION;
  }

  @Override public @NonNull OWLDataPropertyExpression getOWLDataPropertyExpression()
  {
    return this.propertyExpression;
  }

  @Override public @NonNull <@NonNull T> T accept(@NonNull SWRLBuiltInArgumentVisitorEx<@NonNull T> visitor)
  {
    return visitor.visit(this);
  }

  @Override public @NonNull SWRLDataPropertyExpressionBuiltInArgument asSWRLDataPropertyExpressionBuiltInArgument()
    throws SWRLBuiltInException
  {
    return this;
  }

  @Override public void accept(@NonNull SWRLBuiltInArgumentVisitor visitor)
  {
    visitor.visit(this);
  }

  @Override public int initHashCode()
  {
    return OWLObject.hashIteration(hashIndex(), this.propertyExpression.hashCode());
  }

  @Override public int hashIndex()
  {
    return 709;
  }

  @Override public Stream<?> components()
  {
    return Stream.of(this.propertyExpression);
  }

  @Override protected Collection<? extends OWLObject> getSignatureObjects()
  {
    return Collections.singleton(this.propertyExpression);
  }

  @Override protected int compareValue(DefaultSWRLBuiltInArgument other)
  {
    return this.propertyExpression.compareTo(((DefaultSWRLDataPropertyExpressionBuiltInArgument)other).propertyExpression);
  }

  @Override public boolean equals(@Nullable Object other)
  {
    return this == other || other != null && getClass() == other.getClass()
      && this.propertyExpression.equals(((DefaultSWRLDataPropertyExpressionBuiltInArgument)other).propertyExpression);
  }

  @Override public int hashCode()
  {
    return initHashCode();
  }
}
