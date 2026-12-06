package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBlameRangeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"age\":1" + "," + "\"commit\":{\"abbreviatedOid\": \"x\"}" + ","
            + "\"endingLine\":1" + "," + "\"startingLine\":1" + "}";

    private static List<Object> readWithArguments(final GitHubBlameRangeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.age());
        values.add(selector.commit(GitHubCommitSelector::abbreviatedOid));
        values.add(selector.endingLine());
        values.add(selector.startingLine());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubBlameRangeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubBlameRangeSelectorImpl::new, GitHubBlameRangeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", 1, 1);
    }
}
