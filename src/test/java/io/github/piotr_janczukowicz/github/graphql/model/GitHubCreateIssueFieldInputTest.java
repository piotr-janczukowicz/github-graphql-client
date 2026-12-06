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
class GitHubCreateIssueFieldInputTest {

    private static GitHubCreateIssueFieldInputBuilder valid() {
        return GitHubCreateIssueFieldInputBuilder.builder(ModelCatalogFixtures.createIssueFieldInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("dataType", valid().dataType(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("ownerId", valid().ownerId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateIssueFieldInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateIssueFieldInput input = GitHubCreateIssueFieldInputBuilder.builder()
                .dataType(GitHubIssueFieldDataType.DATE)
                .name("x")
                .ownerId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("dataType", "DATE"), entry("name", "x"), entry("ownerId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateIssueFieldInput input = GitHubCreateIssueFieldInputBuilder.builder()
                .clientMutationId("x")
                .dataType(GitHubIssueFieldDataType.DATE)
                .description("x")
                .name("x")
                .options(List.of(GitHubIssueFieldSingleSelectOptionInputBuilder.builder()
                        .color(GitHubIssueFieldSingleSelectOptionColor.BLUE)
                        .name("x")
                        .priority(1)
                        .build()))
                .ownerId("x")
                .visibility(GitHubIssueFieldVisibility.ALL)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("dataType", "DATE"),
                        entry("description", "x"),
                        entry("name", "x"),
                        entry(
                                "options",
                                List.of(Map.ofEntries(
                                        entry("color", "BLUE"), entry("name", "x"), entry("priority", 1)))),
                        entry("ownerId", "x"),
                        entry("visibility", "ALL"));
    }
}
