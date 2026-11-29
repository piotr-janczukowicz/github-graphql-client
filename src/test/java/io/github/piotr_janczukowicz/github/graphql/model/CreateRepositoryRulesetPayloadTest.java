package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class CreateRepositoryRulesetPayloadTest {

    private static CreateRepositoryRulesetPayloadBuilder valid() {
        return CreateRepositoryRulesetPayloadBuilder.builder(ModelCatalogFixtures.createRepositoryRulesetPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("conditions", valid().conditions(null)),
                Arguments.of("enforcement", valid().enforcement(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("sourceId", valid().sourceId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final CreateRepositoryRulesetPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CreateRepositoryRulesetPayload input = CreateRepositoryRulesetPayloadBuilder.builder()
                .conditions(RepositoryRuleConditionsInputBuilder.builder().build())
                .enforcement(RuleEnforcement.ACTIVE)
                .name("x")
                .sourceId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("conditions", Map.ofEntries()),
                        entry("enforcement", "ACTIVE"),
                        entry("name", "x"),
                        entry("sourceId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CreateRepositoryRulesetPayload input = CreateRepositoryRulesetPayloadBuilder.builder()
                .bypassActors(List.of(RepositoryRulesetBypassActorInputBuilder.builder()
                        .bypassMode(RepositoryRulesetBypassActorBypassMode.ALWAYS)
                        .build()))
                .clientMutationId("x")
                .conditions(RepositoryRuleConditionsInputBuilder.builder().build())
                .enforcement(RuleEnforcement.ACTIVE)
                .name("x")
                .rules(List.of(RepositoryRuleInputBuilder.builder()
                        .type(RepositoryRuleType.AUTHORIZATION)
                        .build()))
                .sourceId("x")
                .target(RepositoryRulesetTarget.BRANCH)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("bypassActors", List.of(Map.ofEntries(entry("bypassMode", "ALWAYS")))),
                        entry("clientMutationId", "x"),
                        entry("conditions", Map.ofEntries()),
                        entry("enforcement", "ACTIVE"),
                        entry("name", "x"),
                        entry("rules", List.of(Map.ofEntries(entry("type", "AUTHORIZATION")))),
                        entry("sourceId", "x"),
                        entry("target", "BRANCH"));
    }
}
