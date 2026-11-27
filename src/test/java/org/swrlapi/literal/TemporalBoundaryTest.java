package org.swrlapi.literal;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.apache.axis.types.Duration;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class TemporalBoundaryTest
{
  private final Runnable assertion;
  public TemporalBoundaryTest(String name, Runnable assertion) { this.assertion = assertion; }
  private static Object[] row(String name, Runnable assertion) { return new Object[]{name, assertion}; }
  private static void rejects(Runnable call) {
    try { call.run(); fail("Expected a checked range/type failure"); }
    catch (IllegalArgumentException | ArithmeticException expected) { }
  }
  @Parameterized.Parameters(name = "{0}") public static Collection<Object[]> cases() {
    List<Object[]> rows = new ArrayList<>();
    for (String duration : new String[]{"PT10000000000000000S", "-PT10000000000000000S"})
      rows.add(row("millisecond overflow " + duration, () -> rejects(() -> XSDTimeUtil.addDayTimeDurationToUtilDate(new Date(0), new Duration(duration)))));
    rows.add(row("date addition overflow", () -> rejects(() -> XSDTimeUtil.addDayTimeDurationToUtilDate(new Date(Long.MAX_VALUE), new Duration("PT1S")))));
    rows.add(row("date subtraction overflow", () -> rejects(() -> XSDTimeUtil.subtractDayTimeDurationFromUtilDate(new Date(Long.MIN_VALUE), new Duration("PT1S")))));
    rows.add(row("month date overflow", () -> rejects(() -> XSDTimeUtil.addYearMonthDurationToUtilDate(new Date(Long.MAX_VALUE), new Duration("P1M")))));
    rows.add(row("day-time rejects months", () -> rejects(() -> XSDTimeUtil.addDayTimeDurationToUtilDate(new Date(0), new Duration("P1M")))));
    rows.add(row("year-month rejects seconds", () -> rejects(() -> XSDTimeUtil.addYearMonthDurationToUtilDate(new Date(0), new Duration("PT1S")))));
    for (String year : new String[]{"300000000", "-300000000", "1000000000000"})
      rows.add(row("date conversion overflow " + year, () -> rejects(() -> XSDTimeUtil.xsdDateTimeString2UtilDate(year + "-01-01T00:00:00Z"))));
    for (String text : new String[]{"2024-03-10T01:30:00-08:00", "2024-03-10T03:30:00-07:00", "2024-11-03T01:30:00-07:00", "2024-11-03T01:30:00-08:00"})
      rows.add(row("explicit DST offset " + text, () -> assertEquals(OffsetDateTime.parse(text).toInstant(), XSDTimeUtil.xsdDateTimeString2UtilDate(text).toInstant())));
    for (String text : new String[]{"2024-01-15T12:00:00", "2024-07-15T12:00:00"})
      rows.add(row("legacy implicit timezone " + text, () -> assertEquals(LocalDateTime.parse(text).atZone(ZoneId.systemDefault()).toInstant(), XSDTimeUtil.xsdDateTimeString2UtilDate(text).toInstant())));
    rows.add(row("date-time literal crosses threads", () -> acrossThreads(new XSDDateTime("2024-01-01T12:00:00Z"), new XSDDateTime("2024-01-01T14:00:00+02:00"))));
    rows.add(row("date literal crosses threads", () -> acrossThreads(new XSDDate("2024-01-01Z"), new XSDDate("2024-01-01Z"))));
    rows.add(row("maximum Date plus zero", () -> assertEquals(new Date(Long.MAX_VALUE),
      XSDTimeUtil.addDayTimeDurationToUtilDate(new Date(Long.MAX_VALUE), new Duration("PT0S")))));
    rows.add(row("minimum Date plus a second", () -> assertEquals(new Date(Long.MIN_VALUE + 1000),
      XSDTimeUtil.addDayTimeDurationToUtilDate(new Date(Long.MIN_VALUE), new Duration("PT1S")))));
    rows.add(row("Date helper truncates submillisecond fractions", () -> assertEquals(new Date(0),
      XSDTimeUtil.addDayTimeDurationToUtilDate(new Date(0), XSDTimeUtil.xsdDurationString2AxisDuration("PT0.0009S")))));
    rows.add(row("legacy date-time equality has millisecond precision", () -> assertEquals(
      new XSDDateTime("2024-01-01T12:00:00.123456Z"), new XSDDateTime("2024-01-01T12:00:00.123457Z"))));
    assertEquals(22, rows.size());
    return rows;
  }
  private static void acrossThreads(Object a, Object b) {
    ExecutorService executor = Executors.newSingleThreadExecutor();
    try { executor.submit(() -> { assertEquals(a, b); assertEquals(a.hashCode(), b.hashCode()); }).get(5, TimeUnit.SECONDS); }
    catch (Exception e) { throw new AssertionError(e); }
    finally { executor.shutdownNow(); }
  }
  @Test public void temporalBoundaryContract() { assertion.run(); }
}
