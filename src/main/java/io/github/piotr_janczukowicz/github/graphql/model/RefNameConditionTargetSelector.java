package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface RefNameConditionTargetSelector {

    List<String> exclude();

    List<String> include();
}
