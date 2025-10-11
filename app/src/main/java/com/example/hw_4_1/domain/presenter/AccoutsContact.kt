package com.example.hw_4_1.domain.presenter

import com.example.hw_4_1.data.model.Account

interface AccoutsContact {
    interface View{
    fun showList(list: List <Account>)
    fun showError()
}
    interface Presenter {
        fun loadList()

    }
}
