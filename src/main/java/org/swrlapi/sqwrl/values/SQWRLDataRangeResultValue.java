package org.swrlapi.sqwrl.values;

import org.checkerframework.checker.nullness.qual.NonNull;

/**
 * Represents an OWL data range result value provided by a {@link org.swrlapi.sqwrl.SQWRLResult}
 *
 * @see org.swrlapi.sqwrl.SQWRLResult
 * @see org.semanticweb.owlapi.model.OWLDataRange
 */
public interface SQWRLDataRangeResultValue extends SQWRLResultValue
{
  @NonNull String getRendering();
}
