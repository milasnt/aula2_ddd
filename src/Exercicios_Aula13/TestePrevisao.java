package Exercicios_Aula13;

public class TestePrevisao {
    public static void main(String[] args) {
        PrevisaoMeteorologica previsao = new PrevisaoMeteorologica();
        previsao.estado = "SP";
        previsao.cidade = "São Paulo";
        previsao.dia = 13;
        previsao.descricao = "A previsão do tempo para segunda é de Sol e aumento de nuvens de manhã. \n Pancadas de chuva à tarde e à noite";
        previsao.temp_minima = 21;
        previsao.temp_maxima = 33;
        previsao.chuva = 10.4;
        previsao.vento = 13;
        previsao.umidade_ar = 56;
        previsao.lua = "Cheia";

        System.out.println("Previsão para 15 dias " + previsao.cidade + " - " + previsao.estado);
        System.out.println("Dia: " + previsao.dia);
        System.out.println("Temperatura: min - " + previsao.temp_minima + "°, max - " + previsao.temp_maxima + "°");
        System.out.println("Chuva: " + previsao.chuva + "mm");
        System.out.println("Umidade do ar: " + previsao.umidade_ar + "%");
        System.out.println("Lua: " + previsao.lua);
    }

}
