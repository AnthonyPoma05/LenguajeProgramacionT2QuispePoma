package com.jpa.interfaces;

import java.util.List;

import com.jpa.modelo.tbl_productoT2;

public interface IEProducto {
	void registrarProducto(tbl_productoT2 tblproducto);
	void actualizarProducto (tbl_productoT2 tblproducto);
	void eliminarProducto (tbl_productoT2 tblproducto);
	List <tbl_productoT2> listadoProducto();
	tbl_productoT2 buscarProducto (tbl_productoT2 tblproducto);
}
