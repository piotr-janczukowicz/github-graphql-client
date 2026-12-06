package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseRepositoryInfoSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"isPrivate\":true" + "," + "\"name\":\"x\""
            + "," + "\"nameWithOwner\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubEnterpriseRepositoryInfoSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.isPrivate());
        values.add(selector.name());
        values.add(selector.nameWithOwner());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubEnterpriseRepositoryInfoSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubEnterpriseRepositoryInfoSelectorImpl::new,
                GitHubEnterpriseRepositoryInfoSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", "x");
    }
}
