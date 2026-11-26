package org.swrlapi.literal;

import org.junit.Test;
import java.time.Instant;
import java.util.Date;
import static org.junit.Assert.*;

public class XSDTimeUtilTest
{
  @Test public void dateTimesRespectOffsetsAcrossDays() {
    assertEquals(Instant.parse("2025-12-31T23:30:00Z"), XSDTimeUtil.xsdDateTimeString2UtilDate("2026-01-01T01:30:00+02:00").toInstant());
    assertEquals(XSDTimeUtil.xsdDateTimeString2UtilDate("2026-01-01T08:00:00Z"), XSDTimeUtil.xsdDateTimeString2UtilDate("2026-01-01T10:00:00+02:00"));
    assertTrue(new XSDDateTime("2026-01-01T10:00:00+02:00").compareTo(new XSDDateTime("2026-01-01T09:00:00Z")) < 0);
  }

  @Test public void datesRespectOffsets() {
    assertEquals(Instant.parse("2025-12-31T22:00:00Z"), XSDTimeUtil.xsdDateString2UtilDate("2026-01-01+02:00").toInstant());
    assertTrue(new XSDDate("2026-01-01+02:00").compareTo(new XSDDate("2026-01-01Z")) < 0);
  }

  @Test public void fractionalSecondsAndAfternoonOrderingArePreserved() {
    assertEquals(Instant.parse("2026-01-01T18:00:00.123Z"), XSDTimeUtil.xsdDateTimeString2UtilDate("2026-01-01T18:00:00.123Z").toInstant());
    assertTrue(new XSDDateTime("2026-01-01T13:00:00Z").compareTo(new XSDDateTime("2026-01-01T02:00:00Z")) > 0);
    assertTrue(new XSDDateTime("2026-01-01T13:00:00.001Z").compareTo(new XSDDateTime("2026-01-01T13:00:00Z")) > 0);
  }

  @Test public void serializationRoundTripsInstantAndMilliseconds() {
    Date value = Date.from(Instant.parse("2026-07-01T18:32:15.123Z"));
    assertEquals(value, XSDTimeUtil.xsdDateTimeString2UtilDate(XSDTimeUtil.utilDate2XSDDateTimeString(value)));
  }

  @Test public void dateTimeValidationRejectsInvalidCalendarAndTrailingText() {
    for (String value : new String[]{"2026-02-30T12:00:00Z", "2026-01-01T25:00:00Z", "2026-01-01T12:00:00Zgarbage", "2026-01-01", "2026-01-01T12:00:00+15:00"}) {
      assertFalse(value, XSDTimeUtil.isValidXSDDateTimeString(value));
      try { XSDTimeUtil.xsdDateTimeString2UtilDate(value); fail(value); } catch (IllegalArgumentException expected) { }
    }
  }

  @Test public void datesAndTimesRequireCorrectLexicalType() {
    assertFalse(XSDTimeUtil.isValidXSDDateString("2026-02-30"));
    assertFalse(XSDTimeUtil.isValidXSDDateString("2026-01-01T00:00:00Z"));
    assertFalse(XSDTimeUtil.isValidXSDTimeString("25:00:00"));
    assertFalse(XSDTimeUtil.isValidXSDTimeString("12:00:00Zgarbage"));
    assertTrue(XSDTimeUtil.isValidXSDDateTimeString("2024-02-29T23:59:59.999-05:00"));
    assertTrue(XSDTimeUtil.isValidXSDDateTimeString("2026-01-01T12:00:00"));
  }

  @Test public void timeOrderingUsesTwentyFourHourClockAndOffsets() {
    assertTrue(new XSDTime("13:00:00Z").compareTo(new XSDTime("02:00:00Z")) > 0);
    assertEquals(0, new XSDTime("10:00:00+02:00").compareTo(new XSDTime("08:00:00Z")));
  }
  @Test public void dayTimeShiftsPreserveNoonAndFractionalSeconds() {
    Date start = Date.from(Instant.parse("1999-01-01T12:12:12.123Z"));
    org.apache.axis.types.Duration duration = new org.apache.axis.types.Duration("P1DT0.5S");
    Date shifted = XSDTimeUtil.addDayTimeDurationToUtilDate(start, duration);
    assertEquals(Instant.parse("1999-01-02T12:12:12.623Z"), shifted.toInstant());
    assertEquals(start, XSDTimeUtil.subtractDayTimeDurationFromUtilDate(shifted, duration));
    assertEquals(start, XSDTimeUtil.addDayTimeDurationToUtilDate(start, new org.apache.axis.types.Duration("PT0S")));
    assertEquals(Instant.parse("1999-01-01T12:12:11.623Z"), XSDTimeUtil.addDayTimeDurationToUtilDate(start, new org.apache.axis.types.Duration("-PT0.5S")).toInstant());
  }

  @Test public void yearMonthShiftsPreserveTimeAndClampMonthEnd() {
    Date start = XSDTimeUtil.xsdDateTimeString2UtilDate("2024-01-31T18:12:12.123");
    Date expected = XSDTimeUtil.xsdDateTimeString2UtilDate("2024-02-29T18:12:12.123");
    org.apache.axis.types.Duration month = new org.apache.axis.types.Duration("P1M");
    assertEquals(expected, XSDTimeUtil.addYearMonthDurationToUtilDate(start, month));
    assertEquals(expected, XSDTimeUtil.addYearMonthDurationToUtilDateTime(start, month));
    assertEquals(XSDTimeUtil.xsdDateTimeString2UtilDate("2023-12-31T18:12:12.123"), XSDTimeUtil.subtractYearMonthDurationFromUtilDateTime(start, month));
  }

  @Test public void timeShiftsWrapMidnightAndRetainFractions() {
    org.apache.axis.types.Time start = XSDTimeUtil.xsdTimeString2AxisTime("23:59:59.500Z");
    org.apache.axis.types.Duration second = new org.apache.axis.types.Duration("PT1S");
    assertEquals(new XSDTime("00:00:00.500Z"), new XSDTime(XSDTimeUtil.addDayTimeDurationToTime(start, second).toString()));
    assertEquals(new XSDTime("23:59:58.500Z"), new XSDTime(XSDTimeUtil.subtractDayTimeDurationFromTime(start, second).toString()));
  }

}
