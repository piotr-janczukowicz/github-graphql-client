package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValueUnknown;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

@UnitTest
class GitHubValueScalarTest {

    private static Stream<Arguments> branches() {
        return Stream.of(
                Arguments.of(
                        GitHubCustomPropertyValue.Text.class,
                        LeafType.ofValueUnion(GitHubCustomPropertyValue.class, GitHubCustomPropertyValue.of("")),
                        "\"text\""),
                Arguments.of(
                        GitHubCustomPropertyValue.Texts.class,
                        LeafType.ofValueUnion(GitHubCustomPropertyValue.class, GitHubCustomPropertyValue.of("")),
                        "[\"a\", \"b\"]"),
                Arguments.of(
                        GitHubCustomPropertyValueUnknown.class,
                        LeafType.ofValueUnion(GitHubCustomPropertyValue.class, GitHubCustomPropertyValue.of("")),
                        "{\"unrecognized_field\": \"unrecognized\"}"));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("branches")
    void read_shouldGiveTheBranchThatWritesTheSameJson_whenItTakesTheValue(
            final Class<?> branch, final LeafType<?> type, final String json) {
        final JsonMapper mapper = JsonMapper.builder().build();
        final JsonNode tree = mapper.readTree(json);

        final Object value = type.read(tree);
        final JsonNode written = mapper.readTree(mapper.writeValueAsString(value));

        assertSoftly(softly -> {
            softly.assertThat(value).isInstanceOf(branch);
            softly.assertThat(written).isEqualTo(tree);
        });
    }
}
