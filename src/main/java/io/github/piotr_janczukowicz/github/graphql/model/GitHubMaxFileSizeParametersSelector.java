package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface GitHubMaxFileSizeParametersSelector {

    List<String> ignoredFilePaths();

    int maxFileSize();
}
