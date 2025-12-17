
package com.sipriano.supervendas.dao;

import com.sipriano.supervendas.dao.generic.GenericJpaDAO;
import com.sipriano.supervendas.domain.ProdutoJpa;

public class ProdutoJpaDAO extends GenericJpaDAO<ProdutoJpa, Long> implements IProdutoJpaDAO {

	public ProdutoJpaDAO() {
		super(ProdutoJpa.class);
	}

}
