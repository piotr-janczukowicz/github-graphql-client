package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCodeScanningParametersSelector {

    <R extends @Nullable Object> List<R> codeScanningTools(Function<GitHubCodeScanningToolSelector, R> selection);
}
