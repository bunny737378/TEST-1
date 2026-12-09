package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class y5a {
    public static final wr4 a;
    public static final h15 b;
    public static final wr4 c;
    public static final wr4 d;
    public static final h15 e;
    public static final h15 f;
    public static final h15 g;
    public static final wr4 h;
    public static final h15 i;
    public static final wr4 j;
    public static final h15 k;
    public static final wr4 l;
    public static final wr4 m;
    public static final h15 n;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        sh3 sh3Var = ol4.a;
        sh3 sh3Var2 = et9.a;
        a = qr4.f(ayc.o0(250, 0, sh3Var2, 2), 0.0f, 2).a(qr4.h(ayc.o0(250, 0, sh3Var2, 2), 0.92f, 4));
        b = qr4.g(ayc.o0(180, 0, sh3Var2, 2), 0.0f, 2).a(qr4.i(ayc.o0(180, 0, sh3Var2, 2), 1.05f, 4));
        c = qr4.f(ayc.o0(300, 0, sh3Var, 2), 0.0f, 2).a(qr4.h(ayc.o0(300, 0, sh3Var, 2), 1.05f, 4));
        d = qr4.f(ayc.o0(220, 0, sh3Var, 2), 0.0f, 2);
        e = qr4.g(ayc.o0(160, 0, sh3Var, 2), 0.0f, 2);
        f = qr4.i(ayc.o0(220, 0, sh3Var, 2), 0.92f, 4).a(qr4.g(ayc.o0(220, 0, sh3Var, 2), 0.0f, 2));
        g = qr4.g(ayc.o0(250, 0, sh3Var, 2), 0.0f, 2).a(qr4.i(ayc.o0(250, 0, sh3Var, 2), 0.92f, 4));
        d35 d35Var = null;
        p32 p32Var = null;
        wnd wndVar = null;
        nxi nxiVar = null;
        h = new wr4(new lr4(d35Var, new fuf(ayc.o0(300, 0, sh3Var, 2), new le2(new mn6((byte) 29), (byte) 4)), p32Var, wndVar, nxiVar, (LinkedHashMap) null, 125)).a(qr4.f(new tji(150, 50, sh3Var), 0.0f, 2));
        i = qr4.g(ayc.o0(150, 0, sh3Var, 2), 0.0f, 2);
        j = qr4.e(0.85f, ayc.o0(150, 0, sh3Var2, 2));
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        k = new h15(new lr4((d35) objArr2, new fuf(ayc.o0(300, 0, sh3Var, 2), new le2(new x5a((byte) 0), (byte) 5)), (p32) objArr, (wnd) null, (nxi) null, (LinkedHashMap) null, 125)).a(qr4.g(ayc.o0(200, 0, sh3Var, 2), 0.0f, 2));
        l = qr4.f(new tji(300, 50, sh3Var), 0.0f, 2);
        m = qr4.e(0.85f, ayc.o0(150, 0, sh3Var2, 2));
        n = qr4.g(ayc.o0(300, 0, sh3Var, 2), 0.0f, 2);
    }

    public static h15 a(int i2) {
        h15 h15Var = f;
        if (i2 != 0) {
            return i2 != 1 ? h15Var : h15Var.a(qr4.p(new md9((byte) 29)));
        }
        return h15Var.a(qr4.p(new md9((byte) 28)));
    }
}
