/*
 * Copyright 2022 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.reply.data.local

import com.example.reply.R
import com.example.reply.data.Email
import com.example.reply.data.EmailAttachment
import com.example.reply.data.MailboxType

/**
 * A static data store of [Email]s.
 */

object LocalEmailsDataProvider {

    private val care_manager_threads = listOf(
        Email(
            id = 8L,
            sender = LocalAccountsDataProvider.getContactAccountByUid(5L),
            recipients = listOf(LocalAccountsDataProvider.getDefaultUserAccount()),
            subject = "入居者A　さまの定期検診のご案内",
            body = """
                    ご家族様
                    
                    いつもお世話になっております。
                    さて、ご入居されておりますA様の定期健康診断を、
                    下記の日程で実施させていただくことになりました。
                    
                    【 日時 】
                     2025年 11月 15日（土）
                     午前 9:30 ～ 11:30
                    
                    【 場所 】
                     施設内 1階 多目的ホール
                    
                     当日は、A様のご体調に配慮しながら進めてまいりますので、ご安心ください。
                     ご不明な点がございましたら、お気軽に担当スタッフまでご連絡いただけますと幸いです。
                    
                     どうぞよろしくお願いいたします。
            """.trimIndent(),
            mailbox = MailboxType.TRASH,
            createdAt = "3 hours ago",
        ),
    )

    val allEmails = listOf(
        Email(
            id = 0L,
            sender = LocalAccountsDataProvider.getContactAccountByUid(9L),
            recipients = listOf(LocalAccountsDataProvider.getDefaultUserAccount()),
            subject = "お知らせ",
            body = """
                入居者A さんは"リビング"にいます。
            """.trimIndent(),
            createdAt = "10 mins ago",
        ),
        Email(
            2L,
            LocalAccountsDataProvider.getContactAccountByUid(5L),
            listOf(LocalAccountsDataProvider.getDefaultUserAccount()),
            "定期面談のご案内",
            body = "本文を確認する".trimIndent(),
            createdAt = "30 hour ago",
            threads = care_manager_threads,
        ),
        Email(
            id = 3L,
            sender = LocalAccountsDataProvider.getContactAccountByUid(9L),
            recipients = listOf(LocalAccountsDataProvider.getDefaultUserAccount()),
            subject = "お知らせ",
            body = """
                入居者A さんが帰宅しました。
            """.trimIndent(),
            createdAt = "1 hour ago",
            isStarred = true,
        ),
        Email(
            id = 4L,
            sender = LocalAccountsDataProvider.getContactAccountByUid(9L),
            recipients = listOf(LocalAccountsDataProvider.getDefaultUserAccount()),
            subject = "お知らせ",
            body = """
                入居者A さんが外出しました。
            """.trimIndent(),
            createdAt = "2 hours ago",
            isStarred = true,
        ),
        Email(
            id = 5L,
            sender = LocalAccountsDataProvider.getContactAccountByUid(9L),
            recipients = listOf(LocalAccountsDataProvider.getDefaultUserAccount()),
            subject = "お知らせ",
            body = """
                入居者A さんは"リビング"にいます。
            """.trimIndent(),
            createdAt = "3 hours ago",
        ),
    )

    /**
     * Get an [Email] with the given [id].
     */
    fun get(id: Long): Email? {
        return allEmails.firstOrNull { it.id == id }
    }

    /**
     * Create a new, blank [Email].
     */
    fun create(): Email {
        return Email(
            System.nanoTime(), // Unique ID generation.
            LocalAccountsDataProvider.getDefaultUserAccount(),
            createdAt = "Just now",
            subject = "Monthly hosting party",
            body = "I would like to invite everyone to our monthly event hosting party",
        )
    }

    /**
     * Create a new [Email] that is a reply to the email with the given [replyToId].
     */
    fun createReplyTo(replyToId: Long): Email {
        val replyTo = get(replyToId) ?: return create()
        return Email(
            id = System.nanoTime(),
            sender = replyTo.recipients.firstOrNull()
                ?: LocalAccountsDataProvider.getDefaultUserAccount(),
            recipients = listOf(replyTo.sender) + replyTo.recipients,
            subject = replyTo.subject,
            isStarred = replyTo.isStarred,
            isImportant = replyTo.isImportant,
            createdAt = "Just now",
            body = "Responding to the above conversation.",
        )
    }

    /**
     * Get a list of [EmailFolder]s by which [Email]s can be categorized.
     */
    fun getAllFolders() = listOf(
        "Receipts",
        "Pine Elementary",
        "Taxes",
        "Vacation",
        "Mortgage",
        "Grocery coupons",
    )
}
