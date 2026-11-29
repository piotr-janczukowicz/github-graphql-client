package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;

public interface RepositoryTopicSelector {

    String id();

    String resourcePath();

    <R> R topic(Function<TopicSelector, R> selection);

    String url();
}
