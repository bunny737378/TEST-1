package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ef0 {
    public final float a;
    public final float b;

    public ef0(float f, w04 w04Var) {
        this.a = f;
        this.b = w04Var.b() * 386.0878f * 160.0f * 0.84f;
    }

    public final dg5 a(float f) {
        float[] fArr = av.a;
        float f2 = this.a;
        float f3 = this.b;
        double dA = av.a(f, f2 * f3);
        return new dg5(f, (float) (Math.exp(1.7362676463664735d * dA) * ((double) (f2 * f3))), (long) (Math.exp(dA / 1.3582017421722412d) * 1000.0d));
    }

    public ef0(float f, float f2, float f3, float f4) {
        this.a = f3;
        this.b = f4;
    }
}
