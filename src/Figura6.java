class Trojkat {
    private float bokA; // private float bokA, bokB, bokC
    private float bokB;
    private float bokC;

    public float getBokA() {
        return bokA;
    }

    public void setBokA(float bokA) {
        if(bokA<0) bokA = -bokA;
        this.bokA = bokA;
    }

    public float getBokB() {
        return bokB;
    }

    public void setBokB(float bokB) {
        if(bokB<0) bokB = -bokB;
        this.bokB = bokB;
    }

    public float getBokC() {
        return bokC;
    }

    public void setBokC(float bokC) {
        if(bokC<0) bokC = -bokC;
        this.bokC = bokC;
    }

    public Trojkat(float bokA, float bokB, float bokC) {
        this.setBokA(bokA);
        this.setBokB(bokB);
        this.setBokC(bokC);
    }

    public float obliczPole() {
        //float polowaObwod = (bokA+bokB+bokC)/2;
        float polowaObwod = this.obliczObwod()/2;
        float pole = (float) Math.sqrt(polowaObwod*(polowaObwod-bokA)*(polowaObwod-bokB)*(polowaObwod-bokC));
        return pole;
    }

    public float obliczObwod() {
        return this.bokA + this.bokB + this.bokC;
    }
}
public class Figura6 {
    public static void main(String[] args) {
        Trojkat trojkat = new Trojkat(23, -34, 56);
        float pole = trojkat.obliczPole();
        float obwod = trojkat.obliczObwod();
        System.out.printf("%.2f, %.2f, %.2f  ------>   %.2f oraz obwod %.2f", trojkat.getBokA(), trojkat.getBokB(),trojkat.getBokC(), pole, obwod);


    }
}