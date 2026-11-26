package org.swrlapi.factory;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.owlapi.model.OWLDataFactory;
import org.semanticweb.owlapi.model.OWLLiteral;
import org.semanticweb.owlapi.model.OWLOntologyCreationException;
import org.semanticweb.owlapi.vocab.OWL2Datatype;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.HashSet;

/**
 * @see OWLLiteralFactory
 */
public class OWLLiteralFactoryTest
{
  private OWLLiteralFactory literalFactory;
  private OWLDatatypeFactory datatypeFactory;

  @Before public void setUp() throws OWLOntologyCreationException
  {
    this.literalFactory = SWRLAPIInternalFactory.createOWLLiteralFactory();
    this.datatypeFactory = SWRLAPIInternalFactory.createOWLDatatypeFactory();
  }

  @Test public void testGetOWLLiteralBoolean() throws Exception
  {
    boolean b = true;

    OWLLiteral literal = this.literalFactory.getOWLLiteral(b);

    Assert.assertEquals(literal.getDatatype(), this.datatypeFactory.getBooleanDatatype());
    Assert.assertTrue(literal.isBoolean());
    Assert.assertEquals(literal.getLiteral(), "true");
  }

  @Test public void testIntegerLiteralInteroperatesWithOWLAPIHashCollections()
  {
    OWLLiteral expected = OWLManager.getOWLDataFactory().getOWLLiteral("1", OWL2Datatype.XSD_INTEGER);
    OWLLiteral actual = this.literalFactory.getOWLLiteral(BigInteger.ONE);

    Assert.assertEquals(expected, actual);
    Assert.assertEquals(actual, expected);
    Assert.assertEquals(expected.hashCode(), actual.hashCode());
    Assert.assertTrue(new HashSet<>(Collections.singleton(expected)).contains(actual));
    Assert.assertTrue(new HashSet<>(Collections.singleton(actual)).contains(expected));
  }

  @Test public void testTypedLiteralsAgreeWithOWLAPI()
  {
    OWLDataFactory factory = OWLManager.getOWLDataFactory();
    OWLLiteral[] literals = {
      this.literalFactory.getOWLLiteral((byte)1),
      this.literalFactory.getOWLLiteral((short)1),
      this.literalFactory.getOWLLiteral(1),
      this.literalFactory.getOWLLiteral(1L),
      this.literalFactory.getOWLLiteral(1.25F),
      this.literalFactory.getOWLLiteral(1.25D),
      this.literalFactory.getOWLLiteral(new BigDecimal("1.25")),
      this.literalFactory.getOWLLiteral(new BigInteger("12345678901234567890")),
      this.literalFactory.getOWLLiteral(true),
      this.literalFactory.getOWLLiteral("text"),
      this.literalFactory.getOWLLiteral("1", this.datatypeFactory.getIntegerDatatype())
    };
    for (OWLLiteral actual : literals) {
      OWLLiteral expected = factory.getOWLLiteral(actual.getLiteral(), actual.getDatatype());
      Assert.assertEquals(expected, actual);
      Assert.assertEquals(actual, expected);
      Assert.assertEquals(expected.hashCode(), actual.hashCode());
    }
  }
}
