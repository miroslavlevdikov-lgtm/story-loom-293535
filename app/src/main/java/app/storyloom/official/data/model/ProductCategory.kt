package app.storyloom.official.data.model

import androidx.annotation.StringRes
import app.storyloom.official.R

enum class ProductCategory(@field:StringRes val titleRes: Int) {
    FICTION(R.string.fttzk_category_fiction),
    CHILDRENS(R.string.fttzk_category_childrens),
    NON_FICTION(R.string.fttzk_category_non_fiction),
    EDUCATIONAL(R.string.fttzk_category_educational),
}
