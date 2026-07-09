package academy.droid.firebase.documents.model.documents

import academy.droid.firebase.documents.model.document.FieldValue
import kotlinx.serialization.Serializable

@Serializable
data class Query(
    val structuredQuery: DocumentsQuery
)

@Serializable
data class DocumentsQuery(
    val from: Array<From>,
    val select: Select,
    val where: WhereComposite
)

@Serializable
data class From(
    val collectionId: String
)

@Serializable
data class Select(
    val fields: Array<SelectField>
)

@Serializable
data class SelectField(
    val fieldPath: String
)

@Serializable
data class WhereComposite(
    val compositeFilter: CompositeFilterGroup
)

@Serializable
data class CompositeFilterGroup(
    val filters: List<CompositeFilter>,
    val op: String
)

@Serializable
data class CompositeFilter(
    val fieldFilter: Filter
)

@Serializable
data class Filter(
    val field: SelectField,
    val op: String,
    val value: FieldValue
)