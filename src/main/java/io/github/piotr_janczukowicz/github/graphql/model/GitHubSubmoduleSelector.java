package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubSubmoduleSelector {

    @Nullable String branch();

    String gitUrl();

    String name();

    String nameRaw();

    String path();

    String pathRaw();

    @Nullable String subprojectCommitOid();
}
