package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ long v;
    public final /* synthetic */ boolean w;

    public /* synthetic */ yf(et5 et5Var, long j, long j2, boolean z, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = j;
        this.v = j2;
        this.w = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = this.w;
        long j = this.v;
        long j2 = this.u;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fN = dg.n(((Number) et5Var.b()).floatValue(), 0.47f, 0.05f);
                long jG = rn3.g(((wl2.h(j) - wl2.h(j2)) * fN) + wl2.h(j2), ((wl2.g(j) - wl2.g(j2)) * fN) + wl2.g(j2), ((wl2.e(j) - wl2.e(j2)) * fN) + wl2.e(j2), null, 24);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f;
                ph4.H(ph4Var, jG, 0L, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), null, 0.0f, 246);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f) - ph4Var.y0(3.0f);
                float fIntBitsToFloat4 = z ? (Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f)) - (nl4.e.b(fN) * fIntBitsToFloat2) : (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f) + (nl4.e.b(fN) * fIntBitsToFloat2);
                ph4.X0(ph4Var, -4294967296L, fIntBitsToFloat3, (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f)) & 4294967295L), 0.0f, null, 0, 120);
                break;
            default:
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                float fB = nl4.e.b(((Number) et5Var.b()).floatValue());
                long jG2 = rn3.G(j2, j, fB);
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) / 2.0f;
                ph4.H(ph4Var2, jG2, 0L, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L), null, 0.0f, 246);
                float fIntBitsToFloat6 = (Float.intBitsToFloat((int) (ph4Var2.i() >> 32)) - Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L))) * fB;
                float fIntBitsToFloat7 = z ? (Float.intBitsToFloat((int) (ph4Var2.i() >> 32)) - (Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) / 2.0f)) - fIntBitsToFloat6 : (Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) / 2.0f) + fIntBitsToFloat6;
                ph4.X0(ph4Var2, -4294967296L, (Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) / 2.0f) - ph4Var2.y0(3.0f), (((long) Float.floatToRawIntBits(fIntBitsToFloat7)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) / 2.0f)) & 4294967295L), 0.0f, null, 0, 120);
                break;
        }
        return woiVar;
    }
}
