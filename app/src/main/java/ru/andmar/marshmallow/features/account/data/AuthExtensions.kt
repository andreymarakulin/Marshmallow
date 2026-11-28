package ru.andmar.marshmallow.features.account.domain.model

import ru.andmar.marshmallow.core.data.model.AuthItem

fun AuthItem.toAuthDetails(): AuthDetails = AuthDetails(
    email = email,
    password = password
)

fun AuthDetails.toAuthItem(): AuthItem = AuthItem(
    email = email,
    password = password
)