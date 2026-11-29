package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.github.graphql.CustomPropertyValue;

public interface RepositoryCustomPropertyValueSelector {

    String propertyName();

    CustomPropertyValue value();
}
