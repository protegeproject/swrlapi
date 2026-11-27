package org.swrlapi.sqwrl.values;

import org.checkerframework.checker.nullness.qual.NonNull;

/**
 * Represents an OWL expression result value provided by a {@link org.swrlapi.sqwrl.SQWRLResult}.
 *
 * @see org.swrlapi.sqwrl.SQWRLResult
 */
public interface SQWRLExpressionResultValue extends SQWRLResultValue, Comparable<SQWRLExpressionResultValue>
{
  @NonNull String getRendering();
}