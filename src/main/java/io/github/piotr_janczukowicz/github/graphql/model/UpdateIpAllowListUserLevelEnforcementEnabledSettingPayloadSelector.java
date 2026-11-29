package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UpdateIpAllowListUserLevelEnforcementEnabledSettingPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R owner(Function<IpAllowListOwnerSelector, R> selection);
}
