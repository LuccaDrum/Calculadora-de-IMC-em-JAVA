public class Calculadora {
    Double calcular(Pessoa p) {
        return p.peso / (p.altura * p.altura);}
    
    String classificar(double imc) {
        if (imc < 18.5) {
            return "Você está abaixo do peso!";}

        else if (imc >= 18.5 && imc <= 24.9) {
            return "Seu peso está saudável!";}
        
        else if (imc >= 25 && imc <= 29.9) {
            return "Você está com sobrepeso!";}
        
        else if (imc >= 30 && imc <= 34.9) {
            return "Você está entrando na faixa da obesidade!";}
        
        else {
            return "Você está obeso!";}
        }
}
