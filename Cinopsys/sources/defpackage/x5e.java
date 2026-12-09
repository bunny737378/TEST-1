package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class x5e {
    public static final x5e a = new x5e();
    public static final s1b b;

    static {
        s1b s1bVar = qr1.a;
        b = new s1b(12.0f, s1bVar.b, 12.0f, s1bVar.d);
    }

    public final void a(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(-1273041460);
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            jw6 jw6VarB = lt4.k;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                h1g h1gVar = new h1g(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new x6b(9.0f, 16.17f));
                arrayList.add(new w6b(4.83f, 12.0f));
                arrayList.add(new e7b(-1.42f, 1.41f));
                arrayList.add(new w6b(9.0f, 19.0f));
                arrayList.add(new w6b(21.0f, 7.0f));
                arrayList.add(new e7b(-1.41f, -1.41f));
                arrayList.add(t6b.c);
                iw6.a(iw6Var, arrayList, 0, h1gVar);
                jw6VarB = iw6Var.b();
                lt4.k = jw6VarB;
            }
            uu5Var2 = uu5Var;
            rs6.a(jw6VarB, null, ttf.p(pr9.q, 18.0f), 0L, uu5Var2, 48, 8);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new om5(this, i, (byte) 29);
        }
    }

    public final void b(int i, cz2 cz2Var, uu5 uu5Var, boolean z) {
        cz2 cz2Var2;
        uu5Var.k0(-657462570);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | 432;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            cz2 cz2Var3 = dok.s0;
            uu5Var.i0(-1416240287);
            ul8.d(z, null, qr4.f(jn4.i0(3, uu5Var), 0.0f, 2).a(new wr4(new lr4((d35) null, (fuf) null, (p32) null, new wnd(0.0f, v7h.I(0.0f, 1.0f), jn4.i0(1, uu5Var), 0), (nxi) null, (LinkedHashMap) null, 119))), h15.b, null, ul8.N(2059591811, new i20(cz2Var3, (byte) 8), uu5Var), uu5Var, (i2 & 14) | 196608, 18);
            uu5Var.r(false);
            cz2Var2 = cz2Var3;
        } else {
            uu5Var.b0();
            cz2Var2 = cz2Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) this, z, (Object) cz2Var2, i, (byte) 16);
        }
    }
}
