package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertySourceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValueType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertyValuesEditableBy;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryCustomPropertySelectorImpl implements GitHubRepositoryCustomPropertySelector {

    private final Cursor cursor;

    GitHubRepositoryCustomPropertySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> allowedValues() {
        return cursor.scalarList("allowedValues", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubCustomPropertyValue defaultValue() {
        return cursor.scalar(
                "defaultValue",
                LeafType.ofValueUnion(GitHubCustomPropertyValue.class, GitHubCustomPropertyValue.of("")));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String propertyName() {
        return cursor.requiredScalar("propertyName", LeafType.STRING);
    }

    @Override
    public @Nullable String regex() {
        return cursor.scalar("regex", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean requireExplicitValues() {
        return cursor.scalar("requireExplicitValues", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean required() {
        return cursor.scalar("required", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R source(final Function<GitHubCustomPropertySourceSelector, R> selection) {
        return cursor.requiredObject(
                "source", child -> selection.apply(new GitHubCustomPropertySourceSelectorImpl(child)));
    }

    @Override
    public GitHubCustomPropertyValueType valueType() {
        return cursor.requiredScalar(
                "valueType",
                LeafType.ofEnum(GitHubCustomPropertyValueType::of, GitHubCustomPropertyValueType.MULTI_SELECT));
    }

    @Override
    public GitHubRepositoryCustomPropertyValuesEditableBy valuesEditableBy() {
        return cursor.requiredScalar(
                "valuesEditableBy",
                LeafType.ofEnum(
                        GitHubRepositoryCustomPropertyValuesEditableBy::of,
                        GitHubRepositoryCustomPropertyValuesEditableBy.ORG_ACTORS));
    }
}
