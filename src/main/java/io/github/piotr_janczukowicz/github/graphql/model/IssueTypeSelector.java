package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface IssueTypeSelector {

    IssueTypeColor color();

    @Nullable String description();

    String id();

    boolean isEnabled();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    boolean isPrivate();

    <R> Page<R> issues(
            String repositoryId, Paging paging, IssueTypeIssuesFilter arguments, Function<IssueSelector, R> selection);

    <R> Page<R> issues(String repositoryId, Paging paging, Function<IssueSelector, R> selection);

    String name();

    <R> List<R> pinnedFields(Function<IssueFieldsSelector, R> selection);
}
