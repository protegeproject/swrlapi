package org.swrlapi.exceptions;

import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.checker.nullness.qual.NonNull;

public class TargetSWRLRuleEngineNotImplementedFeatureException extends TargetSWRLRuleEngineException
{
  private static final long serialVersionUID = 1L;

  public TargetSWRLRuleEngineNotImplementedFeatureException(@NonNull String message)
  {
    super(message);
  }

  public TargetSWRLRuleEngineNotImplementedFeatureException(@NonNull String message, @Nullable Throwable cause)
  {
    super(message, cause);
  }
}
