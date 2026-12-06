package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProfileItemShowcaseSelector {

    boolean hasPinnedItems();

    <R extends @Nullable Object> Connection<R> items(Paging paging, Function<GitHubPinnableItemSelector, R> selection);
}
