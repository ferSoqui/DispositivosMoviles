package com.example.moviles.listas

import com.example.moviles.R

class ProductViewModel {
    fun getProducts (): List<ProductModel>{
        var productList = mutableListOf<ProductModel>()
        productList.add(ProductModel(nombre = "Amuseables Sports Tennis Ball", precio = "€30.00", imagen = R.drawable.cake))
        productList.add(ProductModel(nombre = "Amuseables Sports", precio = "€30.00", imagen = R.drawable.cake))
        productList.add(ProductModel(nombre = "Amuseables Sports Tennis ", precio = "€30.00", imagen = R.drawable.cake))
        productList.add(ProductModel(nombre = "Amuseables Sports Tennis ", precio = "€30.00", imagen = R.drawable.cake))
        productList.add(ProductModel(nombre = "Amuseables Sports Tennis ", precio = "€30.00", imagen = R.drawable.cake))
        productList.add(ProductModel(nombre = "Amuseables Sports Tennis Ball", precio = "€30.00", imagen = R.drawable.cake))
       return productList

    }
}