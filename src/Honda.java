class Honda extends Carro {
    public Honda(String modelo) {
        super(modelo);
    }

    @Override
    public void ligar() {
        System.out.println("Honda " + getModelo() + " está ligado!");
    }
}
