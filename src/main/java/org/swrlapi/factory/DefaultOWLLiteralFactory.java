package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLDataFactory;
import org.semanticweb.owlapi.model.OWLDatatype;
import org.semanticweb.owlapi.model.OWLLiteral;
import org.semanticweb.owlapi.vocab.XSDVocabulary;
import org.swrlapi.literal.OWLLiteralValidator;
import org.swrlapi.literal.XSDDate;
import org.swrlapi.literal.XSDDateTime;
import org.swrlapi.literal.XSDDuration;
import org.swrlapi.literal.XSDTime;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.util.List;

class DefaultOWLLiteralFactory implements OWLLiteralFactory
{
  private final @NonNull OWLDatatypeFactory datatypeFactory;
  private final @NonNull OWLDataFactory dataFactory;

  public DefaultOWLLiteralFactory()
  {
    this.datatypeFactory = SWRLAPIInternalFactory.createOWLDatatypeFactory();
    this.dataFactory = OWLManager.getOWLDataFactory();
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(byte b)
  {
    return this.dataFactory.getOWLLiteral("" + b, getOWLDatatypeFactory().getByteDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(short s)
  {
    return this.dataFactory.getOWLLiteral("" + s, getOWLDatatypeFactory().getShortDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(int i)
  {
    return this.dataFactory.getOWLLiteral("" + i, getOWLDatatypeFactory().getIntDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(long l)
  {
    return this.dataFactory.getOWLLiteral("" + l, getOWLDatatypeFactory().getLongDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(float f)
  {
    return this.dataFactory.getOWLLiteral("" + f, getOWLDatatypeFactory().getFloatDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(double d)
  {
    return this.dataFactory.getOWLLiteral("" + d, getOWLDatatypeFactory().getDoubleDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(@NonNull BigDecimal d)
  {
    return this.dataFactory.getOWLLiteral("" + d, getOWLDatatypeFactory().getDecimalDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(@NonNull BigInteger i)
  {
    return this.dataFactory.getOWLLiteral("" + i, getOWLDatatypeFactory().getIntegerDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(@NonNull String s)
  {
    return this.dataFactory.getOWLLiteral(s, getOWLDatatypeFactory().getStringDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(boolean b)
  {
    return this.dataFactory.getOWLLiteral("" + b, getOWLDatatypeFactory().getBooleanDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(URI uri)
  {
    return this.dataFactory.getOWLLiteral("" + uri, getOWLDatatypeFactory().getURIDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(@NonNull XSDDate date)
  {
    return this.dataFactory.getOWLLiteral(date.getContent(), getOWLDatatypeFactory().getDateDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(@NonNull XSDTime time)
  {
    return this.dataFactory.getOWLLiteral(time.getContent(), getOWLDatatypeFactory().getTimeDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(@NonNull XSDDateTime datetime)
  {
    return this.dataFactory.getOWLLiteral(datetime.getContent(), getOWLDatatypeFactory().getDateTimeDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(@NonNull XSDDuration duration)
  {
    return this.dataFactory.getOWLLiteral(duration.getContent(), getOWLDatatypeFactory().getDurationDatatype());
  }

  @Override public @NonNull OWLLiteral getOWLLiteral(@NonNull String literal, @NonNull OWLDatatype datatype)
  {
    validateOWLLiteral(literal, datatype);
    return this.dataFactory.getOWLLiteral(literal, datatype);
  }

  @Override public @NonNull OWLLiteral createLeastNarrowNumericOWLLiteral(double value,
      @NonNull List<@NonNull OWLLiteral> inputLiterals)
  {
    if (isWidestNumericLiteralAByte(inputLiterals))
      return getOWLLiteral((byte)value);
    else if (isWidestNumericLiteralAShort(inputLiterals))
      return getOWLLiteral((short)value);
    else if (isWidestNumericLiteralAnInt(inputLiterals))
      return getOWLLiteral((int)value);
    else if (isWidestNumericLiteralALong(inputLiterals))
      return getOWLLiteral((long)value);
    else if (isWidestNumericLiteralAFloat(inputLiterals))
      return getOWLLiteral((float)value);
    else
      return getOWLLiteral(value);
  }

  private boolean isWidestNumericLiteralAByte(@NonNull List<@NonNull OWLLiteral> literals)
  {
    for (OWLLiteral literal : literals)
      if (isShort(literal) || isInt(literal) || isLong(literal) || isFloat(literal) || isDouble(literal))
        return false;
    return true;
  }

  private boolean isWidestNumericLiteralAShort(@NonNull List<@NonNull OWLLiteral> literals)
  {
    for (OWLLiteral literal : literals)
      if (isInt(literal) || isLong(literal) || isFloat(literal) || isDouble(literal))
        return false;
    return true;
  }

  private boolean isWidestNumericLiteralAnInt(@NonNull List<@NonNull OWLLiteral> literals)
  {
    for (OWLLiteral literal : literals)
      if (isLong(literal) || isFloat(literal) || isDouble(literal))
        return false;
    return true;
  }

  private boolean isWidestNumericLiteralALong(@NonNull List<@NonNull OWLLiteral> literals)
  {
    for (OWLLiteral literal : literals)
      if (isFloat(literal) || isDouble(literal))
        return false;
    return true;
  }

  private boolean isWidestNumericLiteralAFloat(@NonNull List<@NonNull OWLLiteral> literals)
  {
    for (OWLLiteral literal : literals)
      if (isDouble(literal))
        return false;
    return true;
  }

  private boolean isShort(@NonNull OWLLiteral literal)
  {
    return literal.getDatatype().getIRI().equals(XSDVocabulary.SHORT.getIRI());
  }

  private boolean isInt(@NonNull OWLLiteral literal)
  {
    return literal.getDatatype().getIRI().equals(XSDVocabulary.INT.getIRI());
  }

  private boolean isLong(@NonNull OWLLiteral literal)
  {
    return literal.getDatatype().getIRI().equals(XSDVocabulary.LONG.getIRI());
  }

  private boolean isFloat(@NonNull OWLLiteral literal)
  {
    return literal.getDatatype().isFloat();
  }

  private boolean isDouble(@NonNull OWLLiteral literal)
  {
    return literal.getDatatype().isDouble();
  }

  private void validateOWLLiteral(@NonNull String literal, @NonNull OWLDatatype datatype)
  {
    if (!OWLLiteralValidator.isValid(literal, datatype))
      throw new RuntimeException("literal value '" + literal + "' is not a valid " + datatype.getIRI());
  }

  private @NonNull OWLDatatypeFactory getOWLDatatypeFactory()
  {
    return this.datatypeFactory;
  }
}
