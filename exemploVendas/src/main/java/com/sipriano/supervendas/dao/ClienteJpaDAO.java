
package com.sipriano.supervendas.dao;

import com.sipriano.supervendas.dao.generic.GenericJpaDAO;
import com.sipriano.supervendas.domain.ClienteJpa;

public class ClienteJpaDAO extends GenericJpaDAO<ClienteJpa, Long> implements IClienteJpaDAO {

	public ClienteJpaDAO() {
		super(ClienteJpa.class);
	}

}
