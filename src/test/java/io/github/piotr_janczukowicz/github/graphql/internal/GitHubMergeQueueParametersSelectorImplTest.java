package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueGroupingStrategy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueMergeMethod;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMergeQueueParametersSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"checkResponseTimeoutMinutes\":1" + "," + "\"groupingStrategy\":\"ALLGREEN\"" + ","
                    + "\"maxEntriesToBuild\":1" + "," + "\"maxEntriesToMerge\":1" + "," + "\"mergeMethod\":\"MERGE\""
                    + "," + "\"minEntriesToMerge\":1" + "," + "\"minEntriesToMergeWaitMinutes\":1" + "}";

    private static List<Object> readWithArguments(final GitHubMergeQueueParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checkResponseTimeoutMinutes());
        values.add(selector.groupingStrategy());
        values.add(selector.maxEntriesToBuild());
        values.add(selector.maxEntriesToMerge());
        values.add(selector.mergeMethod());
        values.add(selector.minEntriesToMerge());
        values.add(selector.minEntriesToMergeWaitMinutes());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubMergeQueueParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubMergeQueueParametersSelectorImpl::new,
                GitHubMergeQueueParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1, GitHubMergeQueueGroupingStrategy.ALLGREEN, 1, 1, GitHubMergeQueueMergeMethod.MERGE, 1, 1);
    }
}
