package LLD.patterns;


interface dbOperation{
	Connections getConection();
	QuerySelector getQuerySelector();
}

interface Connections {
	void provideConnection();
}
interface QuerySelector{
	void provideSelector();
}

class MysqlConnection implements Connections{

	@Override
	public void provideConnection() {
		System.out.println("MYSQL CONNECTION");
	}
	
}
class PostgresConnection implements Connections{

	@Override
	public void provideConnection() {
		System.out.println("POSTGRES CONNECTION");
	}
	
}
class MySQLQuerySelectory implements QuerySelector{

	@Override
	public void provideSelector() {
		System.out.println("MYSQL QUERY ");
	}
	
}
class PostgresQuerySelectory implements QuerySelector{

	@Override
	public void provideSelector() {
		System.out.println("POSTGRES QUERY");
	}
	
}

class MysqlFactory implements dbOperation{

	@Override
	public Connections getConection() {
		return new MysqlConnection();
	}

	@Override
	public QuerySelector getQuerySelector() {
		return new MySQLQuerySelectory();
	}
	
}

class PostgresFactory implements dbOperation{

	@Override
	public Connections getConection() {
		return new PostgresConnection();
	}

	@Override
	public QuerySelector getQuerySelector() {
		return new PostgresQuerySelectory();	
	}
	
}

public class AbstractFactoryClass2 {
	public static void main(String[] args) {
		
	}
}
