package com.myetherwallet.mewwalletkit.eip.eip712

import com.myetherwallet.mewwalletkit.core.extension.toHexString
import org.junit.Assert.assertEquals
import org.junit.Test

/** The expected hashes were calculated apart from this code by the text of EIP-712, except for the one given in it. */
class Eip712HashTest {

    @Test
    fun `the example of the standard`() = assertHash(
        "be609aee343fb3c4b28e1df9e632fca64fcfaede20f02e86244efddf30957bd2",
        """{"types":{"EIP712Domain":[{"name":"name","type":"string"},{"name":"version","type":"string"},{"name":"chainId","type":"uint256"},{"name":"verifyingContract","type":"address"}],"Person":[{"name":"name","type":"string"},{"name":"wallet","type":"address"}],"Mail":[{"name":"from","type":"Person"},{"name":"to","type":"Person"},{"name":"contents","type":"string"}]},"primaryType":"Mail","domain":{"name":"Ether Mail","version":"1","chainId":1,"verifyingContract":"0xCcCCccccCCCCcCCCCCCcCcCccCcCCCcCcccccccC"},"message":{"from":{"name":"Cow","wallet":"0xCD2a3d9F938E13CD947Ec05AbC7FE734Df8DD826"},"to":{"name":"Bob","wallet":"0xbBbBBBBbbBBBbbbBbbBbbbbBBbBbbbbBbBbbBBbB"},"contents":"Hello, Bob!"}}""",
    )

    @Test
    fun `structs used only as items of an array belong to the type, as in a permit for several tokens`() = assertHash(
        "7e37e03567c65d64e780f4ab30ca172a69fe6cea47f2e7029e7c64aaf4fdff19",
        """{"types":{"EIP712Domain":[{"name":"name","type":"string"},{"name":"chainId","type":"uint256"},{"name":"verifyingContract","type":"address"}],"PermitBatch":[{"name":"details","type":"PermitDetails[]"},{"name":"spender","type":"address"},{"name":"sigDeadline","type":"uint256"}],"PermitDetails":[{"name":"token","type":"address"},{"name":"amount","type":"uint160"},{"name":"expiration","type":"uint48"},{"name":"nonce","type":"uint48"}]},"primaryType":"PermitBatch","domain":{"name":"Permit2","chainId":1,"verifyingContract":"0x000000000022d473030f116ddee9f6b43ac78ba3"},"message":{"details":[{"token":"0xa0b86991c6218b36c1d19d4a2e9eb0ce3606eb48","amount":"1461501637330902918203684832716283019655932542975","expiration":"1800000000","nonce":"0"},{"token":"0xdac17f958d2ee523a2206206994597c13d831ec7","amount":"1000000","expiration":"1800000000","nonce":"3"}],"spender":"0x3535353535353535353535353535353535353535","sigDeadline":"1800000000"}}""",
    )

    @Test
    fun `items of an empty array belong to the type too`() = assertHash(
        "88f0659618c592212aac27d5369a6aeacd07046dfa1cee62939f4834cc89bf90",
        """{"types":{"EIP712Domain":[{"name":"name","type":"string"},{"name":"chainId","type":"uint256"},{"name":"verifyingContract","type":"address"}],"PermitBatch":[{"name":"details","type":"PermitDetails[]"},{"name":"spender","type":"address"},{"name":"sigDeadline","type":"uint256"}],"PermitDetails":[{"name":"token","type":"address"},{"name":"amount","type":"uint160"},{"name":"expiration","type":"uint48"},{"name":"nonce","type":"uint48"}]},"primaryType":"PermitBatch","domain":{"name":"Permit2","chainId":1,"verifyingContract":"0x000000000022d473030f116ddee9f6b43ac78ba3"},"message":{"details":[],"spender":"0x3535353535353535353535353535353535353535","sigDeadline":"1800000000"}}""",
    )

    @Test
    fun `a type that refers to itself and to structs of its items`() = assertHash(
        "b1f6d6d2045188b4f7a87697f1a17e57aeefb950ae8aaaf8269ab1f3969a3951",
        """{"types":{"EIP712Domain":[{"name":"name","type":"string"},{"name":"chainId","type":"uint256"},{"name":"verifyingContract","type":"address"}],"Tree":[{"name":"label","type":"string"},{"name":"children","type":"Tree[]"},{"name":"owners","type":"Owner[]"}],"Owner":[{"name":"wallet","type":"address"},{"name":"tags","type":"Asset[]"}],"Asset":[{"name":"id","type":"uint256"}]},"primaryType":"Tree","domain":{"name":"Permit2","chainId":1,"verifyingContract":"0x000000000022d473030f116ddee9f6b43ac78ba3"},"message":{"label":"root","children":[{"label":"leaf","children":[],"owners":[]}],"owners":[{"wallet":"0x3535353535353535353535353535353535353535","tags":[{"id":"1"},{"id":"2"}]}]}}""",
    )

    @Test
    fun `several fields with the same item type`() = assertHash(
        "117c35fbcba52208269826c0cbbdf40a41101565ab141157983188e188d42f6d",
        """{"types":{"EIP712Domain":[{"type":"string","name":"name"},{"type":"string","name":"version"},{"type":"uint256","name":"chainId"},{"type":"address","name":"verifyingContract"}],"Part":[{"name":"account","type":"address"},{"name":"value","type":"uint96"}],"Mint721":[{"name":"tokenId","type":"uint256"},{"name":"tokenURI","type":"string"},{"name":"creators","type":"Part[]"},{"name":"royalties","type":"Part[]"}]},"domain":{"name":"Mint721","version":"1","chainId":3,"verifyingContract":"0xB0EA149212Eb707a1E5FC1D2d3fD318a8d94cf05"},"primaryType":"Mint721","message":{"tokenId":"16931694090904938262317193072096647983503975066464051000845489401260150882311","uri":"/ipfs/QmWLsBu6nS4ovaHbGAXprD1qEssJu4r5taQfB74sCG51tp","creators":[{"account":"0x256eFfCeA2ab308D31e318728D2615545171d85B","value":"10000"}],"royalties":[],"tokenURI":"/ipfs/QmWLsBu6nS4ovaHbGAXprD1qEssJu4r5taQfB74sCG51tp"}}""",
    )

    private fun assertHash(expected: String, json: String) = assertEquals(expected, Eip712Utils.getHash(json).toHexString())
}
