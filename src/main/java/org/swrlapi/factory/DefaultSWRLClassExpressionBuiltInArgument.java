package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.semanticweb.owlapi.model.OWLClassExpression;
import org.semanticweb.owlapi.model.OWLObject;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentType;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitor;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitorEx;
import org.swrlapi.builtins.arguments.SWRLClassExpressionBuiltInArgument;
import org.swrlapi.exceptions.SWRLBuiltInException;

import java.util.Collection;
import java.util.Collections;
import java.util.stream.Stream;

class DefaultSWRLClassExpressionBuiltInArgument extends DefaultSWRLBuiltInArgument
  implements SWRLClassExpressionBuiltInArgument
{
  private static final long serialVersionUID = 1L;

  private final @NonNull OWLClassExpression classExpression;

  public DefaultSWRLClassExpressionBuiltInArgument(@NonNull OWLClassExpression classExpression)
  {
    this.classExpression = classExpression;
  }

  @Override public @NonNull SWRLBuiltInArgumentType<?> getSWRLBuiltInArgumentType()
  {
    return SWRLBuiltInArgumentType.CLASS_EXPRESSION;
  }

  @Override public @NonNull OWLClassExpression getOWLClassExpression()
  {
    return this.classExpression;
  }

  @Override public @NonNull <@NonNull T> T accept(@NonNull SWRLBuiltInArgumentVisitorEx<@NonNull T> visitor)
  {
    return visitor.visit(this);
  }

  @Override public @NonNull SWRLClassExpressionBuiltInArgument asSWRLClassExpressionBuiltInArgument()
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
    return OWLObject.hashIteration(hashIndex(), this.classExpression.hashCode());
  }

  @Override public int hashIndex()
  {
    return 691;
  }

  @Override public Stream<?> components()
  {
    return Stream.of(this.classExpression);
  }

  @Override protected Collection<? extends OWLObject> getSignatureObjects()
  {
    return Collections.singleton(this.classExpression);
  }

  @Override protected int compareValue(DefaultSWRLBuiltInArgument other)
  {
    return this.classExpression.compareTo(((DefaultSWRLClassExpressionBuiltInArgument)other).classExpression);
  }

  @Override public boolean equals(@Nullable Object other)
  {
    return this == other || other != null && getClass() == other.getClass()
      && this.classExpression.equals(((DefaultSWRLClassExpressionBuiltInArgument)other).classExpression);
  }

  @Override public int hashCode()
  {
    return initHashCode();
  }
}
