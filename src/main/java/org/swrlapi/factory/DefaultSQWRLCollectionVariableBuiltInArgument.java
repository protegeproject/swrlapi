package org.swrlapi.factory;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.dataflow.qual.Deterministic;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.semanticweb.owlapi.model.IRI;
import org.swrlapi.builtins.arguments.SQWRLCollectionVariableBuiltInArgument;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentType;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitor;
import org.swrlapi.builtins.arguments.SWRLBuiltInArgumentVisitorEx;
import org.swrlapi.exceptions.SWRLBuiltInException;

import java.util.Objects;

class DefaultSQWRLCollectionVariableBuiltInArgument extends DefaultSWRLVariableBuiltInArgument
  implements SQWRLCollectionVariableBuiltInArgument
{
  private static final long serialVersionUID = 1L;

  private final @NonNull String queryName, collectionName, collectionGroupID;

  public DefaultSQWRLCollectionVariableBuiltInArgument(@NonNull IRI variableIRI, @NonNull String queryName,
    @NonNull String collectionName, @NonNull String collectionGroupID)
  {
    super(variableIRI);
    this.queryName = queryName;
    this.collectionName = collectionName;
    this.collectionGroupID = collectionGroupID;
  }

  @Override public @NonNull SWRLBuiltInArgumentType<?> getSWRLBuiltInArgumentType()
  {
    return SWRLBuiltInArgumentType.COLLECTION_VARIABLE;
  }

  @Override public String getGroupID()
  {
    return this.collectionGroupID;
  }

  @Override public @NonNull String getQueryName()
  {
    return this.queryName;
  }

  @Override public @NonNull String getCollectionName()
  {
    return this.collectionName;
  }

  @Override public @NonNull SQWRLCollectionVariableBuiltInArgument asCollectionVariable() throws SWRLBuiltInException
  {
    return this;
  }

  @Override public @NonNull <@NonNull T> T accept(@NonNull SWRLBuiltInArgumentVisitorEx<@NonNull T> visitor)
  {
    return visitor.visit(this);
  }

  @Override public void accept(@NonNull SWRLBuiltInArgumentVisitor visitor)
  {
    visitor.visit(this);
  }

  @SideEffectFree @Deterministic @Override public boolean equals(@Nullable Object o)
  {
    if (this == o)
      return true;
    if (o == null || getClass() != o.getClass())
      return false;
    if (!super.equals(o))
      return false;

    DefaultSQWRLCollectionVariableBuiltInArgument that = (DefaultSQWRLCollectionVariableBuiltInArgument)o;

    if (!Objects.equals(queryName, that.queryName))
      return false;
    if (!Objects.equals(collectionName, that.collectionName))
      return false;
    return Objects.equals(collectionGroupID, that.collectionGroupID);

  }

  @SideEffectFree @Deterministic @Override public int hashCode()
  {
    int result = super.hashCode();
    result = 31 * result + (queryName != null ? queryName.hashCode() : 0);
    result = 31 * result + (collectionName != null ? collectionName.hashCode() : 0);
    result = 31 * result + (collectionGroupID != null ? collectionGroupID.hashCode() : 0);
    return result;
  }

  @Override protected int compareValue(DefaultSWRLBuiltInArgument other)
  {
    int difference = super.compareValue(other);
    if (difference != 0)
      return difference;
    DefaultSQWRLCollectionVariableBuiltInArgument collection = (DefaultSQWRLCollectionVariableBuiltInArgument)other;
    difference = this.queryName.compareTo(collection.queryName);
    if (difference != 0)
      return difference;
    difference = this.collectionName.compareTo(collection.collectionName);
    return difference != 0 ? difference : this.collectionGroupID.compareTo(collection.collectionGroupID);
  }
}
