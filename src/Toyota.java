class Toyota extends Carro {
    public Toyota(String modelo) {
        super(modelo);
    }

    @Override
    public void ligar() {
        System.out.println("Toyota " + getModelo() + " está ligado!");
    }
}
