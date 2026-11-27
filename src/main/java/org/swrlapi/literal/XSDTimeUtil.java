package org.swrlapi.literal;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;

public class XSDTimeUtil
{
  private static final @NonNull String xsdDateTimeFormatString = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";
  private static final @NonNull String xsdDateFormatString = "yyyy-MM-dd";
  private static final @NonNull String jdbcDateTimeFormatString = "y-M-d h:m:s.S";
  private static final @NonNull String jdbcDateFormatString = "y-M-d";

  // The private supplier initializes a non-null value for every thread.
  @SuppressWarnings("nullness:type.argument")
  private static final ThreadLocal<@NonNull SimpleDateFormat> xsdDateTimeFormat = ThreadLocal
    .withInitial(() -> new SimpleDateFormat(xsdDateTimeFormatString));

  // The private supplier initializes a non-null value for every thread.
  @SuppressWarnings("nullness:type.argument")
  private static final ThreadLocal<@NonNull SimpleDateFormat> xsdDateFormat = ThreadLocal
    .withInitial(() -> new SimpleDateFormat(xsdDateFormatString));

  // The private supplier initializes a non-null value for every thread.
  @SuppressWarnings("nullness:type.argument")
  private static final ThreadLocal<@NonNull SimpleDateFormat> jdbcDateTimeFormat = ThreadLocal
    .withInitial(() -> new SimpleDateFormat(jdbcDateTimeFormatString));

  // The private supplier initializes a non-null value for every thread.
  @SuppressWarnings("nullness:type.argument")
  private static final ThreadLocal<@NonNull SimpleDateFormat> jdbcDateFormat = ThreadLocal
    .withInitial(() -> new SimpleDateFormat(jdbcDateFormatString));

  public static org.apache.axis.types.Duration addAxisDurations(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    javax.xml.datatype.Duration left = DatatypeFactory.newDefaultInstance().newDuration(axisDuration2XSDDurationString(duration1));
    javax.xml.datatype.Duration right = DatatypeFactory.newDefaultInstance().newDuration(axisDuration2XSDDurationString(duration2));
    return new PreciseDuration(left.add(right).toString());
  }

  public static int compareAxisDurations(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    int months = durationMonths(duration1).compareTo(durationMonths(duration2));
    return months != 0 ? months : durationSeconds(duration1).compareTo(durationSeconds(duration2));
  }

  public static int compareDateTimes(java.util.@NonNull Date date1, java.util.@NonNull Date date2)
  {
    return date1.compareTo(date2);
  }

  public static int compareDates(java.util.@NonNull Date date1, java.util.@NonNull Date date2)
  {
    return date1.compareTo(date2);
  }

  public static int compareAxisTimes(org.apache.axis.types.@NonNull Time time1,
    org.apache.axis.types.@NonNull Time time2)
  {
    return Long.compare(time1.getAsCalendar().getTimeInMillis(), time2.getAsCalendar().getTimeInMillis());
  }

  public static org.apache.axis.types.@NonNull Duration subtractAxisDurations(
    org.apache.axis.types.@NonNull Duration duration1, org.apache.axis.types.@NonNull Duration duration2)
  {
    javax.xml.datatype.Duration left = DatatypeFactory.newDefaultInstance().newDuration(axisDuration2XSDDurationString(duration1));
    javax.xml.datatype.Duration right = DatatypeFactory.newDefaultInstance().newDuration(axisDuration2XSDDurationString(duration2));
    return new PreciseDuration(left.subtract(right).toString());
  }

  /** @deprecated Use a subtype-specific operation with a numeric factor. */
  @Deprecated
  public static org.apache.axis.types.@NonNull Duration multiplyAxisDurations(
    org.apache.axis.types.@NonNull Duration duration1, org.apache.axis.types.@NonNull Duration duration2)
  {
    throw new IllegalArgumentException("Duration arithmetic requires a numeric factor and a duration subtype");
  }

  /** @deprecated Use a subtype-specific operation with a numeric factor. */
  @Deprecated
  public static org.apache.axis.types.@NonNull Duration divideAxisDurations(org.apache.axis.types.Duration duration1,
    org.apache.axis.types.Duration duration2)
  {
    throw new IllegalArgumentException("Duration arithmetic requires a numeric factor and a duration subtype");
  }

  public static org.apache.axis.types.@NonNull Duration addDayTimeDurations(
    org.apache.axis.types.@NonNull Duration duration1, org.apache.axis.types.@NonNull Duration duration2)
  {
    return secondDuration(totalSeconds(duration1).add(totalSeconds(duration2)));
  }

  public static org.apache.axis.types.@NonNull Duration subtractDayTimeDurations(
    org.apache.axis.types.@NonNull Duration duration1, org.apache.axis.types.@NonNull Duration duration2)
  {
    return secondDuration(totalSeconds(duration1).subtract(totalSeconds(duration2)));
  }

  /** @deprecated Use a subtype-specific operation with a numeric factor. */
  @Deprecated
  public static org.apache.axis.types.@NonNull Duration multiplyDayTimeDurations(
    org.apache.axis.types.@NonNull Duration duration1, org.apache.axis.types.@NonNull Duration duration2)
  {
    throw new IllegalArgumentException("multiplyDayTimeDuration requires a numeric factor");
  }

  /** @deprecated Use a subtype-specific operation with a numeric factor. */
  @Deprecated
  public static org.apache.axis.types.@NonNull Duration divideDayTimeDurations(org.apache.axis.types.Duration duration1,
    org.apache.axis.types.Duration duration2)
  {
    throw new IllegalArgumentException("divideDayTimeDuration requires a numeric factor");
  }

  public static org.apache.axis.types.@NonNull Duration addYearMonthDurations(
    org.apache.axis.types.@NonNull Duration duration1, org.apache.axis.types.@NonNull Duration duration2)
  {
    return monthDuration(totalMonths(duration1).add(totalMonths(duration2)));
  }

  public static org.apache.axis.types.Duration subtractYearMonthDurations(org.apache.axis.types.Duration duration1,
    org.apache.axis.types.Duration duration2)
  {
    return monthDuration(totalMonths(duration1).subtract(totalMonths(duration2)));
  }

  /** @deprecated Use a subtype-specific operation with a numeric factor. */
  @Deprecated
  public static org.apache.axis.types.Duration multiplyYearMonthDurations(org.apache.axis.types.Duration duration1,
    org.apache.axis.types.Duration duration2)
  {
    throw new IllegalArgumentException("multiplyYearMonthDuration requires a numeric factor");
  }

  /** @deprecated Use a subtype-specific operation with a numeric factor. */
  @Deprecated
  public static org.apache.axis.types.Duration divideYearMonthDurations(org.apache.axis.types.Duration duration1,
    org.apache.axis.types.Duration duration2)
  {
    throw new IllegalArgumentException("divideYearMonthDuration requires a numeric factor");
  }

  public static org.apache.axis.types.Duration multiplyYearMonthDuration(
    org.apache.axis.types.Duration duration, java.math.BigDecimal factor)
  {
    return monthDuration(totalMonths(duration).multiply(factor));
  }

  public static org.apache.axis.types.Duration divideYearMonthDuration(
    org.apache.axis.types.Duration duration, java.math.BigDecimal factor)
  {
    return monthDuration(totalMonths(duration).divide(factor, java.math.MathContext.DECIMAL128));
  }

  public static org.apache.axis.types.Duration multiplyDayTimeDuration(
    org.apache.axis.types.Duration duration, java.math.BigDecimal factor)
  {
    return secondDuration(totalSeconds(duration).multiply(factor));
  }

  public static org.apache.axis.types.Duration divideDayTimeDuration(
    org.apache.axis.types.Duration duration, java.math.BigDecimal factor)
  {
    return secondDuration(totalSeconds(duration).divide(factor, java.math.MathContext.DECIMAL128));
  }

  public static org.apache.axis.types.Duration subtractDates(java.util.Date date1, java.util.Date date2)
  {
    return secondDuration(java.math.BigDecimal.valueOf(date1.getTime()).subtract(
      java.math.BigDecimal.valueOf(date2.getTime())).movePointLeft(3));
  }

  public static org.apache.axis.types.Duration subtractTimes(org.apache.axis.types.Time time1,
    org.apache.axis.types.Time time2)
  {
    return subtractDates(time1.getAsCalendar().getTime(), time2.getAsCalendar().getTime());
  }

  // Axis 1.4 rounds setSeconds(double) to hundredths, even when parsing a lexical value.
  private static final class PreciseDuration extends org.apache.axis.types.Duration
  {
    private static final long serialVersionUID = 1L;
    private double preciseSeconds;
    PreciseDuration() { super(); }
    PreciseDuration(String value) { super(value); }
    PreciseDuration(boolean negative, int years, int months, int days, int hours, int minutes, double seconds) {
      super(negative, years, months, days, hours, minutes, seconds);
    }
    @Override public void setSeconds(double seconds) { super.setSeconds(seconds); preciseSeconds = seconds; }
    @Override public void setSeconds(int seconds) { super.setSeconds(seconds); preciseSeconds = seconds; }
    @Override public double getSeconds() { return preciseSeconds; }
    @Override public String toString() { return axisDuration2XSDDurationString(this); }
  }

  // Duration subtypes have one dimension: signed months or signed seconds.
  private static java.math.BigDecimal totalMonths(org.apache.axis.types.Duration duration)
  {
    if (duration.getDays() != 0 || duration.getHours() != 0 || duration.getMinutes() != 0 || duration.getSeconds() != 0)
      throw new IllegalArgumentException("Expected a year-month duration");
    return durationMonths(duration);
  }

  private static java.math.BigDecimal totalSeconds(org.apache.axis.types.Duration duration)
  {
    if (duration.getYears() != 0 || duration.getMonths() != 0)
      throw new IllegalArgumentException("Expected a day-time duration");
    return durationSeconds(duration);
  }

  static java.math.BigDecimal durationMonths(org.apache.axis.types.Duration duration)
  {
    return java.math.BigDecimal.valueOf((long)getYearsFromAxisDuration(duration) * 12 + getMonthsFromAxisDuration(duration));
  }

  static java.math.BigDecimal durationSeconds(org.apache.axis.types.Duration duration)
  {
    return java.math.BigDecimal.valueOf((long)getDaysFromAxisDuration(duration) * 86400
      + (long)getHoursFromAxisDuration(duration) * 3600 + (long)getMinutesFromAxisDuration(duration) * 60)
      .add(java.math.BigDecimal.valueOf(getSecondsFromAxisDuration(duration)));
  }

  private static org.apache.axis.types.Duration monthDuration(java.math.BigDecimal months)
  {
    // XPath round: ties go towards positive infinity, including negative values.
    long count = months.add(new java.math.BigDecimal("0.5")).setScale(0, java.math.RoundingMode.FLOOR).longValueExact();
    long magnitude = Math.abs(count);
    return new PreciseDuration(count < 0, Math.toIntExact(magnitude / 12),
      (int)(magnitude % 12), 0, 0, 0, 0);
  }

  private static org.apache.axis.types.Duration secondDuration(java.math.BigDecimal seconds)
  {
    java.math.BigDecimal magnitude = seconds.abs();
    int days = magnitude.divideToIntegralValue(java.math.BigDecimal.valueOf(86400)).intValueExact();
    magnitude = magnitude.remainder(java.math.BigDecimal.valueOf(86400));
    int hours = magnitude.intValue() / 3600;
    magnitude = magnitude.remainder(java.math.BigDecimal.valueOf(3600));
    int minutes = magnitude.intValue() / 60;
    return new PreciseDuration(seconds.signum() < 0, 0, 0, days, hours, minutes,
      magnitude.remainder(java.math.BigDecimal.valueOf(60)).doubleValue());
  }

  public static java.util.Date addYearMonthDurationToUtilDateTime(java.util.Date date,
    org.apache.axis.types.Duration duration)
  {
    return shiftMonthDuration(date, duration, 1);
  }

  public static java.util.Date addYearMonthDurationToUtilDate(java.util.Date date,
    org.apache.axis.types.Duration duration)
  {
    return shiftMonthDuration(date, duration, 1);
  }

  public static java.util.Date subtractYearMonthDurationFromUtilDateTime(java.util.Date date,
    org.apache.axis.types.Duration duration)
  {
    return shiftMonthDuration(date, duration, -1);
  }

  public static java.util.@NonNull Date subtractYearMonthDurationFromUtilDate(java.util.@NonNull Date date,
    org.apache.axis.types.@NonNull Duration duration)
  {
    return shiftMonthDuration(date, duration, -1);
  }

  public static java.util.@NonNull Date addDayTimeDurationToUtilDate(java.util.@NonNull Date date,
    org.apache.axis.types.@NonNull Duration duration)
  {
    return shiftDayDuration(date, duration, 1);
  }

  public static java.util.@NonNull Date subtractDayTimeDurationFromUtilDate(java.util.@NonNull Date date,
    org.apache.axis.types.@NonNull Duration duration)
  {
    return shiftDayDuration(date, duration, -1);
  }

  public static org.apache.axis.types.@NonNull Time addDayTimeDurationToTime(org.apache.axis.types.@NonNull Time time,
    org.apache.axis.types.@NonNull Duration duration)
  {
    Calendar result = (Calendar)time.getAsCalendar().clone();
    result.setTime(shiftDayDuration(result.getTime(), duration, 1));
    return new org.apache.axis.types.Time(result);
  }

  public static org.apache.axis.types.Time subtractDayTimeDurationFromTime(org.apache.axis.types.@NonNull Time time,
    org.apache.axis.types.@NonNull Duration duration)
  {
    Calendar result = (Calendar)time.getAsCalendar().clone();
    result.setTime(shiftDayDuration(result.getTime(), duration, -1));
    return new org.apache.axis.types.Time(result);
  }

  private static java.util.Date shiftMonthDuration(java.util.Date date,
    org.apache.axis.types.Duration duration, int direction)
  {
    Calendar result = new GregorianCalendar();
    result.setTime(date);
    int months = totalMonths(duration).multiply(java.math.BigDecimal.valueOf(direction)).intValueExact();
    long year = result.get(Calendar.ERA) == GregorianCalendar.BC ? 1L - result.get(Calendar.YEAR) : result.get(Calendar.YEAR);
    long expectedYear = Math.floorDiv(year * 12 + result.get(Calendar.MONTH) + months, 12);
    result.add(Calendar.MONTH, months);
    java.util.Date shifted = result.getTime();
    long actualYear = result.get(Calendar.ERA) == GregorianCalendar.BC ? 1L - result.get(Calendar.YEAR) : result.get(Calendar.YEAR);
    if (actualYear != expectedYear)
      throw new ArithmeticException("Date exceeds the millisecond range");
    return shifted;
  }

  private static java.util.Date shiftDayDuration(java.util.Date date,
    org.apache.axis.types.Duration duration, int direction)
  {
    // Date has millisecond precision; retain truncation but reject integer overflow.
    long millis = totalSeconds(duration).movePointRight(3).setScale(0, java.math.RoundingMode.DOWN).longValueExact();
    return new java.util.Date(Math.addExact(date.getTime(), Math.multiplyExact(direction, millis)));
  }

  public static org.apache.axis.types.@NonNull Duration subtractUtilDatesYieldingYearMonthDuration(
    java.util.@NonNull Date date1, java.util.@NonNull Date date2)
  {
    Calendar calendar1 = new GregorianCalendar();
    Calendar calendar2 = new GregorianCalendar();
    calendar1.setTime(date1);
    calendar2.setTime(date2);

    int years = calendar1.get(Calendar.YEAR) - calendar2.get(Calendar.YEAR);
    int months = calendar1.get(Calendar.MONTH) - calendar2.get(Calendar.MONTH);

    return monthDuration(java.math.BigDecimal.valueOf((long)years * 12 + months));
  }

  public static org.apache.axis.types.@NonNull Duration subtractUtilDatesYieldingDayTimeDuration(
    java.util.@NonNull Date date1, java.util.@NonNull Date date2)
  {
    return subtractDates(date1, date2);
  }

  public static @NonNull String utilDate2XSDDateTimeString(java.util.@NonNull Date date)
  {
    return xsdDateTimeFormat.get().format(date);
  }

  public static @NonNull String utilDate2XSDDateString(java.util.@NonNull Date date)
  {
    return xsdDateFormat.get().format(date);
  }

  public static @NonNull String utilDate2XSDTimeString(java.util.@NonNull Date date)
  {
    Calendar calendar = new GregorianCalendar();
    calendar.setTime(date);
    org.apache.axis.types.Time time = new org.apache.axis.types.Time(calendar);
    return time.toString();
  }

  public static org.apache.axis.types.@NonNull Time utilDate2XSDTime(java.util.@NonNull Date date)
  {
    Calendar calendar = new GregorianCalendar();
    calendar.setTime(date);
    return new org.apache.axis.types.Time(calendar);
  }

  public static java.util.@NonNull Date xsdDateTime2UtilDate(@NonNull XSDDateTime dateTime)
  {
    return xsdDateTimeString2UtilDate(dateTime.getContent());
  }

  public static java.util.@NonNull Date xsdDateTimeString2UtilDate(@NonNull String content)
  {
    return checkedUtilDate(parseXSDCalendar(content, DatatypeConstants.DATETIME));
  }

  public static java.util.@NonNull Date xsdDate2UtilDate(@NonNull XSDDate date)
  {
    return xsdDateString2UtilDate(date.getContent());
  }

  public static java.util.@NonNull Date xsdDateString2UtilDate(@NonNull String content)
  {
    return checkedUtilDate(parseXSDCalendar(content, DatatypeConstants.DATE));
  }

  public static java.util.@NonNull Date xsdTimeString2UtilDate(@NonNull String content)
  {
    org.apache.axis.types.Time time = xsdTimeString2AxisTime(content);

    return time.getAsCalendar().getTime();
  }

  public static org.apache.axis.types.@NonNull Time xsdTimeString2AxisTime(@NonNull String content)
  {
    parseXSDCalendar(content, DatatypeConstants.TIME);
    return new org.apache.axis.types.Time(content);
  }

  public static org.apache.axis.types.@NonNull Duration xsdDuration2AxisDuration(@NonNull XSDDuration duration)
  {
    return new PreciseDuration(duration.getContent());
  }

  /** Serialize Axis fields without its two-decimal-place seconds formatter. */
  public static String axisDuration2XSDDurationString(org.apache.axis.types.Duration duration)
  {
    return DatatypeFactory.newDefaultInstance().newDuration(!duration.isNegative(),
      java.math.BigInteger.valueOf(duration.getYears()), java.math.BigInteger.valueOf(duration.getMonths()),
      java.math.BigInteger.valueOf(duration.getDays()), java.math.BigInteger.valueOf(duration.getHours()),
      java.math.BigInteger.valueOf(duration.getMinutes()), java.math.BigDecimal.valueOf(duration.getSeconds())).toString();
  }

  public static org.apache.axis.types.@NonNull Duration xsdDurationString2AxisDuration(@NonNull String content)
  {
    DatatypeFactory.newDefaultInstance().newDuration(content);
    return new PreciseDuration(content);
  }

  public static @NonNull String date2JDBCDateTimeString(java.util.@NonNull Date date)
  {
    return jdbcDateTimeFormat.get().format(date);
  }

  public static @NonNull String date2JDBCDateString(java.util.Date date)
  {
    return jdbcDateFormat.get().format(date);
  }

  public static java.util.@NonNull Date jdbcDateTimeString2UtilDate(@NonNull String content)
  {
    try {
      return jdbcDateTimeFormat.get().parse(content);
    } catch (ParseException e) {
      throw new IllegalArgumentException("Invalid JDBC datetime " + content);
    }
  }

  public static java.util.@NonNull Date jdbcDateString2UtilDate(@NonNull String content)
  {
    try {
      return jdbcDateFormat.get().parse(content);
    } catch (ParseException e) {
      throw new IllegalArgumentException("Invalid JDBC date " + content);
    }
  }

  private static java.util.Date checkedUtilDate(XMLGregorianCalendar value)
  {
    GregorianCalendar calendar = value.toGregorianCalendar();
    java.util.Date date = calendar.getTime();
    java.math.BigInteger year = java.math.BigInteger.valueOf(calendar.get(Calendar.YEAR));
    if (calendar.get(Calendar.ERA) == GregorianCalendar.BC) year = year.negate();
    if (!year.equals(value.getEonAndYear()))
      throw new IllegalArgumentException("Date exceeds the millisecond range: " + value);
    return date;
  }

  private static XMLGregorianCalendar parseXSDCalendar(String content, QName expectedType)
  {
    XMLGregorianCalendar calendar = DatatypeFactory.newDefaultInstance().newXMLGregorianCalendar(content);
    if (!calendar.isValid() || !calendar.getXMLSchemaType().equals(expectedType))
      throw new IllegalArgumentException("Invalid " + expectedType.getLocalPart() + ": " + content);
    // Preserve the historical local-time interpretation when the lexical value has no timezone.
    return calendar;
  }

  public static boolean isValidXSDDateTimeString(@NonNull String content)
  {
    try {
      parseXSDCalendar(content, DatatypeConstants.DATETIME);
      return true;
    } catch (IllegalArgumentException e) {
      return false;
    }
  }

  public static boolean isValidXSDDateString(@NonNull String content)
  {
    try {
      parseXSDCalendar(content, DatatypeConstants.DATE);
      return true;
    } catch (IllegalArgumentException e) {
      return false;
    }
  }

  public static boolean isValidXSDTimeString(@NonNull String content)
  {
    try {
      parseXSDCalendar(content, DatatypeConstants.TIME);
      return true;
    } catch (IllegalArgumentException e) {
      return false;
    }
  }

  public static boolean isValidXSDDurationString(@NonNull String content)
  {
    try {
      DatatypeFactory.newDefaultInstance().newDuration(content);
      return true;
    } catch (IllegalArgumentException e) {
      return false;
    }
  }

  public static boolean isValidJDBCDateTimeString(@NonNull String content)
  {
    try {
      jdbcDateTimeFormat.get().parse(content);
      return true;
    } catch (ParseException e) {
      return false;
    }
  }

  public static int addAxisDurationYears(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getYearsFromAxisDuration(duration1) + getYearsFromAxisDuration(duration2);
  }

  public static int addAxisDurationMonths(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getMonthsFromAxisDuration(duration1) + getMonthsFromAxisDuration(duration2);
  }

  public static int addAxisDurationDays(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getDaysFromAxisDuration(duration1) + getDaysFromAxisDuration(duration2);
  }

  public static int addAxisDurationHours(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getHoursFromAxisDuration(duration1) + getHoursFromAxisDuration(duration2);
  }

  public static int addAxisDurationMinutes(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getMinutesFromAxisDuration(duration1) + getMinutesFromAxisDuration(duration2);
  }

  public static double addAxisDurationSeconds(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getSecondsFromAxisDuration(duration1) + getSecondsFromAxisDuration(duration2);
  }

  public static int subtractAxisDurationYears(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getYearsFromAxisDuration(duration1) - getYearsFromAxisDuration(duration2);
  }

  public static int subtractAxisDurationMonths(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getMonthsFromAxisDuration(duration1) - getMonthsFromAxisDuration(duration2);
  }

  public static int subtractAxisDurationDays(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getDaysFromAxisDuration(duration1) - getDaysFromAxisDuration(duration2);
  }

  public static int subtractAxisDurationHours(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getHoursFromAxisDuration(duration1) - getHoursFromAxisDuration(duration2);
  }

  public static int subtractAxisDurationMinutes(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getMinutesFromAxisDuration(duration1) - getMinutesFromAxisDuration(duration2);
  }

  public static double subtractAxisDurationSeconds(org.apache.axis.types.@NonNull Duration duration1,
    org.apache.axis.types.@NonNull Duration duration2)
  {
    return getSecondsFromAxisDuration(duration1) - getSecondsFromAxisDuration(duration2);
  }

  private static int getYearsFromAxisDuration(org.apache.axis.types.@NonNull Duration duration)
  {
    if (duration.isNegative())
      return -duration.getYears();
    else
      return duration.getYears();
  }

  private static int getMonthsFromAxisDuration(org.apache.axis.types.@NonNull Duration duration)
  {
    if (duration.isNegative())
      return -duration.getMonths();
    else
      return duration.getMonths();
  }

  private static int getDaysFromAxisDuration(org.apache.axis.types.@NonNull Duration duration)
  {
    if (duration.isNegative())
      return -duration.getDays();
    else
      return duration.getDays();
  }

  private static int getHoursFromAxisDuration(org.apache.axis.types.@NonNull Duration duration)
  {
    if (duration.isNegative())
      return -duration.getHours();
    else
      return duration.getHours();
  }

  private static int getMinutesFromAxisDuration(org.apache.axis.types.@NonNull Duration duration)
  {
    if (duration.isNegative())
      return -duration.getMinutes();
    else
      return duration.getMinutes();
  }

  private static double getSecondsFromAxisDuration(org.apache.axis.types.@NonNull Duration duration)
  {
    if (duration.isNegative())
      return -duration.getSeconds();
    else
      return duration.getSeconds();
  }
}
