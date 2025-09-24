package com.example;

public class mythread extends Thread{
    private String nome;
    private int tempoCorsa;

    public mythread(String nome)
    {
        this.nome = nome;
    }


@Override

public void run()
{
    tempoCorsa = (int) (Math.random() * 1000) + 500;
}

public int getTempoCorsa() {
    return tempoCorsa;
}

public String getNome() {
    return nome;
}


}