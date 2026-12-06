package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubRepositoryCustomPropertyValueSelector {

    String propertyName();

    GitHubCustomPropertyValue value();
}
