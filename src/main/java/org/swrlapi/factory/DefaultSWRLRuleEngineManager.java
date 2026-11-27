package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.swrlapi.bridge.TargetSWRLRuleEngineCreator;
import org.swrlapi.core.SWRLRuleEngineManager;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

class DefaultSWRLRuleEngineManager implements SWRLRuleEngineManager
{
  private final @NonNull Map<@NonNull String, @NonNull TargetSWRLRuleEngineCreator> registeredSWRLRuleEngines;

  public DefaultSWRLRuleEngineManager()
  {
    this.registeredSWRLRuleEngines = new HashMap<>();
  }

  @Override public void registerRuleEngine(@NonNull TargetSWRLRuleEngineCreator ruleEngineCreator)
  {
    String ruleEngineName = ruleEngineCreator.getRuleEngineName();

    if (this.registeredSWRLRuleEngines.containsKey(ruleEngineName)) {
      this.registeredSWRLRuleEngines.remove(ruleEngineName);
    }
    this.registeredSWRLRuleEngines.put(ruleEngineName, ruleEngineCreator);
  }

  @Override public boolean isRuleEngineRegistered(@NonNull String ruleEngineName)
  {
    return this.registeredSWRLRuleEngines.containsKey(ruleEngineName);
  }

  @Override public boolean hasRegisteredRuleEngines()
  {
    return !this.registeredSWRLRuleEngines.isEmpty();
  }

  @Override public Optional<@NonNull String> getAnyRegisteredRuleEngineName()
  {
    if (hasRegisteredRuleEngines())
      return Optional.of(this.registeredSWRLRuleEngines.keySet().iterator().next());
    else
      return Optional.<@NonNull String>empty();
  }

  @Override public Optional<@NonNull TargetSWRLRuleEngineCreator> getRegisteredRuleEngineCreator(
    @NonNull String ruleEngineName)
  {
    if (this.registeredSWRLRuleEngines.containsKey(ruleEngineName))
      return Optional.of(this.registeredSWRLRuleEngines.get(ruleEngineName));
    else
      return Optional.<@NonNull TargetSWRLRuleEngineCreator>empty();
  }

  // Map.keySet is the existing live view and cannot accept new keys through add.
  @SuppressWarnings("keyfor:return")
  @Override public @NonNull Set<@NonNull String> getRegisteredRuleEngineNames()
  {
    return this.registeredSWRLRuleEngines.keySet();
  }

  @Override public void unregisterSWRLRuleEngine(@NonNull String ruleEngineName)
  {
    if (this.registeredSWRLRuleEngines.containsKey(ruleEngineName))
      this.registeredSWRLRuleEngines.remove(ruleEngineName);
  }
}
