package model;

public record ValorDoMovimento(Double valorDoMovimento)
{
    public ValorDoMovimento
    {
        if(valorDoMovimento <= 0)
        {
            throw new IllegalArgumentException("Valor do movimento inválido.");
        }
    }
}
