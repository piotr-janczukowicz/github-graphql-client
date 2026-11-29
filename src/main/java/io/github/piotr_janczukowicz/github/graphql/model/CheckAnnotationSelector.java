package io.github.piotr_janczukowicz.github.graphql.model;

import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface CheckAnnotationSelector {

    @Nullable CheckAnnotationLevel annotationLevel();

    String blobUrl();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    @Nullable BigInteger fullDatabaseId();

    <R> R location(Function<CheckAnnotationSpanSelector, R> selection);

    String message();

    String path();

    @Nullable String rawDetails();

    @Nullable String title();
}
