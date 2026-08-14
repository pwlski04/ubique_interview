package com.example.ubique_interview.data

class DecryptionService {
    fun decrypt(encrypted: String?): String {
        if (encrypted == null) return "Unknown station"


        return encrypted
    }
}

/*
Zürich: ZtUVwtax[btUVwü][skynoPqr]xfrajna[rGHIji]cJKLmgi[iomiolj]dcfep[kZabCh]



Üetliberg: ÜhijKrb[hctUVWe]tsTuVqt[bmfqRStl][xjqbCdEi][wyeKlMNb]eUvWxeg[pkqrStr]gStUvrf

Limmatquai: [vkfywtkw]LPqrsp[wkLMNi]mUvWxgve[hdrStum][nfQRSta][vwxyzt][eFGHiq]uDEFgsvy[lPQrsa]iwXyZx
 */