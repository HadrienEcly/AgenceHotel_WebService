package HadrienClement.TPrest_client;

import HadrienClement.TPrest_client.client.AgenceClient;
import HadrienClement.TPrest_client.UI.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.*;

@SpringBootApplication
public class TPrestClientApplication {

	public static void main(String[] args) {
		//SpringApplication.run(TPrestClientApplication.class, args);

        AgenceClient agenceCli = new AgenceClient();
        SwingUtilities.invokeLater(() -> {
            AgenceUI ui = new AgenceUI(agenceCli);
            ui.afficher();
        });
	}

}
