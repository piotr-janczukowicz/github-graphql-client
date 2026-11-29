package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface CreateMigrationSourcePayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R migrationSource(Function<MigrationSourceSelector, R> selection);
}
