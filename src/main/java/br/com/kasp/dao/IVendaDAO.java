
package main.java.br.com.kasp.dao;

import main.java.br.com.kasp.dao.generic.IGenericDAO;
import main.java.br.com.kasp.domain.Venda;
import main.java.br.com.kasp.exceptions.TipoChaveNaoEncontradaException;

public interface IVendaDAO extends IGenericDAO<Venda, String> {

	public void finalizarVenda(Venda venda) throws TipoChaveNaoEncontradaException;
}
