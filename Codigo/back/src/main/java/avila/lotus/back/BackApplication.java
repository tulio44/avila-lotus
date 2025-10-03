package avila.lotus.back;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

import io.github.cdimascio.dotenv.Dotenv;

@EnableJpaRepositories(basePackages = "avila.lotus.back.repositorio")
@SpringBootApplication
@EnableAsync
public class BackApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.load();

		// Carregando as variáveis de ambiente
		String mailNoReply = dotenv.get("MAIL_NO_REPLY");
		String passwordNoReply = dotenv.get("PASSWORD_NO_REPLY");
		String mailAgendamentos = dotenv.get("MAIL_AGENDAMENTOS");
		String passwordAgendamentos = dotenv.get("PASSWORD_AGENDAMENTOS");
		String mailContato = dotenv.get("MAIL_CONTATO");
		String passwordContato = dotenv.get("PASSWORD_CONTATO");
		String jwtSecret = dotenv.get("JWT_SECRET");
		String codAutenticacao = dotenv.get("COD_AUTENTICACAO");

		// Configurando as propriedades do sistema
		System.setProperty("MAIL_NO_REPLY", mailNoReply);
		System.setProperty("PASSWORD_NO_REPLY", passwordNoReply);
		System.setProperty("MAIL_AGENDAMENTOS", mailAgendamentos);
		System.setProperty("PASSWORD_AGENDAMENTOS", passwordAgendamentos);
		System.setProperty("MAIL_CONTATO", mailContato);
		System.setProperty("PASSWORD_CONTATO", passwordContato);
		System.setProperty("JWT_SECRET", jwtSecret);
		System.setProperty("COD_AUTENTICACAO", codAutenticacao);
			
		// Iniciando a aplicação
		SpringApplication.run(BackApplication.class, args);
	}
}
