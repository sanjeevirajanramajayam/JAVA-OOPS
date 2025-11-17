package Inheritance;

public class Box {
    float l;
    float w;
    float h;

    Box () {
        this.l = -1;
        this.w = -1;
        this.h = -1;
    }

    Box (Box old) {
        this.l = old.l;
        this.w = old.w;
        this.h = old.h;
    }

    Box (float l, float w, float h) {
        this.l = l;
        this.w = w;
        this.h = h;
    }
}
