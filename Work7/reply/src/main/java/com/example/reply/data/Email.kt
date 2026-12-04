package com.example.reply.data

import androidx.annotation.StringRes

data class Email(
    val id: Long,
    val sender: Account,
    val recipients: List<Account> = emptyList(),
    @param:StringRes val subject: Int = -1,
    @param:StringRes val body: Int = -1,
    var mailbox: MailboxType = MailboxType.Inbox,
    var createdAt: Int = -1
)
