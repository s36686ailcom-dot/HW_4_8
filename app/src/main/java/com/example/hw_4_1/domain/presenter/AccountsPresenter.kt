package com.example.hw_4_1.domain.presenter

import com.example.hw_4_1.data.model.Account
import com.example.hw_4_1.data.model.accounts

 class AccountsPresenter(private val view:AccoutsContact.View):AccoutsContact.Presenter
{
    override fun loadList() {
        view.showList(accounts)
    }
}