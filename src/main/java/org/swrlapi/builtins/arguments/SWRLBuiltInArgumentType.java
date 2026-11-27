package org.swrlapi.builtins.arguments;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SWRLBuiltInArgumentType<E extends SWRLBuiltInArgument>
{
  public static final @NonNull SWRLBuiltInArgumentType<SWRLVariableBuiltInArgument> VARIABLE;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLMultiValueVariableBuiltInArgument> MULTI_VALUE_VARIABLE;
  public static final @NonNull SWRLBuiltInArgumentType<SQWRLCollectionVariableBuiltInArgument> COLLECTION_VARIABLE;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLLiteralBuiltInArgument> LITERAL;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLClassBuiltInArgument> CLASS;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLClassExpressionBuiltInArgument> CLASS_EXPRESSION;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLNamedIndividualBuiltInArgument> NAMED_INDIVIDUAL;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLObjectPropertyBuiltInArgument> OBJECT_PROPERTY;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLObjectPropertyExpressionBuiltInArgument> OBJECT_PROPERTY_EXPRESSION;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLDataPropertyBuiltInArgument> DATA_PROPERTY;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLDataPropertyExpressionBuiltInArgument> DATA_PROPERTY_EXPRESSION;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLAnnotationPropertyBuiltInArgument> ANNOTATION_PROPERTY;
  public static final @NonNull SWRLBuiltInArgumentType<SWRLDatatypeBuiltInArgument> DATATYPE;

  public static final @NonNull List<SWRLBuiltInArgumentType<?>> VALUES;

  private SWRLBuiltInArgumentType() {}

  static {
    VARIABLE = new SWRLBuiltInArgumentType<>();
    MULTI_VALUE_VARIABLE = new SWRLBuiltInArgumentType<>();
    COLLECTION_VARIABLE = new SWRLBuiltInArgumentType<>();
    LITERAL = new SWRLBuiltInArgumentType<>();
    CLASS = new SWRLBuiltInArgumentType<>();
    CLASS_EXPRESSION = new SWRLBuiltInArgumentType<>();
    NAMED_INDIVIDUAL = new SWRLBuiltInArgumentType<>();
    OBJECT_PROPERTY = new SWRLBuiltInArgumentType<>();
    OBJECT_PROPERTY_EXPRESSION = new SWRLBuiltInArgumentType<>();
    DATA_PROPERTY = new SWRLBuiltInArgumentType<>();
    DATA_PROPERTY_EXPRESSION = new SWRLBuiltInArgumentType<>();
    ANNOTATION_PROPERTY = new SWRLBuiltInArgumentType<>();
    DATATYPE = new SWRLBuiltInArgumentType<>();
    VALUES = Collections.unmodifiableList(Arrays.asList(
      new SWRLBuiltInArgumentType<?>[] { VARIABLE, MULTI_VALUE_VARIABLE, COLLECTION_VARIABLE, LITERAL, CLASS,
        CLASS_EXPRESSION, NAMED_INDIVIDUAL, OBJECT_PROPERTY, OBJECT_PROPERTY_EXPRESSION, DATA_PROPERTY,
        DATA_PROPERTY_EXPRESSION, ANNOTATION_PROPERTY, DATATYPE }));
  }
}
