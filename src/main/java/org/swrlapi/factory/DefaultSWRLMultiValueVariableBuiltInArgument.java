package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLObject;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentType;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitor;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitorEx;
import org.swrlapi.builtins.arguments.SWRLMultiValueVariableBuiltInArgument;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * A class used to bind multiple arguments to a built-in argument
 */
class DefaultSWRLMultiValueVariableBuiltInArgument extends DefaultSWRLVariableBuiltInArgument
  implements SWRLMultiValueVariableBuiltInArgument
{
  private static final long serialVersionUID = 1L;

  private @NonNull List<@NonNull SWRLBuiltInArgument> arguments;

  public DefaultSWRLMultiValueVariableBuiltInArgument(@NonNull IRI variableIRI)
  {
    super(variableIRI);
    this.arguments = new ArrayList<>();
  }

  public DefaultSWRLMultiValueVariableBuiltInArgument(@NonNull IRI variableIRI,
    @NonNull List<@NonNull SWRLBuiltInArgument> arguments)
  {
    super(variableIRI);
    this.arguments = arguments;
  }

  @Override public @NonNull SWRLBuiltInArgumentType<?> getSWRLBuiltInArgumentType()
  {
    return SWRLBuiltInArgumentType.MULTI_VALUE_VARIABLE;
  }

  @Override public @NonNull SWRLMultiValueVariableBuiltInArgument asMultiValueVariable()
  {
    return this;
  }

  @Override public void addArgument(@NonNull SWRLBuiltInArgument argument)
  {
    this.arguments.add(argument);
  }

  @Override public void setArguments(@NonNull List<@NonNull SWRLBuiltInArgument> arguments)
  {
    this.arguments = arguments;
  }

  @Override public @NonNull List<@NonNull SWRLBuiltInArgument> getArguments()
  {
    return this.arguments;
  }

  @Override public int getNumberOfArguments()
  {
    return this.arguments.size();
  }

  @Override public boolean hasArguments()
  {
    return this.arguments.size() != 0;
  }

  @Override public boolean hasNoArguments()
  {
    return this.arguments.size() == 0;
  }

  @Override public @NonNull <@NonNull T> T accept(@NonNull SWRLBuiltInArgumentVisitorEx<@NonNull T> visitor)
  {
    return visitor.visit(this);
  }

  @Override public void accept(@NonNull SWRLBuiltInArgumentVisitor visitor)
  {
    visitor.visit(this);
  }

  @Override public boolean equals(@Nullable Object o)
  {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    if (!super.equals(o))
      return false;

    DefaultSWRLMultiValueVariableBuiltInArgument that = (DefaultSWRLMultiValueVariableBuiltInArgument)o;

    return Objects.equals(arguments, that.arguments);

  }

  @Override public int hashCode()
  {
    int result = super.hashCode();
    result = 31 * result + (arguments != null ? arguments.hashCode() : 0);
    return result;
  }

  @Override protected int compareValue(DefaultSWRLBuiltInArgument other)
  {
    int difference = super.compareValue(other);
    if (difference != 0)
      return difference;
    List<SWRLBuiltInArgument> otherArguments = ((DefaultSWRLMultiValueVariableBuiltInArgument)other).arguments;
    for (int i = 0; i < Math.min(this.arguments.size(), otherArguments.size()); i++) {
      difference = this.arguments.get(i).compareTo(otherArguments.get(i));
      if (difference != 0)
        return difference;
    }
    return Integer.compare(this.arguments.size(), otherArguments.size());
  }

  @Override protected Collection<? extends OWLObject> getSignatureObjects()
  {
    List<OWLObject> objects = new ArrayList<>(super.getSignatureObjects());
    objects.addAll(this.arguments);
    return objects;
  }
}
