package id.ac.uniska.pbo2.sirental.dao.jdbc;

/** Exception runtime agar lapisan controller dapat menampilkan pesan yang ramah. */
public class DaoJdbcException extends RuntimeException {
    public DaoJdbcException(String message, Throwable cause) { super(message, cause); }
    public DaoJdbcException(String message) { super(message); }
}
