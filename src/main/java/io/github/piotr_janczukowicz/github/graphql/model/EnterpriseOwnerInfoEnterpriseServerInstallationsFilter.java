package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record EnterpriseOwnerInfoEnterpriseServerInstallationsFilter(
        @Nullable Boolean connectedOnly, @Nullable EnterpriseServerInstallationOrder orderBy) {}
