package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ud4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ float u;

    public /* synthetic */ ud4(float f, long j) {
        this.q = (byte) 0;
        this.u = f;
        this.t = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = this.u;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                float fY0 = ph4Var.y0(f);
                long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(ph4Var.y0(f) / 2.0f)) & 4294967295L;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                float fY1 = ph4Var.y0(f) / 2.0f;
                ph4.x(ph4Var, this.t, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L), fY0, 0, null, 0.0f, 496);
                return woiVar;
            case 1:
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                float fY2 = ph4Var2.y0(f);
                ph4.H(ph4Var2, this.t, 0L, 0L, (((long) Float.floatToRawIntBits(fY2)) << 32) | (((long) Float.floatToRawIntBits(fY2)) & 4294967295L), new gdg(ph4Var2.y0(1.0f), 0.0f, 0, 0, u6e.x(new float[]{6.0f, 6.0f}), 14), 0.0f, 230);
                return woiVar;
            default:
                z76 z76Var = (z76) obj;
                z76Var.getClass();
                z76Var.b(n86.l);
                z76Var.c(0.0f);
                long jC = wl2.c(0.65f, this.t);
                if (jC == 16) {
                    ds.i("color must be specified");
                    return null;
                }
                z76Var.e = ql2.y1(bn1.N(new wbh(jC)));
                long j = -72057594037927936L;
                z76Var.g = pp6.B(new k3b[]{new k3b(Float.valueOf(0.0f), new wl2(j)), new k3b(Float.valueOf(f), new wl2(j)), new k3b(Float.valueOf(1.0f), new wl2(0L))});
                return woiVar;
        }
    }

    public /* synthetic */ ud4(long j, float f, byte b) {
        this.q = b;
        this.t = j;
        this.u = f;
    }
}
