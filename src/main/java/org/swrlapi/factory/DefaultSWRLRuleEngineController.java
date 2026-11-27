package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.swrlapi.ui.controller.SWRLRuleEngineController;
import org.swrlapi.ui.model.SWRLRuleEngineModel;

public class DefaultSWRLRuleEngineController implements SWRLRuleEngineController
{
  // private final SWRLAPIApplicationView applicationView;
  private final @NonNull SWRLRuleEngineModel ruleEngineModel;

  public DefaultSWRLRuleEngineController(@NonNull SWRLRuleEngineModel ruleEngineModel)
  {
    this.ruleEngineModel = ruleEngineModel;
  }

  // public SWRLAPIApplicationView getApplicationView()
  // {
  // return applicationView;
  // }

  /**
   * @return The application model associated with the controller
   */
  @Override public
  @NonNull SWRLRuleEngineModel getSWRLRuleEngineModel()
  {
    return this.ruleEngineModel;
  }
}
