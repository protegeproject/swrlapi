package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.dataflow.qual.Deterministic;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLEntity;
import org.semanticweb.owlapi.model.OWLObject;
import org.semanticweb.owlapi.model.OWLObjectVisitor;
import org.semanticweb.owlapi.model.OWLObjectVisitorEx;
import org.semanticweb.owlapi.model.SWRLObjectVisitor;
import org.semanticweb.owlapi.model.SWRLObjectVisitorEx;
import org.swrlapi.builtins.arguments.SWRLNamedBuiltInArgument;

import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.stream.Stream;

abstract class DefaultSWRLNamedBuiltInArgument extends DefaultSWRLBuiltInArgument implements SWRLNamedBuiltInArgument
{
  private static final long serialVersionUID = 1L;

  private final @NonNull OWLEntity entity;

  protected DefaultSWRLNamedBuiltInArgument(@NonNull OWLEntity entity)
  {
    this.entity = entity;
  }

  @NonNull OWLEntity getOWLEntity()
  {
    return this.entity;
  }

  @Override public @NonNull IRI getIRI()
  {
    return this.entity.getIRI();
  }

  @Override public @NonNull SWRLNamedBuiltInArgument asSWRLNamedBuiltInArgument()
  {
    return this;
  }

  @Override protected int compareValue(DefaultSWRLBuiltInArgument other)
  {
    return this.entity.compareTo(((DefaultSWRLNamedBuiltInArgument)other).entity);
  }

  @Override public Stream<?> components()
  {
    return Stream.of(this.entity);
  }

  @Override protected Collection<? extends OWLObject> getSignatureObjects()
  {
    return Collections.singleton(this.entity);
  }

  @SideEffectFree @Deterministic @Override public boolean equals(@Nullable Object o)
  {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;

    DefaultSWRLNamedBuiltInArgument that = (DefaultSWRLNamedBuiltInArgument)o;

    return Objects.equals(entity, that.entity);

  }

  @SideEffectFree @Deterministic @Override public int hashCode()
  {
    return entity != null ? entity.hashCode() : 0;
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

   @SideEffectFree @Override public @NonNull String toString()
  {
    return this.entity.toString();
  }
}
