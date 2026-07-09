package academy.droid.firebase.documents

import academy.droid.firebase.documents.model.document.FieldValue
import academy.droid.firebase.documents.model.documents.CompositeFilter
import academy.droid.firebase.documents.model.documents.CompositeFilterGroup
import academy.droid.firebase.documents.model.documents.DocumentsQuery
import academy.droid.firebase.documents.model.documents.Filter
import academy.droid.firebase.documents.model.documents.From
import academy.droid.firebase.documents.model.documents.Query
import academy.droid.firebase.documents.model.documents.Select
import academy.droid.firebase.documents.model.documents.SelectField
import academy.droid.firebase.documents.model.documents.WhereComposite

fun buildDocumentsQuery(owner: String): Query {
    return Query(
        structuredQuery = DocumentsQuery(
            from = arrayOf(From(collectionId = "entries")),
            select = Select(
                fields = arrayOf(
                    SelectField(fieldPath = "text"),
                    SelectField(fieldPath = "owner"),
                    SelectField(fieldPath = "createdAt"),
                    SelectField(fieldPath = "status"),
                )
            ),
            where =
            WhereComposite(
                compositeFilter = CompositeFilterGroup(
                    filters = listOf(
                        CompositeFilter(
                            fieldFilter = Filter(
                                field = SelectField(fieldPath = "owner"),
                                op = "EQUAL",
                                value =
                                FieldValue(
                                    stringValue = owner
                                )
                            )
                        )
                    ),
                    op = "AND"
                )
            )
        )
    )
}