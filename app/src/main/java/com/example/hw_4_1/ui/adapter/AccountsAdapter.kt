package com.example.hw_4_1.ui.adapter


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.hw_4_1.data.model.Account
import com.example.hw_4_1.databinding.ItemaccountBinding

class AccountsAdapter(
    private val list: List <Account>
):RecyclerView.Adapter<AccountsAdapter.AccountVievHolder> () {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AccountsAdapter.AccountVievHolder {
        return AccountVievHolder(ItemaccountBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: AccountsAdapter.AccountVievHolder, position: Int) {
        return holder.bind(list [position])
    }

    override fun getItemCount()= list.size



    inner class AccountVievHolder(private val binding:ItemaccountBinding):RecyclerView.ViewHolder(binding.root){
        fun bind(account: Account){
            with(binding){
                balance.text=account.balance.toString()
                tvName.text= account.name
            }
        }
        }


}