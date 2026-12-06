package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface GitHubRefNameConditionTargetSelector {

    List<String> exclude();

    List<String> include();
}
