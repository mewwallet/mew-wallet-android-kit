package com.myetherwallet.mewwalletkit.eip.eip712.data

import com.myetherwallet.mewwalletkit.core.extension.keccak256

/**
 * Created by BArtWell on 05.08.2021.
 */

/** [encodedType] is the description of the type together with all the structs it refers to. */
class Struct712(
    override val typeName: String,
    parameters: List<Parameter712>,
    private val encodedType: String,
) : Type712(parameters) {

    private val typeHash by lazy { encodedType.toByteArray(charset = Charsets.UTF_8).keccak256() }

    fun hashStruct() = (typeHash + encodeParameters()).keccak256()

    override fun toString(): String {
        return "{" +
                "\"typeName\":$typeName," +
                "\"parameters\":[\n" +
                "   " + parameters.joinToString(",\n    ") + "" +
                "]" +
                "}"
    }
}
