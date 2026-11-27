package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.dataflow.qual.Deterministic;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.semanticweb.owlapi.model.IRI;
import org.swrlapi.sqwrl.exceptions.SQWRLException;
import org.swrlapi.sqwrl.values.SQWRLEntityResultValue;

abstract class DefaultSQWRLEntityResultValue extends DefaultSQWRLResultValue implements SQWRLEntityResultValue
{
  private final @NonNull IRI iri;
  private final @NonNull String prefixedName;
  private final @NonNull String shortForm;

  DefaultSQWRLEntityResultValue(@NonNull IRI iri, @NonNull String prefixedName, @NonNull String shortForm)
  {
    this.iri = iri;
    this.prefixedName = prefixedName;
    this.shortForm = shortForm;
  }

  @Override public @NonNull IRI getIRI()
  {
    return this.iri;
  }

  @Override public @NonNull String getPrefixedName()
  {
    return this.prefixedName;
  }

  @Override public @NonNull String getShortName()
  {
    return this.shortForm;
  }

  @Override public boolean isEntity()
  {
    return true;
  }

  @Override public @NonNull SQWRLEntityResultValue asEntityResult() throws SQWRLException
  {
    return this;
  }

  @SideEffectFree @Deterministic @Override public boolean equals(@Nullable Object obj)
  {
    if (this == obj)
      return true;
    if ((obj == null) || (obj.getClass() != this.getClass()))
      return false;
    DefaultSQWRLEntityResultValue n = (DefaultSQWRLEntityResultValue)obj;

    return this.iri.equals(n.iri);
  }

  @SideEffectFree @Deterministic @Override public int hashCode()
  {
    int hash = 298;
    hash = hash + (null == this.iri ? 0 : this.iri.hashCode());
    return hash;
  }

  @SideEffectFree @Deterministic @Override public int compareTo(@NonNull SQWRLEntityResultValue o)
  {
    if (o == null)
      throw new NullPointerException();

    return this.iri.compareTo(o.getIRI());
  }

   @SideEffectFree @Override public @NonNull String toString()
  {
    return this.prefixedName;
  }
}
