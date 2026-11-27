package org.swrlapi.builtins.temporal;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import java.util.GregorianCalendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class TemporalThreadInitializationTest
{
  private final DatetimeStringProcessor processor;
  private final String text;
  public TemporalThreadInitializationTest(String format, boolean xml) {
    processor = xml ? new XSDDateTimeStringProcessor() : new JDBCDatetimeStringProcessor();
    text = xml ? "2024-01-15T10:20:30.123" : "2024-01-15 10:20:30.123";
  }
  @Parameterized.Parameters(name = "{0}") public static Collection<Object[]> formats() {
    return Arrays.asList(new Object[]{"XML", true}, new Object[]{"JDBC", false});
  }

  @Test public void existingProcessorInitializesEveryThread() throws Exception {
    assertEquals(text, processor.normalizeDatetimeString(text, Temporal.MILLISECONDS));
    ExecutorService executor = Executors.newFixedThreadPool(2);
    try {
      for (int i = 0; i < 4; i++)
        assertEquals(text, executor.submit(() -> processor.normalizeDatetimeString(text, Temporal.MILLISECONDS))
          .get(5, TimeUnit.SECONDS));
    } finally { executor.shutdownNow(); }
  }

  @Test public void existingCalendarHelperInitializesEveryThread() throws Exception {
    Temporal temporal = new Temporal(processor);
    GregorianCalendar expected = new GregorianCalendar(2024, 0, 15, 10, 20, 30);
    expected.set(GregorianCalendar.MILLISECOND, 123);
    long expectedCount = expected.getTimeInMillis() + Temporal.MillisecondsTo1970;
    assertEquals(expectedCount, temporal.datetimeString2GranuleCount(text, Temporal.MILLISECONDS));
    ExecutorService executor = Executors.newSingleThreadExecutor();
    try {
      assertEquals(expectedCount, (long)executor.submit(() ->
        temporal.datetimeString2GranuleCount(text, Temporal.MILLISECONDS)).get(5, TimeUnit.SECONDS));
    } finally { executor.shutdownNow(); }
  }
}
