package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface GitHubFilePathRestrictionParametersSelector {

    List<String> ignoredFilePaths();

    List<String> restrictedFilePaths();
}
