package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubContentWarningSelector {

    String category();

    @Nullable String customSubCategory();

    @Nullable String subCategory();

    @Nullable String subTitle();

    String title();

    String type();
}
