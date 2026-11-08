
package com.example.dymsystem;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    public interface OnEditClickListener {
        void onEditClick(CartItem item);
    }

    private final Context context;
    private final List<CartItem> items;
    private final Runnable onCartChanged;
    private final OnEditClickListener onEditClick;

    public CartAdapter(
            Context context,
            List<CartItem> items,
            Runnable onCartChanged,
            OnEditClickListener onEditClick
    ) {
        this.context = context;
        this.items = items;
        this.onCartChanged = onCartChanged;
        this.onEditClick = onEditClick;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_cart, parent, false);

        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull CartViewHolder holder,
            int position
    ) {
        CartItem cartItem = items.get(position);

        holder.textProductName.setText(cartItem.getName());

        holder.textProductPrice.setText(
                String.format("%.0f грн / шт.", cartItem.getPrice())
        );

        holder.textQuantity.setText(
                String.valueOf(cartItem.getQuantity())
        );

        updateItemTotal(holder, cartItem);

        // Уменьшить количество
        holder.buttonMinus.setOnClickListener(v -> {
            int currentPosition = holder.getBindingAdapterPosition();

            if (currentPosition == RecyclerView.NO_POSITION) {
                return;
            }

            CartItem item = items.get(currentPosition);

            if (item.getQuantity() > 1) {
                item.setQuantity(item.getQuantity() - 1);

                notifyItemChanged(currentPosition);
                onCartChanged.run();
            }
        });

        // Увеличить количество
        holder.buttonPlus.setOnClickListener(v -> {
            int currentPosition = holder.getBindingAdapterPosition();

            if (currentPosition == RecyclerView.NO_POSITION) {
                return;
            }

            CartItem item = items.get(currentPosition);

            item.setQuantity(item.getQuantity() + 1);

            notifyItemChanged(currentPosition);
            onCartChanged.run();
        });

        // Редактировать товар
        holder.buttonEdit.setOnClickListener(v -> {
            int currentPosition = holder.getBindingAdapterPosition();

            if (currentPosition == RecyclerView.NO_POSITION) {
                return;
            }

            onEditClick.onEditClick(items.get(currentPosition));
        });

        // Удалить позицию
        holder.buttonRemove.setOnClickListener(v -> {
            int currentPosition = holder.getBindingAdapterPosition();

            if (currentPosition == RecyclerView.NO_POSITION) {
                return;
            }

            CartItem item = items.get(currentPosition);

            new AlertDialog.Builder(context)
                    .setTitle("Удалить товар?")
                    .setMessage(item.getName())
                    .setNegativeButton("Отмена", null)
                    .setPositiveButton("Удалить", (dialog, which) -> {

                        int positionToRemove =
                                holder.getBindingAdapterPosition();

                        if (positionToRemove == RecyclerView.NO_POSITION) {
                            return;
                        }

                        items.remove(positionToRemove);

                        notifyItemRemoved(positionToRemove);
                        onCartChanged.run();
                    })
                    .show();
        });
    }

    private void updateItemTotal(
            CartViewHolder holder,
            CartItem cartItem
    ) {
        holder.textItemTotal.setText(
                String.format("%.0f грн", cartItem.getTotal())
        );
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class CartViewHolder extends RecyclerView.ViewHolder {

        TextView textProductName;
        TextView textProductPrice;
        TextView textQuantity;
        TextView textItemTotal;

        Button buttonMinus;
        Button buttonPlus;

        ImageButton buttonEdit;
        ImageButton buttonRemove;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);

            textProductName =
                    itemView.findViewById(R.id.textCartProductName);

            textProductPrice =
                    itemView.findViewById(R.id.textCartProductPrice);

            textQuantity =
                    itemView.findViewById(R.id.textCartQuantity);

            textItemTotal =
                    itemView.findViewById(R.id.textCartItemTotal);

            buttonMinus =
                    itemView.findViewById(R.id.buttonCartMinus);

            buttonPlus =
                    itemView.findViewById(R.id.buttonCartPlus);

            buttonEdit =
                    itemView.findViewById(R.id.buttonEditCartItem);

            buttonRemove =
                    itemView.findViewById(R.id.buttonRemoveCartItem);
        }
    }
}
