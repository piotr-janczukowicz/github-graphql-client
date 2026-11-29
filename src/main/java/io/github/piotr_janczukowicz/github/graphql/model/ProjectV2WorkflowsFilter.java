package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ProjectV2WorkflowsFilter(@Nullable ProjectV2WorkflowOrder orderBy) {}
