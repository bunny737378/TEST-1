package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z16 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yz t;
    public final /* synthetic */ yz u;

    public /* synthetic */ z16(yz yzVar, yz yzVar2, byte b) {
        this.q = b;
        this.t = yzVar;
        this.u = yzVar2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        np4 np4Var = np4.q;
        yz yzVar = this.t;
        switch (b) {
            case 0:
                ab9 ab9Var = (ab9) obj;
                sa9 sa9Var = (sa9) obj2;
                final g63 g63Var = (g63) obj3;
                ab9Var.getClass();
                sa9Var.getClass();
                float fFloatValue = ((Number) yzVar.d()).floatValue();
                int iR = ul8.R(tl8.w(ab9Var.y0(26.0f), ab9Var.y0(38.0f), fFloatValue));
                if (iR < 1) {
                    iR = 1;
                }
                final int iR2 = ul8.R(zsk.t(tl8.w(ab9Var.y0(26.0f), ab9Var.y0(30.0f), fFloatValue), 1.0f, ab9Var.y0(32.0f)));
                if (!((iR >= 0) & (iR2 >= 0))) {
                    l17.a("width(" + iR + ") and height(" + iR2 + ") must be >= 0");
                }
                final lib libVarI = sa9Var.I(h63.h(iR, iR, iR2, iR2));
                final float fY0 = ab9Var.y0(3.0f);
                final float fY1 = (ab9Var.y0(52.0f) - ab9Var.y0(3.0f)) - iR;
                int iH = g63.h(g63Var.a);
                int iG = g63.g(g63Var.a);
                final yz yzVar2 = this.u;
                return ab9Var.a0(iH, iG, np4Var, new gt5() { // from class: a26
                    @Override // defpackage.gt5
                    public final Object j(Object obj4) {
                        kib kibVar = (kib) obj4;
                        kibVar.getClass();
                        kib.m(kibVar, libVarI, ul8.R(tl8.w(fY0, fY1, ((Number) yzVar2.d()).floatValue())), (g63.g(g63Var.a) - iR2) / 2);
                        return woi.a;
                    }
                });
            default:
                ab9 ab9Var2 = (ab9) obj;
                sa9 sa9Var2 = (sa9) obj2;
                g63 g63Var2 = (g63) obj3;
                ab9Var2.getClass();
                sa9Var2.getClass();
                long j = g63Var2.a;
                float fH = g63.h(j) / 10.0f;
                float fT = zsk.t(((Number) yzVar.d()).floatValue(), 0.0f, 1.2f);
                int iR3 = ul8.R(tl8.w(1.0f, 1.3f, fT) * fH);
                int i = iR3 < 1 ? 1 : iR3;
                int iU = zsk.u(ul8.R(tl8.w(0.8f, 1.0f, fT) * g63.g(j)), 1, g63.g(j));
                if (!((i >= 0) & (iU >= 0))) {
                    l17.a("width(" + i + ") and height(" + iU + ") must be >= 0");
                }
                return ab9Var2.a0(g63.h(j), g63.g(j), np4Var, new if2(this.u, i, g63Var2, sa9Var2.I(h63.h(i, i, iU, iU)), iU));
        }
    }
}
