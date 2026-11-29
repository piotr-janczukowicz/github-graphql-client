package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;

public interface SuggestedReviewerActorSelector {

    boolean isAuthor();

    boolean isCommenter();

    <R> R reviewer(Function<ActorSelector, R> selection);
}
