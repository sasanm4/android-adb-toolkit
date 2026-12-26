package com.sasanm.geekhelp

/** Shared support content for Geek Help screens. Pure Kotlin, unit-testable. */
object SupportContent {

    val checklist: List<String> = listOf(
        "Using the official app/website (typed by me, not a DM or search-ad link)",
        "Network matches on both sides (ERC-20 vs BEP-20 vs TRC-20)",
        "Address pasted and first/last characters compared",
        "Token is supported by the receiver on that network",
        "Small test transaction sent and arrived first",
        "Amount and fees reviewed; nobody is rushing me",
        "No seed phrase, password, or code shared with anyone"
    )

    val templates: Map<String, Pair<String, String>> = linkedMapOf(
        "safety" to ("Safety opener" to "Hi, I can help in writing. Safety first: never share your seed phrase, private key, password, or one-time codes with anyone — including me."),
        "intake" to ("Intake questions" to "Please send: wallet/exchange, coin + network, transaction hash, date/amount, exact error, and what you tried. No passwords or codes."),
        "missing" to ("Transaction not arriving" to "Let us verify before sending more: hash confirmed? Address exact? Receiver supports that network/token? Send the hash and we will check together."),
        "wrongNetwork" to ("Wrong network sent" to "Please do not send more funds to fix it. Document hash, amount, source/destination networks and timestamps; recovery depends on who controls the receiving address."),
        "scam" to ("Suspicious message" to "Pause: urgency + DM support + a link is the classic scam pattern. Do not click or connect a wallet. Use only the official app/site you type yourself."),
        "closeout" to ("Close-out summary" to "Summary of steps, result, and prevention tip. Keep this thread to re-read every step.")
    )

    /** Format-only sanity check; never proof an address is correct. */
    fun checkAddressFormat(value: String): String {
        val v = value.trim()
        return when {
            v.isEmpty() -> "Paste an address or hash first."
            Regex("^0x[a-fA-F0-9]{40}$").matches(v) -> "Looks like an EVM address. Still verify network and first/last characters."
            Regex("^0x[a-fA-F0-9]{64}$").matches(v) -> "Looks like an EVM transaction hash."
            Regex("^T[1-9A-HJ-NP-Za-km-z]{33}$").matches(v) -> "Looks like a TRON address."
            Regex("^[a-fA-F0-9]{64}$").matches(v) -> "Looks like a 64-character hex hash."
            else -> "Format not recognized. Double-check characters; do not send funds based on this check."
        }
    }

    fun containsSecret(text: String): Boolean {
        val words = text.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        return Regex("seed phrase|private key|mnemonic", RegexOption.IGNORE_CASE).containsMatchIn(text) ||
            (words.size >= 12 && words.all { it.matches(Regex("[a-z]+")) })
    }
}
