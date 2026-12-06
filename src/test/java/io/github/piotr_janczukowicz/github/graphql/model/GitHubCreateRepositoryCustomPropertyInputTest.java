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
class GitHubCreateRepositoryCustomPropertyInputTest {

    private static GitHubCreateRepositoryCustomPropertyInputBuilder valid() {
        return GitHubCreateRepositoryCustomPropertyInputBuilder.builder(
                ModelCatalogFixtures.createRepositoryCustomPropertyInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("propertyName", valid().propertyName(null)),
                Arguments.of("sourceId", valid().sourceId(null)),
                Arguments.of("valueType", valid().valueType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateRepositoryCustomPropertyInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateRepositoryCustomPropertyInput input =
                GitHubCreateRepositoryCustomPropertyInputBuilder.builder()
                        .propertyName("x")
                        .sourceId("x")
                        .valueType(GitHubCustomPropertyValueType.MULTI_SELECT)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("propertyName", "x"), entry("sourceId", "x"), entry("valueType", "MULTI_SELECT"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateRepositoryCustomPropertyInput input =
                GitHubCreateRepositoryCustomPropertyInputBuilder.builder()
                        .allowedValues(List.of("x"))
                        .clientMutationId("x")
                        .defaultValue("x")
                        .description("x")
                        .propertyName("x")
                        .regex("x")
                        .requireExplicitValues(true)
                        .required(true)
                        .sourceId("x")
                        .valueType(GitHubCustomPropertyValueType.MULTI_SELECT)
                        .valuesEditableBy(GitHubRepositoryCustomPropertyValuesEditableBy.ORG_ACTORS)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("allowedValues", List.of("x")),
                        entry("clientMutationId", "x"),
                        entry("defaultValue", "x"),
                        entry("description", "x"),
                        entry("propertyName", "x"),
                        entry("regex", "x"),
                        entry("requireExplicitValues", true),
                        entry("required", true),
                        entry("sourceId", "x"),
                        entry("valueType", "MULTI_SELECT"),
                        entry("valuesEditableBy", "ORG_ACTORS"));
    }
}
