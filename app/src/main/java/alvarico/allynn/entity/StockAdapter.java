package alvarico.allynn.entity;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import alvarico.allynn.R;
import alvarico.allynn.listener.OnEditClickListener;

public class StockAdapter extends RecyclerView.Adapter<StockAdapter.StockViewHolder> {

    private final List<StockItem> items;
    private final OnEditClickListener editClickListener;

    public StockAdapter(List<StockItem> items, OnEditClickListener editClickListener) {
        this.items = items;
        this.editClickListener = editClickListener;
    }

    @NonNull
    @Override
    public StockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.item_stock, parent, false);
        StockViewHolder viewHolder = new StockViewHolder(itemView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull StockViewHolder holder, int position) {
        final StockItem item = items.get(position);

        holder.itemName.setText(item.getName());
        holder.itemStatus.setText(item.getStatus());

        holder.editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                System.out.println("StockAdapter -> edit.onCLick: Clicked");
                editClickListener.onEditClick(item);
//                Toast.makeText(view.getContext(), "Edit tapped: " + item.getName(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class StockViewHolder extends RecyclerView.ViewHolder {
        public TextView itemName;
        public TextView itemStatus;
        public Button editButton;

        public StockViewHolder(View itemView){
            super(itemView);

            itemName = itemView.findViewById(R.id.txtItemStockName);
            itemStatus = itemView.findViewById(R.id.txtItemStockStatus);
            editButton = itemView.findViewById(R.id.btnEditStock);

        }

    }

}
