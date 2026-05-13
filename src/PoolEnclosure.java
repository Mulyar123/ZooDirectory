class PoolEnclosure extends BaseEnclosure {
    private double poolVolume;
    
    public PoolEnclosure(int number, double volume, double poolVolume) {
        super(number, volume);
        this.poolVolume = poolVolume;
    }
    
    public double getPoolVolume() { return poolVolume; }
    public void setPoolVolume(double poolVolume) { this.poolVolume = poolVolume; }

    @Override
    public boolean hasPool() {
        return true;
    }
    
    @Override
    public void print() {
        super.print();
        System.out.println(" Pool volume: " + poolVolume); // obem basseyna
    }
}