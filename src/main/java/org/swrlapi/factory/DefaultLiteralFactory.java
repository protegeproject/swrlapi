package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.semanticweb.owlapi.model.OWLLiteral;
import org.swrlapi.literal.Literal;
import org.swrlapi.literal.XSDDate;
import org.swrlapi.literal.XSDDateTime;
import org.swrlapi.literal.XSDDuration;
import org.swrlapi.literal.XSDTime;

import java.net.URI;

class DefaultLiteralFactory implements LiteralFactory
{
  private final @NonNull OWLLiteralFactory owlLiteralFactory;

  public DefaultLiteralFactory()
  {
    this.owlLiteralFactory = SWRLAPIInternalFactory.createOWLLiteralFactory();
  }

  @Override public @NonNull Literal getLiteral(byte b)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(b));
  }

  @Override public @NonNull Literal getLiteral(short s)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(s));
  }

  @Override public @NonNull Literal getLiteral(float value)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(value));
  }

  @Override public @NonNull Literal getLiteral(int value)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(value));
  }

  @Override public @NonNull Literal getLiteral(double value)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(value));
  }

  @Override public @NonNull Literal getLiteral(@NonNull String value)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(value));
  }

  @Override public @NonNull Literal getLiteral(boolean value)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(value));
  }

  @Override public @NonNull Literal getLiteral(@NonNull URI uri)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(uri));
  }

  @Override public @NonNull Literal getLiteral(@NonNull XSDDate date)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(date));
  }

  @Override public @NonNull Literal getLiteral(@NonNull XSDTime time)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(time));
  }

  @Override public @NonNull Literal getLiteral(@NonNull XSDDateTime datetime)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(datetime));
  }

  @Override public @NonNull Literal getLiteral(@NonNull XSDDuration duration)
  {
    return SWRLAPIInternalFactory.createLiteral(getOWLLiteralFactory().getOWLLiteral(duration));
  }

  @Override public @NonNull Literal getLiteral(@NonNull OWLLiteral literal)
  {
    return SWRLAPIInternalFactory.createLiteral(literal);
  }

  private @NonNull OWLLiteralFactory getOWLLiteralFactory()
  {
    return this.owlLiteralFactory;
  }
}
