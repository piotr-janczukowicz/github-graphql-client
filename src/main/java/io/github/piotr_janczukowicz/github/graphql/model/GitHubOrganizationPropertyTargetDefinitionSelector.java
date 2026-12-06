package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface GitHubOrganizationPropertyTargetDefinitionSelector {

    String name();

    List<String> propertyValues();
}
