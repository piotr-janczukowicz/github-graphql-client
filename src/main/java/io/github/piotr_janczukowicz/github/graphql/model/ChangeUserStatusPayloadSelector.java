package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ChangeUserStatusPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R status(Function<UserStatusSelector, R> selection);
}
