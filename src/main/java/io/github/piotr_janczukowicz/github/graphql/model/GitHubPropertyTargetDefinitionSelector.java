package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitHubPropertyTargetDefinitionSelector {

    String name();

    List<String> propertyValues();

    @Nullable String source();
}
