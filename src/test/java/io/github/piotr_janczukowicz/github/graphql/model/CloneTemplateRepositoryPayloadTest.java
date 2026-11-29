package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class CloneTemplateRepositoryPayloadTest {

    private static CloneTemplateRepositoryPayloadBuilder valid() {
        return CloneTemplateRepositoryPayloadBuilder.builder(ModelCatalogFixtures.cloneTemplateRepositoryPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("ownerId", valid().ownerId(null)),
                Arguments.of("repositoryId", valid().repositoryId(null)),
                Arguments.of("visibility", valid().visibility(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final CloneTemplateRepositoryPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CloneTemplateRepositoryPayload input = CloneTemplateRepositoryPayloadBuilder.builder()
                .name("x")
                .ownerId("x")
                .repositoryId("x")
                .visibility(RepositoryVisibility.INTERNAL)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry("ownerId", "x"),
                        entry("repositoryId", "x"),
                        entry("visibility", "INTERNAL"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CloneTemplateRepositoryPayload input = CloneTemplateRepositoryPayloadBuilder.builder()
                .clientMutationId("x")
                .description("x")
                .includeAllBranches(true)
                .name("x")
                .ownerId("x")
                .repositoryId("x")
                .visibility(RepositoryVisibility.INTERNAL)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("description", "x"),
                        entry("includeAllBranches", true),
                        entry("name", "x"),
                        entry("ownerId", "x"),
                        entry("repositoryId", "x"),
                        entry("visibility", "INTERNAL"));
    }
}
