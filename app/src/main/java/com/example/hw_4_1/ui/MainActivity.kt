package com.example.hw_4_1.ui

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.hw_4_1.R
import com.example.hw_4_1.data.model.Account
import com.example.hw_4_1.data.model.accounts
import com.example.hw_4_1.databinding.ActivityMainBinding
import com.example.hw_4_1.domain.presenter.AccountsPresenter
import com.example.hw_4_1.domain.presenter.AccoutsContact
import com.example.hw_4_1.ui.adapter.AccountsAdapter


class MainActivity : AppCompatActivity(),AccoutsContact.View  {


    private   lateinit var binding:ActivityMainBinding
    private lateinit var adapter: AccountsAdapter
    private val presenter=AccountsPresenter(this)



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        initAdapter()

        }
    private fun initAdapter() {
        presenter.loadList()

        binding.recuclerViev.layoutManager= LinearLayoutManager(this)
        binding.recuclerViev.adapter = adapter

    }

    override fun showList(list: List<Account>) {
        adapter=AccountsAdapter(list)

    }

    override fun showError() {
        Toast.makeText(this,"Ошибка",Toast.LENGTH_SHORT).show()

    }


    }
