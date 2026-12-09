package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c86 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ long u;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c86(int i, long j) {
        this.q = (byte) 5;
        this.u = j;
        this.t = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        int i = 0;
        long j = this.u;
        woi woiVar = woi.a;
        boolean z = this.t;
        switch (b) {
            case 0:
                z76 z76Var = (z76) obj;
                z76Var.getClass();
                if (z) {
                    z76Var.a(-72057594037927936L);
                    long jC = wl2.c(0.25f, j);
                    if (jC == 16) {
                        ds.i("color must be specified");
                        return null;
                    }
                    z76Var.e = ql2.y1(bn1.N(new wbh(jC)));
                } else {
                    z76Var.a(j);
                    long jC2 = wl2.c(rn3.I(j) >= 0.5f ? 0.35f : 0.55f, j);
                    if (jC2 == 16) {
                        ds.i("color must be specified");
                        return null;
                    }
                    z76Var.e = ql2.y1(bn1.N(new wbh(jC2)));
                    z76Var.c(0.0f);
                }
                z76Var.b(g86.b);
                return woiVar;
            case 1:
                z76 z76Var2 = (z76) obj;
                z76Var2.getClass();
                if (z) {
                    z76Var2.a(-72057594037927936L);
                    long jC3 = wl2.c(0.16f, -4294967296L);
                    if (jC3 == 16) {
                        ds.i("color must be specified");
                        return null;
                    }
                    z76Var2.e = ql2.y1(bn1.N(new wbh(jC3)));
                } else {
                    z76Var2.a(j);
                    long jC4 = wl2.c(0.55f, j);
                    if (jC4 == 16) {
                        ds.i("color must be specified");
                        return null;
                    }
                    z76Var2.e = ql2.y1(bn1.N(new wbh(jC4)));
                }
                z76Var2.b(g86.d);
                return woiVar;
            case 2:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                if (z) {
                    ph4.X0(ph4Var, as4.H(j), ysf.b(ph4Var.i()) * 0.17f, 0L, 0.0f, null, 0, 124);
                }
                return woiVar;
            case 3:
                ph4 ph4Var2 = (ph4) obj;
                ph4Var2.getClass();
                ph4.x(ph4Var2, this.u, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) / 2.0f)) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var2.i() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var2.i() & 4294967295L)) / 2.0f)) & 4294967295L), ph4Var2.y0(2.0f), 1, z ? u6e.x(new float[]{ph4Var2.y0(4.0f), ph4Var2.y0(3.0f)}) : null, 0.0f, 448);
                return woiVar;
            case 4:
                ph4 ph4Var3 = (ph4) obj;
                ph4Var3.getClass();
                int iR = ul8.R(Float.intBitsToFloat((int) (ph4Var3.i() >> 32)) / 30.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var3.i() >> 32)) / iR;
                float f = z ? 24.0f : 0.0f;
                float f2 = 24.0f - f;
                ew ewVarA = hw.a();
                ewVarA.j(0.0f, f);
                while (i < iR) {
                    ewVarA.i((fIntBitsToFloat / 2.0f) + (i * fIntBitsToFloat), f2);
                    i++;
                    ewVarA.i(i * fIntBitsToFloat, f);
                }
                ewVarA.f();
                ph4.d1(ph4Var3, ewVarA, this.u, 0.0f, null, 60);
                return woiVar;
            default:
                kad kadVar = (kad) obj;
                ee6.p(kadVar, j, "id", false);
                kadVar.e(cg5.g(z ? 1 : 0, kadVar, "page", false, 20), "limit", false);
                kadVar.e("full", "extended", false);
                return woiVar;
        }
    }

    public /* synthetic */ c86(byte b, long j, boolean z) {
        this.q = b;
        this.t = z;
        this.u = j;
    }
}
