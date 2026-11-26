package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.dataflow.qual.Deterministic;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.semanticweb.owlapi.model.OWLLiteral;
import org.semanticweb.owlapi.model.OWLObject;
import org.semanticweb.owlapi.model.OWLObjectVisitor;
import org.semanticweb.owlapi.model.OWLObjectVisitorEx;
import org.semanticweb.owlapi.model.SWRLObjectVisitor;
import org.semanticweb.owlapi.model.SWRLObjectVisitorEx;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentType;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitor;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitorEx;
import org.swrlapi.builtins.arguments.SWRLLiteralBuiltInArgument;
import org.swrlapi.exceptions.SWRLBuiltInException;
import org.swrlapi.literal.OWLLiteralComparator;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;

class DefaultSWRLLiteralBuiltInArgument extends DefaultSWRLBuiltInArgument implements SWRLLiteralBuiltInArgument
{
  private static final long serialVersionUID = 1L;

  @NonNull private final OWLLiteral literal;

  public DefaultSWRLLiteralBuiltInArgument(@NonNull OWLLiteral literal)
  {
    this.literal = literal;
  }

  @NonNull @Override public SWRLBuiltInArgumentType<?> getSWRLBuiltInArgumentType()
  {
    return SWRLBuiltInArgumentType.LITERAL;
  }

  @NonNull @Override public OWLLiteral getLiteral()
  {
    return this.literal;
  }

  @NonNull @Override public SWRLLiteralBuiltInArgument asSWRLLiteralBuiltInArgument() throws SWRLBuiltInException
  {
    return this;
  }

  @SideEffectFree @Deterministic @Override public boolean equals(@Nullable Object o)
  {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }

    DefaultSWRLLiteralBuiltInArgument that = (DefaultSWRLLiteralBuiltInArgument)o;

    return this.literal.equals(that.literal);
  }

  @SideEffectFree @Deterministic @Override public int hashCode()
  {
    return this.literal.hashCode();
  }

  @Override protected int compareValue(DefaultSWRLBuiltInArgument other)
  {
    OWLLiteral otherLiteral = ((DefaultSWRLLiteralBuiltInArgument)other).literal;
    boolean numeric = OWLLiteralComparator.isNumeric(this.literal);
    boolean otherNumeric = OWLLiteralComparator.isNumeric(otherLiteral);
    int difference;
    if (numeric && otherNumeric) {
      int category = numericCategory(this.literal);
      difference = Integer.compare(category, numericCategory(otherLiteral));
      if (difference == 0 && category == 1)
        difference = new BigDecimal(this.literal.getLiteral()).compareTo(new BigDecimal(otherLiteral.getLiteral()));
    } else if (numeric != otherNumeric)
      difference = numeric ? -1 : 1;
    else {
      difference = this.literal.getDatatype().compareTo(otherLiteral.getDatatype());
      if (difference == 0)
        difference = OWLLiteralComparator.COMPARATOR.compare(this.literal, otherLiteral);
    }
    // Value ordering is useful to SQWRL, but distinct lexical forms, datatypes,
    // and language tags must not collapse in a TreeSet of arguments.
    return difference != 0 ? difference : this.literal.compareTo(otherLiteral);
  }

  private static int numericCategory(OWLLiteral literal)
  {
    String value = literal.getLiteral();
    if (literal.isFloat() || literal.isDouble()) {
      if (value.equals("-INF") || value.equals("-Infinity"))
        return 0;
      if (value.equals("INF") || value.equals("Infinity"))
        return 2;
      if (value.equals("NaN"))
        return 3;
    }
    try {
      new BigDecimal(value);
      return 1;
    } catch (NumberFormatException e) {
      // OWLAPI can represent ill-typed literals; give them a stable structural order.
      return 4;
    }
  }

  @Override protected Collection<? extends OWLObject> getSignatureObjects()
  {
    return Collections.singleton(this.literal);
  }

  @Override public void accept(@NonNull SWRLObjectVisitor visitor)
  {
    visitor.visit(this);
  }

  @NonNull @Override public <@NonNull O> O accept(@NonNull SWRLObjectVisitorEx<@NonNull O> visitor)
  {
    return visitor.visit(this);
  }

  @Override public void accept(@NonNull OWLObjectVisitor visitor)
  {
    visitor.visit(this);
  }

  @NonNull @Override public <@NonNull O> O accept(@NonNull OWLObjectVisitorEx<@NonNull O> visitor)
  {
    return visitor.visit(this);
  }

  @NonNull @Override public <@NonNull T> T accept(@NonNull SWRLBuiltInArgumentVisitorEx<@NonNull T> visitor)
  {
    return visitor.visit(this);
  }

  @Override public void accept(@NonNull SWRLBuiltInArgumentVisitor visitor)
  {
    visitor.visit(this);
  }

   @NonNull @SideEffectFree @Override public String toString()
  {
    return this.literal.getLiteral();
  }

}
