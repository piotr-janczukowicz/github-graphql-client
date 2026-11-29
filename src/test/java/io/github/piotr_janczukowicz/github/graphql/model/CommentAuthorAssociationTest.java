package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class CommentAuthorAssociationTest extends AbstractOpenStringEnumTest<CommentAuthorAssociation> {

    CommentAuthorAssociationTest() {
        super(
                CommentAuthorAssociation.class,
                CommentAuthorAssociation::of,
                CommentAuthorAssociation::value,
                "unknown-value",
                CommentAuthorAssociation.UNRECOGNIZED);
    }
}
