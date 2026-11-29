package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface DismissalRestrictionSelector {

    List<String> allowedActors();

    boolean enabled();
}
