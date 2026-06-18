package gm.zona_fit;

import gm.zona_fit.modelo.Cliente;
import gm.zona_fit.servicio.IClienteServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class ZonaFitApplication implements CommandLineRunner {

	@Autowired
	private IClienteServicio clienteServicio;

	private static final Logger logger = LoggerFactory.getLogger(ZonaFitApplication.class);

	String nl = System.lineSeparator();

	public static void main(String[] args) {
		logger.info("Iniciando la app");
		SpringApplication.run(ZonaFitApplication.class, args);
		logger.info("====== Finish ZonaFit App ======");
	}

	@Override
	public void run(String... args) throws Exception {
		zonaFitApp();

	}

	private void zonaFitApp(){
		logger.info(nl +"====== Init ZonaFit App ======" + nl);
		var salir = false;
		var consola = new Scanner(System.in);
		while (!salir){
			var opcion = mostrarMenu(consola);
			salir = ejecutarOpciones(consola, opcion);
			logger.info(nl);
		}
	}

	private int mostrarMenu(Scanner consola){
		logger.info("""
				1. Listar Clientes
				2. Buscar Clientes
				3. Agregar clientes
				4. Modificar Cliente
				5. Eliminar Cliente
				6. Salir
				Elige una opción: \s""");
		return Integer.parseInt(consola.nextLine());
	}

	private boolean ejecutarOpciones(Scanner consola, int opcion){
		var salir = false;
		switch (opcion){
			case 1 -> {
				logger.info(nl + "=== Listado de Clientes ==="+ nl);
				List<Cliente> clientes = clienteServicio.listarClientes();
				clientes.forEach(cliente -> logger.info(cliente.toString() + nl));
			}

			case 2 -> {
				logger.info(nl + "=== Buscar Clientes ===" + nl);
				logger.info("Digita el id del Cliente: ");
				var idCliente = Integer.parseInt((consola.nextLine()));
				Cliente cliente = clienteServicio.buscarClientePorId(idCliente);
				if(cliente != null) {
					logger.info("Cliente encontrado: " + cliente + nl);
				}else{
						logger.info("Cliente NO encontrado." + nl );
					}
				}

			case 3 -> {
				logger.info(nl + "=== Agregar Cliente ===" + nl);
				logger.info("Nombre: ");
				var nombre = consola.nextLine();
				logger.info("Apellido: ");
				var apellido = consola.nextLine();
				logger.info("Membresia: ");
				var membresia = Integer.parseInt(consola.nextLine());
				var cliente = new Cliente();
				cliente.setNombre(nombre);
				cliente.setApellido(apellido);
				cliente.setMembresia(membresia);
				clienteServicio.guardarCliente(cliente);
				logger.info(nl + "=== Cliente agregado Correctamente ===" + nl);
			}

			case 4 -> {
				logger.info(nl + "=== Modificar Clientes ==="+ nl);
				logger.info("Digita el ID: ");
				var idCliente = Integer.parseInt(consola.nextLine());
				Cliente cliente = clienteServicio.buscarClientePorId(idCliente);
				if (cliente != null){
					logger.info("Nombre: ");
					var nombre = consola.nextLine();
					logger.info("Apellido: ");
					var	apellido = consola.nextLine();
					logger.info("Membresia: ");
					var membresia = Integer.parseInt(consola.nextLine());
					cliente.setNombre(nombre);
					cliente.setApellido(apellido);
					cliente.setMembresia(membresia);
					clienteServicio.guardarCliente(cliente);
					logger.info("=== Cliente Modificado Correctamente ===");

				}else {
					logger.info("=== cliente NO encontrado ===");
				}


			}

			case 5 -> {
				logger.info(nl + "=== Eliminar Cliente===" + nl);
				logger.info("Digita el ID: ");
				var idCliente = Integer.parseInt(consola.nextLine());
				Cliente cliente = clienteServicio.buscarClientePorId(idCliente);
				if (cliente != null){
					clienteServicio.eliminarCliente(cliente);
					logger.info("=== Cliente Eliminado correctamente. ===");
				}else{
					logger.info("=== Cliente NO encontrado ===");
				}

			}

			case 6 -> {
				logger.info("=== Gracias por utilizar nuestros servicios ===" + nl + nl);
				salir = true;
			}
			default -> logger.info("Opción NO encontrada..");
		}
		return salir;
	}
}
