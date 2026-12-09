package defpackage;

import android.content.Context;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xb6 {
    public static final ef8 a = new ef8("HeroStatusBarIcons");

    public static final void a(do7 do7Var, et5 et5Var, String str, boolean z, uu5 uu5Var, int i) {
        Object obj;
        Object obj2;
        et5Var.getClass();
        uu5Var.k0(-705525552);
        int i2 = i | (uu5Var.g(do7Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 >> 6;
            int i4 = i3 & 14;
            Context context = (Context) uu5Var.k(st.b);
            boolean zI = (((i4 ^ 6) > 4 && uu5Var.g(str)) || (i3 & 6) == 4) | uu5Var.i(context);
            Object objT = uu5Var.T();
            Object obj3 = a13.a;
            if (zI || objT == obj3) {
                objT = new kd(str, context, null);
                uu5Var.t0(objT);
            }
            e4a e4aVarS = v76.S(null, str, (ut5) objT, uu5Var, ((i4 << 3) & 112) | 6);
            e4a e4aVarN = tl8.N(Boolean.valueOf(z), uu5Var);
            e4a e4aVarN2 = tl8.N(et5Var, uu5Var);
            s9g s9gVar = (s9g) uu5Var.k(u9g.a);
            Object objT2 = uu5Var.T();
            if (objT2 == obj3) {
                objT2 = new Object();
                uu5Var.t0(objT2);
            }
            WeakHashMap weakHashMap = mak.w;
            float f = e9e.j(uu5Var).f.e().b;
            float fB = (int) (((lp7) ((c9k) uu5Var.k(x13.q))).b() >> 32);
            float f2 = ((Boolean) uu5Var.k(n86.a)).booleanValue() ? 0.25f : 0.8f;
            Object[] objArr = {s9gVar, do7Var, Float.valueOf(f), Float.valueOf(fB), Float.valueOf(f2)};
            boolean zG = uu5Var.g(e4aVarN2) | uu5Var.d(f2) | uu5Var.g(e4aVarN) | uu5Var.g(e4aVarS) | ((i2 & 14) == 4) | uu5Var.d(f) | uu5Var.d(fB) | uu5Var.g(s9gVar) | uu5Var.i(objT2);
            Object objT3 = uu5Var.T();
            if (zG || objT3 == obj3) {
                obj = objT2;
                obj2 = obj3;
                Object vb6Var = new vb6(f2, do7Var, f, fB, e4aVarN2, e4aVarN, e4aVarS, s9gVar, obj, null);
                uu5Var.t0(vb6Var);
                objT3 = vb6Var;
            } else {
                obj2 = obj3;
                obj = objT2;
            }
            jn4.l(objArr, (ut5) objT3, uu5Var);
            boolean zG2 = uu5Var.g(s9gVar) | uu5Var.i(obj);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == obj2) {
                objT4 = new rb6(s9gVar, obj, (byte) 0);
                uu5Var.t0(objT4);
            }
            jn4.c(s9gVar, (gt5) objT4, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) do7Var, (Object) et5Var, (Object) str, z, i, (byte) 15);
        }
    }
}
