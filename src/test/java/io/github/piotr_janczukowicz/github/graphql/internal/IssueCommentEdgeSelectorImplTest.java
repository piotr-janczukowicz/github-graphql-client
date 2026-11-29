package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.CommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.IssueCommentSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class IssueCommentEdgeSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"cursor\":\"x\"" + "," + "\"node\":{\"authorAssociation\": \"COLLABORATOR\"}" + "}";

    private static List<Object> readWithArguments(final IssueCommentEdgeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cursor());
        values.add(selector.node(IssueCommentSelector::authorAssociation));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final IssueCommentEdgeSelectorImpl selector = SelectorReads.mapped(
                RESPONSE, IssueCommentEdgeSelectorImpl::new, IssueCommentEdgeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", CommentAuthorAssociation.COLLABORATOR);
    }
}
