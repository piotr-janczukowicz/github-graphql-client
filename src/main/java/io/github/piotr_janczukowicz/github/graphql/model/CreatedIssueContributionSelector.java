package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;

public interface CreatedIssueContributionSelector {

    boolean isRestricted();

    <R> R issue(Function<IssueSelector, R> selection);

    Instant occurredAt();

    String resourcePath();

    String url();

    <R> R user(Function<UserSelector, R> selection);
}
