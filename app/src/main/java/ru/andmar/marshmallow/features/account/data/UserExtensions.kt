package ru.andmar.marshmallow.features.account.data

import ru.andmar.marshmallow.core.data.model.UserItem
import ru.andmar.marshmallow.features.account.domain.model.UserDetails


fun UserItem.toUserDetails(): UserDetails = UserDetails(
    uid = uid,
    name = name,
    email = email
)

fun UserDetails.toUserItem(): UserItem = UserItem(
    uid = uid,
    name = name,
    email = email
)