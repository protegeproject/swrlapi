package org.swrlapi.sqwrl.values;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SQWRLResultValueType<E extends SQWRLResultValue>
{
  public static final @NonNull SQWRLResultValueType<SQWRLClassResultValue> CLASS;
  public static final @NonNull SQWRLResultValueType<SQWRLClassExpressionResultValue> CLASS_EXPRESSION;
  public static final @NonNull SQWRLResultValueType<SQWRLIndividualResultValue> INDIVIDUAL;
  public static final @NonNull SQWRLResultValueType<SQWRLNamedIndividualResultValue> NAMED_INDIVIDUAL;
  public static final @NonNull SQWRLResultValueType<SQWRLObjectPropertyResultValue> OBJECT_PROPERTY;
  public static final @NonNull SQWRLResultValueType<SQWRLObjectPropertyExpressionResultValue> OBJECT_PROPERTY_EXPRESSION;
  public static final @NonNull SQWRLResultValueType<SQWRLDataPropertyResultValue> DATA_PROPERTY;
  public static final @NonNull SQWRLResultValueType<SQWRLDataPropertyExpressionResultValue> DATA_PROPERTY_EXPRESSION;
  public static final @NonNull SQWRLResultValueType<SQWRLAnnotationPropertyResultValue> ANNOTATION_PROPERTY;
  public static final @NonNull SQWRLResultValueType<SQWRLDatatypeResultValue> DATATYPE;
  public static final @NonNull SQWRLResultValueType<SQWRLDataRangeResultValue> DATA_RANGE;
  public static final @NonNull SQWRLResultValueType<SQWRLLiteralResultValue> LITERAL;

  public static final @NonNull List<SQWRLResultValueType<?>> VALUES;

  private SQWRLResultValueType() {}

  static {
    CLASS = new SQWRLResultValueType<>();
    CLASS_EXPRESSION = new SQWRLResultValueType<>();
    INDIVIDUAL = new SQWRLResultValueType<>();
    NAMED_INDIVIDUAL = new SQWRLResultValueType<>();
    OBJECT_PROPERTY = new SQWRLResultValueType<>();
    OBJECT_PROPERTY_EXPRESSION = new SQWRLResultValueType<>();
    DATA_PROPERTY = new SQWRLResultValueType<>();
    DATA_PROPERTY_EXPRESSION = new SQWRLResultValueType<>();
    ANNOTATION_PROPERTY = new SQWRLResultValueType<>();
    DATATYPE = new SQWRLResultValueType<>();
    DATA_RANGE = new SQWRLResultValueType<>();
    LITERAL = new SQWRLResultValueType<>();
    VALUES = Collections.unmodifiableList(Arrays.asList(
      new SQWRLResultValueType<?>[] { CLASS, CLASS_EXPRESSION, NAMED_INDIVIDUAL, INDIVIDUAL, OBJECT_PROPERTY,
        OBJECT_PROPERTY_EXPRESSION, DATA_PROPERTY, DATA_PROPERTY_EXPRESSION, ANNOTATION_PROPERTY, DATATYPE, DATA_RANGE,
        LITERAL }));
  }
}
