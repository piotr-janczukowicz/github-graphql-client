package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentityAttributeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserEmailMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubExternalIdentitySamlAttributesSelectorImplTest {

    private static final String RESPONSE = "{" + "\"attributes\":[{\"metadata\": \"x\"}]" + ","
            + "\"emails\":[{\"primary\": true}]" + "," + "\"familyName\":\"x\"" + "," + "\"givenName\":\"x\"" + ","
            + "\"groups\":[\"x\"]" + "," + "\"nameId\":\"x\"" + "," + "\"username\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubExternalIdentitySamlAttributesSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.attributes(GitHubExternalIdentityAttributeSelector::metadata));
        values.add(selector.emails(GitHubUserEmailMetadataSelector::primary));
        values.add(selector.familyName());
        values.add(selector.givenName());
        values.add(selector.groups());
        values.add(selector.nameId());
        values.add(selector.username());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubExternalIdentitySamlAttributesSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubExternalIdentitySamlAttributesSelectorImpl::new,
                GitHubExternalIdentitySamlAttributesSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of(true), "x", "x", List.of("x"), "x", "x");
    }
}
