package avila.lotus.back.servico.email;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;

@Service
public class ServicoEmailRedefinicaoSenha {

  @Qualifier("noReplyMailSender")
  @Autowired
  private JavaMailSender enviadorEmail;

  @Value("${no-reply.username}")
  private String emailRemetente;

  @Async
  public void enviarEmailRedefinicao(String destinatario, String assunto, String codigoVerificacao) {
    try {
      MimeMessage mensagem = enviadorEmail.createMimeMessage();
      MimeMessageHelper helper = new MimeMessageHelper(mensagem, true);

      helper.setFrom(emailRemetente);
      helper.setTo(destinatario);
      helper.setSubject(assunto);

      String conteudo = carregarTemplateEmail().replace("{{CODE}}", codigoVerificacao);
      helper.setText(conteudo, true);

      enviadorEmail.send(mensagem);
    } catch (MessagingException | IOException e) {
      throw new RuntimeException("Falha ao enviar e-mail de redefinição de senha", e);
    }
  }

  private String carregarTemplateEmail() throws IOException {
    ClassPathResource recurso = new ClassPathResource("static/codigo_troca_senha.html");
    return new String(Files.readAllBytes(recurso.getFile().toPath()), StandardCharsets.UTF_8);
  }
}