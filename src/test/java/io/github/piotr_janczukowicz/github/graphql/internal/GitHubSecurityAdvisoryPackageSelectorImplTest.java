package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecurityAdvisoryPackageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ecosystem\":\"ACTIONS\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubSecurityAdvisoryPackageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ecosystem());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSecurityAdvisoryPackageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSecurityAdvisoryPackageSelectorImpl::new,
                GitHubSecurityAdvisoryPackageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitHubSecurityAdvisoryEcosystem.ACTIONS, "x");
    }
}
