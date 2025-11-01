package ucsal.edu.br.hello.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ucsal.edu.br.hello.R;
import ucsal.edu.br.hello.model.Contact;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private final List<Contact> contacts;

    public interface OnItemClickListener {
        void onItemClick(Contact contact, int position);
    }

    private OnItemClickListener onItemClickListener;

    public ContactAdapter(List<Contact> contacts) {
        this.contacts = contacts;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.contact_card, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contacts.get(position);
        holder.bind(contact);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int currentPosition = holder.getBindingAdapterPosition();
                if(currentPosition != RecyclerView.NO_POSITION){
                    contacts.remove(currentPosition);
                    notifyItemRemoved(currentPosition);
                    notifyItemRangeChanged(currentPosition, contacts.size());
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }

    // ===================== VIEW HOLDER =====================
    public class ContactViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvName;
        private final TextView tvEmail;
        private final TextView tvPhone;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName  = itemView.findViewById(R.id.tv_name);
            tvEmail = itemView.findViewById(R.id.tv_email);
            tvPhone = itemView.findViewById(R.id.tv_phone);

        }

        public void bind(Contact contact) {
            tvName.setText(contact.getName());
            tvEmail.setText(contact.getEmail());
            tvPhone.setText(contact.getPhoneNumber());
        }
    }
}
