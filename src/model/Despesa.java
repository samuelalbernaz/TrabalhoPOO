package model;

import java.time.LocalDate;

public class Despesa
{
    private int id;
    private LocalDate dataDoMovimento;
    private String tipoDeMovimento;
    private String descricaoDoMovimento;
    private ValorDoMovimento valorDoMovimento;
    private String formaDePagamento;
    private String banco;
    private String quantidadeDeParcelas;
    private LocalDate dataDeVencimento;
    private boolean foiDebitado;
    
    public Despesa()
    {
        
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public LocalDate getDataDoMovimento() {
        return dataDoMovimento;
    }

    public void setDataDoMovimento(LocalDate dataDoMovimento) {
        this.dataDoMovimento = dataDoMovimento;
    }

    public String getTipoDeMovimento() {
        return tipoDeMovimento;
    }

    public void setTipoDeMovimento(String tipoDeMovimento) {
        this.tipoDeMovimento = tipoDeMovimento;
    }

    public String getDescricaoDoMovimento() {
        return descricaoDoMovimento;
    }

    public void setDescricaoDoMovimento(String descricaoDoMovimento) {
        this.descricaoDoMovimento = descricaoDoMovimento;
    }

    public ValorDoMovimento getValorDoMovimento() {
        return valorDoMovimento;
    }

    public void setValorDoMovimento(ValorDoMovimento valorDoMovimento) {
        this.valorDoMovimento = valorDoMovimento;
    }

    public String getFormaDePagamento() {
        return formaDePagamento;
    }

    public void setFormaDePagamento(String formaDePagamento) {
        this.formaDePagamento = formaDePagamento;
    }

    public String getBanco()
    {
        return banco;
    }

    public void setBanco(String banco)
    {
        this.banco = banco;
    }

    public String getQuantidadeDeParcelas() {
        return quantidadeDeParcelas;
    }

    public void setQuantidadeDeParcelas(String quantidadeDeParcelas) {
        this.quantidadeDeParcelas = quantidadeDeParcelas;
    }

    public LocalDate getDataDeVencimento() {
        return dataDeVencimento;
    }

    public void setDataDeVencimento(LocalDate dataDeVencimento) {
        this.dataDeVencimento = dataDeVencimento;
    }

    public boolean isFoiDebitado() {
        return foiDebitado;
    }

    public void setFoiDebitado(boolean foiDebitado) {
        this.foiDebitado = foiDebitado;
    }
}
