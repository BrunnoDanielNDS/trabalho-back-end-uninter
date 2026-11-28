package exception;
import java.time.LocalDateTime;
import java.util.List;

public class ErroResposta {

    private LocalDateTime timestamp;
    private Integer status;
    private String erro;
    private String mensagem;
    private String path;
    private List<String> detalhes;

    public ErroResposta() {
        this.timestamp = LocalDateTime.now();
    }

    public ErroResposta(Integer status, String erro, String mensagem, String path) {
        this();
        this.status = status;
        this.erro = erro;
        this.mensagem = mensagem;
        this.path = path;
    }

    public ErroResposta(Integer status, String erro, String mensagem,
                        String path, List<String> detalhes) {
        this(status, erro, mensagem, path);
        this.detalhes = detalhes;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public Integer getStatus() { return status; }
    public String getErro() { return erro; }
    public String getMensagem() { return mensagem; }
    public String getPath() { return path; }
    public List<String> getDetalhes() { return detalhes; }

    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public void setStatus(Integer status) { this.status = status; }
    public void setErro(String erro) { this.erro = erro; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    public void setPath(String path) { this.path = path; }
    public void setDetalhes(List<String> detalhes) { this.detalhes = detalhes; }
}