package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qhg implements gm3 {
    public final /* synthetic */ float q;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;

    public /* synthetic */ qhg(float f, float f2, float f3) {
        this.q = f;
        this.t = f2;
        this.u = f3;
    }

    @Override // defpackage.gm3
    public final void a(double d, double d2, double d3, double[] dArr) {
        float[] fArr = shg.a;
        float f = (float) d2;
        float f2 = (float) d3;
        float fD = 0.0f;
        float fMax = Math.max(0.0f, f2) * 2.0f;
        float f3 = ((float) d) * fMax;
        float f4 = f * fMax;
        float f5 = (fMax * f2) - 1.0f;
        float f6 = (-f4) + this.t;
        float fD2 = shg.d(-0.35f, 0.85f, f6);
        float f7 = (f6 - 0.1f) * 6.5f;
        float fD3 = shg.d(-0.3f, 0.5f, f5) * ((float) Math.exp(-(f7 * f7)));
        float f8 = this.q;
        if (f8 > 0.0f) {
            fD = ((shg.d(0.87f, 0.975f, (f5 * shg.r) + (f4 * shg.q) + (f3 * shg.p)) * 1.4f) + (shg.d(0.87f, 0.975f, (shg.o * f5) + (shg.n * f4) + (shg.m * f3)) * 3.2f)) * f8;
        }
        float f9 = this.u;
        dArr[0] = (0.75f * fD3) + (0.47f * fD2) + 0.03f + fD + f9;
        dArr[1] = (0.72f * fD3) + (0.442f * fD2) + 0.028f + fD + f9;
        dArr[2] = (fD3 * 0.66f) + (fD2 * 0.404f) + 0.026f + fD + f9;
    }
}
