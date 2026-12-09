package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sji {
    public final vua a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public boolean i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public final float[] r;
    public final float[] s;
    public final float[] t;
    public final int[] u;
    public final float[] v;
    public final float[] w;
    public final float[] x;

    public sji(vua vuaVar) {
        vuaVar.getClass();
        this.a = vuaVar;
        this.g = 1.0f;
        this.n = 1.0f;
        int i = vuaVar.c;
        this.r = new float[i];
        this.s = new float[i];
        this.t = new float[i << 3];
        this.u = new int[i];
        this.v = new float[9];
        this.w = new float[4];
        this.x = new float[8];
    }

    public final void a(float f, float f2, float f3, float f4, float f5) {
        this.b = f2;
        this.c = f2 / this.a.b;
        this.d = f3;
        this.e = f4;
        this.f = f5;
        float f6 = f * 0.017453292f;
        double d = f6;
        this.g = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        this.h = fSin;
        float f7 = (f2 * 0.058f) / 2.0f;
        float f8 = this.g;
        boolean z = f8 < 0.0f;
        this.i = z;
        this.j = ((f7 * fSin) * f3) / (f3 - (f7 * f8));
        this.k = (((-f7) * fSin) * f3) / ((f7 * f8) + f3);
        if (z) {
            f6 += 3.1415927f;
        }
        this.l = f6;
        this.m = f6 / 0.017453292f;
        this.n = (float) Math.cos(f6);
        float fSin2 = (float) Math.sin(this.l);
        this.o = fSin2;
        float[] fArr = shg.a;
        float[] fArr2 = shg.g;
        float f9 = (fArr2[0] * this.n) - (fArr2[2] * fSin2);
        float f10 = fArr2[1];
        float fHypot = (float) Math.hypot(f9, f10);
        if (fHypot <= 0.0f) {
            fHypot = 1.0f;
        }
        this.p = f9 / fHypot;
        this.q = f10 / fHypot;
    }
}
