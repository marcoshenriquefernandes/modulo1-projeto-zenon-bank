CREATE table TRANSACTIONS (
  prk_transactions		  	BIGINT PRIMARY KEY AUTO_INCREMENT,
  num_step			      	INTEGER NOT NULL,
  ind_type			      	ENUM('CASH_IN', 'CASH_OUT', 'DEBIT', 'PAYMENT', 'TRANSFER') NOT NULL,
  vle_amount				DECIMAL(15,2) NOT NULL,
  nom_origin				VARCHAR(250) NOT NULL,
  old_balance_orig    		DECIMAL(15,2) NOT NULL,
  new_balance_orig			DECIMAL(15,2) NOT NULL,
  nom_recipient				VARCHAR(250) NOT NULL,
  old_balance_recip    		DECIMAL(15,2) NOT NULL,
  new_balance_recip			DECIMAL(15,2) NOT NULL,
  ind_fraud					INTEGER NOT NULL,
  ind_flagged_fraud			INTEGER NOT NULL
) COMMENT = 'Tabela para armazenar relatório de transacoes financeiras';