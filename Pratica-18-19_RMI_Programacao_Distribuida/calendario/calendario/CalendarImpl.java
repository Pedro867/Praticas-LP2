package calendario.calendario;

import java.rmi.Remote;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;

public class CalendarImpl extends UnicastRemoteObject implements iCalendar {

	public CalendarImpl() throws RemoteException {
	}

	public Date getDate() throws RemoteException {
		return new Date();
	}

	public static void main(String args[]) {
		CalendarImpl cal;
		try {
			System.setProperty("java.rmi.server.hostname", "localhost");
			cal = new CalendarImpl();
			LocateRegistry.createRegistry(1120);
			Naming.bind("rmi://localhost:1120/CalendarImpl", (Remote)cal);			
			System.out.println("Servidor rodando!");
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}

}
