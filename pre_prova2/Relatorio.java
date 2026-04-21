public abstract class Relatorio {
    public final void gerarRelatorio() {
        cabecalho();
        corpo();
        rodape();
    }

    protected abstract void cabecalho();

    protected abstract void corpo();

    protected abstract void rodape();
}