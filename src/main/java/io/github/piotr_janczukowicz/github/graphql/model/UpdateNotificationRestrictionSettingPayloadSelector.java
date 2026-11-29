package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UpdateNotificationRestrictionSettingPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R owner(Function<VerifiableDomainOwnerSelector, R> selection);
}
