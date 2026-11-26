package org.swrlapi.literal;

import org.apache.axis.types.Duration;
import org.junit.Test;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;
import static org.junit.Assert.*;

public class DurationArithmeticTest
{
  private Duration d(String value) { return new Duration(value); }
  private void same(String expected, Duration actual) {
    assertEquals(actual.toString(), 0, javax.xml.datatype.DatatypeFactory.newDefaultInstance().newDuration(expected)
      .compare(javax.xml.datatype.DatatypeFactory.newDefaultInstance().newDuration(XSDTimeUtil.axisDuration2XSDDurationString(actual))));
  }
  @Test public void monthsCarryAndBorrowAcrossYears() {
    same("P2Y1M", XSDTimeUtil.addYearMonthDurations(d("P1Y11M"), d("P2M")));
    same("-P11M", XSDTimeUtil.subtractYearMonthDurations(d("P1M"), d("P1Y")));
    same("P0M", XSDTimeUtil.addYearMonthDurations(d("P1Y"), d("-P12M")));
  }
  @Test public void dayTimeCarriesAndBorrowsWithFractions() {
    same("P1DT0.25S", XSDTimeUtil.addDayTimeDurations(d("PT23H59M59.75S"), d("PT0.5S")));
    same("-PT59M59.75S", XSDTimeUtil.subtractDayTimeDurations(d("PT0.25S"), d("PT1H")));
    same("PT0S", XSDTimeUtil.addDayTimeDurations(d("P1D"), d("-PT24H")));
  }
  @Test public void monthScalingRoundsTiesTowardsPositiveInfinity() {
    same("P2M", XSDTimeUtil.multiplyYearMonthDuration(d("P1M"), new BigDecimal("1.5")));
    same("-P1M", XSDTimeUtil.multiplyYearMonthDuration(d("P1M"), new BigDecimal("-1.5")));
    same("P6M", XSDTimeUtil.divideYearMonthDuration(d("P1Y"), new BigDecimal("2")));
    same("P0M", XSDTimeUtil.multiplyYearMonthDuration(d("P1Y"), BigDecimal.ZERO));
  }
  @Test public void dayTimeScalingUsesTotalSeconds() {
    same("-P2DT12H", XSDTimeUtil.multiplyDayTimeDuration(d("P1DT6H"), new BigDecimal("-2")));
    same("PT0.125S", XSDTimeUtil.divideDayTimeDuration(d("PT0.5S"), new BigDecimal("4")));
    same("PT20S", XSDTimeUtil.divideDayTimeDuration(d("PT1M"), new BigDecimal("3")));
  }
  @Test(expected = ArithmeticException.class) public void zeroMonthDivisorIsRejected() {
    XSDTimeUtil.divideYearMonthDuration(d("P1M"), BigDecimal.ZERO);
  }
  @Test(expected = ArithmeticException.class) public void zeroSecondDivisorIsRejected() {
    XSDTimeUtil.divideDayTimeDuration(d("PT1S"), BigDecimal.ZERO);
  }
  @Test(expected = IllegalArgumentException.class) public void monthsRejectDayTimeComponents() {
    XSDTimeUtil.addYearMonthDurations(d("P1D"), d("P1M"));
  }
  @Test(expected = IllegalArgumentException.class) public void secondsRejectMonthComponents() {
    XSDTimeUtil.addDayTimeDurations(d("P1D"), d("P1M"));
  }
  @Test public void subtractionSpansMonthBoundariesAndPreservesMilliseconds() {
    Date start = Date.from(Instant.parse("2024-02-28T23:00:00.125Z"));
    Date end = Date.from(Instant.parse("2024-03-01T01:00:00.250Z"));
    same("P1DT2H0.125S", XSDTimeUtil.subtractDates(end, start));
    same("-P1DT2H0.125S", XSDTimeUtil.subtractUtilDatesYieldingDayTimeDuration(start, end));
    same("PT0S", XSDTimeUtil.subtractTimes(new org.apache.axis.types.Time("10:00:00+02:00"),
      new org.apache.axis.types.Time("08:00:00Z")));
  }
  @Test public void durationValuesNormalizeForEqualityHashAndOrdering() {
    XSDDuration year = new XSDDuration("P1Y"), months = new XSDDuration("P12M");
    assertEquals(year, months); assertEquals(year.hashCode(), months.hashCode()); assertEquals(0, year.compareTo(months));
    assertTrue(new XSDDuration("PT0.125S").compareTo(new XSDDuration("PT0.126S")) < 0);
    same("PT0.001S", XSDTimeUtil.subtractDayTimeDurations(XSDTimeUtil.xsdDurationString2AxisDuration("PT0.126S"),
      XSDTimeUtil.xsdDurationString2AxisDuration("PT0.125S")));
  }
  @Test public void mixedDurationOrderingRemainsTotalAndCalendarIndependent() {
    assertTrue(new XSDDuration("P1M").compareTo(new XSDDuration("P30D")) > 0);
    assertNotEquals(new XSDDuration("P1M"), new XSDDuration("P30D"));
    assertEquals(new XSDDuration("P1D"), new XSDDuration("PT24H"));
  }

}
