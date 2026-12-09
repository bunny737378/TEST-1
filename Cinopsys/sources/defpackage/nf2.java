package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nf2 implements et5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ nf2(int i, qx3 qx3Var, au6 au6Var, int i2, hc3 hc3Var) {
        this.t = i;
        this.v = qx3Var;
        this.w = au6Var;
        this.u = i2;
        this.x = hc3Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.x;
        Object obj2 = this.w;
        int i = this.u;
        int i2 = this.t;
        Object obj3 = this.v;
        switch (b) {
            case 0:
                em1 em1Var = (em1) obj3;
                xqe xqeVar = (xqe) obj2;
                c4b c4bVar = (c4b) obj;
                float fB = 0.0f;
                if (em1Var != null) {
                    int iH = c4bVar.h();
                    float f = em1Var.d - em1Var.c;
                    if (iH != 0 && f > 0.0f) {
                        try {
                            float f2 = xqeVar.e.f();
                            float f3 = iH;
                            fB = ee6.b(em1Var.d, ((1.0f - qf2.e(xqeVar, f2, i, f3)) * f3) + i2 + f2, f, 0.0f, 1.0f);
                        } catch (IllegalStateException unused) {
                        }
                    }
                }
                return Float.valueOf(fB);
            case 1:
                qx3 qx3Var = (qx3) obj3;
                au6 au6Var = (au6) obj2;
                hc3 hc3Var = (hc3) obj;
                if (i2 == ((c4b) qx3Var.e.u).h()) {
                    au6Var.j(Integer.valueOf(i));
                } else {
                    i53.A(hc3Var, null, null, new mj6(qx3Var, i2, null, (byte) 2), 3);
                }
                return woiVar;
            case 2:
                ((et5) obj3).b();
                ((vt5) obj2).g((String) obj, Integer.valueOf(i2), Integer.valueOf(i));
                return woiVar;
            default:
                lj1 lj1Var = (lj1) obj3;
                u4h u4hVar = (u4h) lj1Var.e;
                xfl xflVar = (xfl) obj2;
                int iIntValue = ((Number) ((zj7) obj).getValue()).intValue();
                boolean z = xflVar.b;
                boolean z2 = xflVar.g() == hh3.q;
                long jM = u4hVar.m(i2);
                q1a q1aVar = u4hVar.b;
                int i3 = h5h.c;
                int iJ = (int) (jM >> 32);
                int i4 = q1aVar.f;
                if (q1aVar.d(iJ) != iIntValue) {
                    iJ = iIntValue >= i4 ? u4hVar.j(i4 - 1) : u4hVar.j(iIntValue);
                }
                int iC = (int) (jM & 4294967295L);
                if (q1aVar.d(iC) != iIntValue) {
                    iC = iIntValue >= i4 ? q1aVar.c(i4 - 1, false) : q1aVar.c(iIntValue, false);
                }
                if (iJ == i) {
                    return lj1Var.a(iC);
                }
                if (iC == i) {
                    return lj1Var.a(iJ);
                }
                if (!(z ^ z2) ? i2 >= iJ : i2 > iC) {
                    iJ = iC;
                }
                return lj1Var.a(iJ);
        }
    }

    public /* synthetic */ nf2(lj1 lj1Var, int i, int i2, xfl xflVar, zj7 zj7Var) {
        this.v = lj1Var;
        this.t = i;
        this.u = i2;
        this.w = xflVar;
        this.x = zj7Var;
    }

    public /* synthetic */ nf2(em1 em1Var, xqe xqeVar, int i, int i2, c4b c4bVar) {
        this.v = em1Var;
        this.w = xqeVar;
        this.t = i;
        this.u = i2;
        this.x = c4bVar;
    }

    public /* synthetic */ nf2(et5 et5Var, vt5 vt5Var, String str, int i, int i2) {
        this.v = et5Var;
        this.w = vt5Var;
        this.x = str;
        this.t = i;
        this.u = i2;
    }
}
