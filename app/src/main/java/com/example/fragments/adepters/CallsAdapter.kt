import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView

import androidx.recyclerview.widget.RecyclerView

import com.example.fragments.R

class CallsAdapter(
    private val calls: List<CallModel>
) : RecyclerView.Adapter<CallsAdapter.CallViewHolder>() {

    class CallViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profile: ImageView = itemView.findViewById(R.id.profileImage)
        val name: TextView = itemView.findViewById(R.id.userName)
        val time: TextView = itemView.findViewById(R.id.callInfo)
        val icon: ImageView = itemView.findViewById(R.id.callTypeIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CallViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.call_item, parent, false)
        return CallViewHolder(view)
    }

    override fun onBindViewHolder(holder: CallViewHolder, position: Int) {
        val call = calls[position]
        holder.name.text = call.name
        holder.time.text = call.time
        holder.profile.setImageResource(call.image)
        holder.icon.setImageResource(call.callIcon)
    }

    override fun getItemCount(): Int = calls.size
}
