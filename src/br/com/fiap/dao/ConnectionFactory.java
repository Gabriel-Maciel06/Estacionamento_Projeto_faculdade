package br.com.fiap.dao;

import java.sql.Connection;

public class ConnectionFactory {
    public static Connection abirConexa0(){
        Connection con = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            String url = "jbdc:oraclhe:thin:@oracle.fiap.com.br:1521:ORCL";
            final String USER = ""
        }
    }
}
