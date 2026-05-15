public class Main {
    public static void main(String[] args) {
        HistoricoDocumento historico = new HistoricoDocumento();

        Documento documento = new Documento("Relatório", "Conteúdo inicial", "Artur", "Versão 1");

        System.out.println("ESTADO INICIAL");
        documento.exibir();

        historico.salvarVersao(documento.salvar());

        documento.alterarConteudo("Conteúdo alterado pela primeira vez");
        documento.alterarVersao("Versão 2");

        historico.salvarVersao(documento.salvar());

        documento.alterarConteudo("Conteúdo alterado novamente");
        documento.alterarVersao("Versão 3");

        System.out.println("ESTADO ATUAL");
        documento.exibir();

        MementoDocumento versaoAnterior = historico.desfazer();

        if (versaoAnterior != null) {
            documento.restaurar(versaoAnterior);
        }

        System.out.println("APÓS PRIMEIRA RESTAURAÇÃO");
        documento.exibir();

        MementoDocumento versaoMaisAntiga = historico.desfazer();

        if (versaoMaisAntiga != null) {
            documento.restaurar(versaoMaisAntiga);
        }

        System.out.println("APÓS SEGUNDA RESTAURAÇÃO");
        documento.exibir();
    }
}
