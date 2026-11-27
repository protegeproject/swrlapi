package org.swrlapi.factory;

import org.junit.Test;
import org.swrlapi.sqwrl.SQWRLResultManager;
import org.swrlapi.sqwrl.exceptions.SQWRLInvalidColumnNameException;
import org.swrlapi.sqwrl.values.SQWRLResultValue;
import static org.junit.Assert.*;

public class ResultColumnNullnessTest
{
  @Test public void originalAndDisplayedNamesResolveTheSameNonemptyColumn() throws Exception {
    SQWRLResultManager result = SWRLAPIInternalFactory.createSQWRLResultManager(SWRLAPIFactory.createIRIResolver());
    result.addColumn("sum");
    result.addColumnDisplayName("Total");
    result.configured();
    SQWRLResultValue value = SWRLAPIInternalFactory.createSQWRLResultValueFactory(SWRLAPIFactory.createIRIResolver())
      .getLiteralValue(5);
    result.openRow();
    result.addCell(value);
    result.closeRow();
    result.prepared();
    assertEquals(1, result.getColumn("sum").size());
    assertEquals(value, result.getColumn("sum").get(0));
    assertSame(result.getColumn("sum"), result.getColumn("Total"));
    assertSame(result.getColumn("Total"), result.getColumn(0));
    assertThrows(SQWRLInvalidColumnNameException.class, () -> result.getColumn("absent"));
  }
}
