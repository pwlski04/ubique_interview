package com.example.ubique_interview.data

import android.util.Log

class DecryptionService {
    fun decrypt(encrypted: String?): String {
        if (encrypted == null){
            Log.d("Decryption result", "Unknown station")
            return "Unknown station"
        }


        val result = parse(encrypted)
        Log.d("Decryption result", result)
        return result.capitalize()
    }
}

fun parse(string: String): String {
    val result = StringBuilder()

    var inBrackets = false
    var segLength = 0
    var consecutiveCounter = 0
    var prev: Char? = null
    var first: Char? = null
    var last: Char? = null

    fun pos(c: Char): Int? = when (c) {
        in 'a'..'z' -> c - 'a'
        in 'A'..'Z' -> c - 'A'
        else -> null
    }

    fun isConsecutive(prevC: Char, currC: Char): Boolean {
        val p = pos(prevC) ?: return false
        val q = pos(currC) ?: return false
        return (p + 1) % 26 == q
    }

    fun endSegment() {
        if (consecutiveCounter >= 4) {
            if (inBrackets) last?.let { result.append(it) }
            else first?.let { result.append(it) }
        }
        segLength = 0; consecutiveCounter = 0; prev = null; first = null; last = null
    }

    for (curr in string) {
        when (curr) {
            '[' -> { endSegment(); inBrackets = true }
            ']' -> { endSegment(); inBrackets = false }
            else -> {
                if (first == null) first = curr
                last = curr
                segLength = if (prev != null && isConsecutive(prev!!, curr)) segLength + 1 else 1
                if (segLength > consecutiveCounter) consecutiveCounter = segLength
                prev = curr
            }
        }
    }
    endSegment()

    return result.toString()
}

/*
Zürich: ZtUVwtax[btUVwü][skynoPqr]xfrajna[rGHIji]cJKLmgi[iomiolj]dcfep[kZabCh]

Üetliberg: ÜhijKrb[hctUVWe]tsTuVqt[bmfqRStl][xjqbCdEi][wyeKlMNb]eUvWxeg[pkqrStr]gStUvrf

Limmatquai: [vkfywtkw]LPqrsp[wkLMNi]mUvWxgve[hdrStum][nfQRSta][vwxyzt][eFGHiq]uDEFgsvy[lPQrsa]iwXyZx

 outside bracket => first
 inside bracket => last
 */