public class Retangulo {
    private double altura = 1.0;
    private double largura = 1.0;

    public double getAltura() { return altura; }
    
    public void setAltura(double altura) {
        if (altura > 0.0 && altura < 20.0) this.altura = altura;
    }

    public double getLargura() { return largura; }
    
    public void setLargura(double largura) {
        if (largura > 0.0 && largura < 20.0) this.largura = largura;
    }

    public double calcularArea() { return altura * largura; }
    
    public double calcularPerimetro() { return 2 * (altura + largura); }

    public static void main(String[] args) {
        Retangulo ret = new Retangulo();
        
        ret.setAltura(5.0);
        ret.setLargura(10.5);
        
        System.out.println(ret.calcularArea());
        System.out.println(ret.calcularPerimetro());
    }
}