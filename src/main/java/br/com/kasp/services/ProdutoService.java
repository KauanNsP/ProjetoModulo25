
package main.java.br.com.kasp.services;

import main.java.br.com.kasp.dao.IProdutoDAO;
import main.java.br.com.kasp.domain.Produto;
import main.java.br.com.kasp.services.generic.GenericService;

public class ProdutoService extends GenericService<Produto, String> implements IProdutoService {

	public ProdutoService(IProdutoDAO dao) {
		super(dao);
	}

}
