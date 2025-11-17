package Inheritance;

public class WeightBox extends Box{
    float weight;

    WeightBox (float weight) {
        this.weight = weight;
    }

    WeightBox (float w, float h, float l, float weight) {
        super(l, w, h);
        this.weight = weight;
    }
}
