package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record TeamMembersFilter(
        @Nullable TeamMembershipType membership,
        @Nullable TeamMemberOrder orderBy,
        @Nullable String query,
        @Nullable TeamMemberRole role) {}
