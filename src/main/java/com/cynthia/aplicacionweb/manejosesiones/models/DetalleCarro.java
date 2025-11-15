package com.cynthia.aplicacionweb.manejosesiones.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DetalleCarro {
    private static final double IVA_RATE = 0.15; // 15% IVA
    private List<ItemCarro> items;
    
    public DetalleCarro() { 
        this.items = new ArrayList<>(); 
    }
    
    // Implementamos un método para agregar un producto al carro
    public void addItemCarro (ItemCarro itemCarro){
        if(items.contains(itemCarro)){
            Optional<ItemCarro> optionalItemCarro=items.stream()
                    .filter(i -> i.equals(itemCarro))
                    .findAny();
            if(optionalItemCarro.isPresent()){
                ItemCarro i = optionalItemCarro.get();
                i.setCantidad (i.getCantidad()+1);
            }
        }else{
            this.items.add(itemCarro);
        }
    }
    
    // Método para remover un producto del carro
    public void removeItemCarro(ItemCarro itemCarro) {
        Optional<ItemCarro> optionalItemCarro = items.stream()
                .filter(i -> i.equals(itemCarro))
                .findAny();
        if(optionalItemCarro.isPresent()) {
            ItemCarro i = optionalItemCarro.get();
            if(i.getCantidad() > 1) {
                i.setCantidad(i.getCantidad() - 1);
            } else {
                items.remove(i);
            }
        }
    }
    
    // Método para remover completamente un producto del carro
    public void removeCompleteItem(ItemCarro itemCarro) {
        items.removeIf(i -> i.equals(itemCarro));
    }
    
    public List<ItemCarro> getItem() { 
        return items; 
    }
    
    // Subtotal sin IVA
    public double getSubtotal() { 
        return items.stream().mapToDouble(ItemCarro::getSubtotal).sum(); 
    }
    
    // Cálculo del IVA
    public double getIva() {
        return getSubtotal() * IVA_RATE;
    }
    
    // Total con IVA incluido
    public double getTotal() { 
        return getSubtotal() + getIva(); 
    }
    
    // Tasa de IVA
    public double getIvaRate() {
        return IVA_RATE;
    }
}

