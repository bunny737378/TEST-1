package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o62 {
    public static final float a = (360.0f - ((8.0f * 2.0f) + 0.0f)) + 0.0f;

    public static final void a(ze zeVar, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, sr9 sr9Var, uu5 uu5Var, int i) {
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1301073396);
        int i2 = i | (uu5Var.i(zeVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.i(et5Var3) ? 2048 : 1024) | (uu5Var.g(sr9Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) objT;
            final ze zeVarM = tl8.M(zeVar, uu5Var, i2 & 14);
            WeakHashMap weakHashMap = mak.w;
            float fA = nal.c(e9e.j(uu5Var).e, uu5Var).a();
            final zz zzVarB = b00.b(((Boolean) e4aVar.getValue()).booleanValue() ? 1.0f : 0.0f, ayc.o0(300, 0, ol4.a, 2), "checkInExpand", null, uu5Var, 3072, 20);
            final float fP = ayc.P(e77.f, a, ((Number) zzVarB.getValue()).floatValue());
            boolean z = zeVar != null;
            ul8.d(z, leg.J0(sr9Var, 0.0f, 0.0f, 0.0f, fA + 16.0f + 0.0f, 7), qr4.h(ayc.e0(0.5f, 1500.0f, null, 4), 0.8f, 4).a(qr4.f(null, 0.0f, 3)), qr4.i(null, 0.8f, 5).a(qr4.g(null, 0.0f, 3)), null, ul8.N(-1497215772, new vt5() { // from class: n62
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((u20) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        ze zeVar2 = zeVarM;
                        if (zeVar2 == null) {
                            uu5Var2.i0(-319617160);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-319617159);
                            jhd jhdVarB = khd.b(32.0f);
                            zk4 zk4Var = sl8.a;
                            gjg.a(null, jhdVarB, ((pl8) uu5Var2.k(zk4Var)).a.F, 0L, 0.0f, 6.0f, new ll1(1.0f, new fv7(bn1.O(new wl2(wl2.c(0.3f, ((pl8) uu5Var2.k(zk4Var)).a.A)), new wl2(wl2.c(0.1f, ((pl8) uu5Var2.k(zk4Var)).a.A))), null, 0L, 2139095040L)), ul8.N(1459408449, new ra1(zeVar2, et5Var, et5Var2, et5Var3, fP, e4aVar, zzVarB), uu5Var2), uu5Var2, 12779520, 25);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 200064, 16);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(zeVar, et5Var, et5Var2, et5Var3, sr9Var, i);
        }
    }
}
