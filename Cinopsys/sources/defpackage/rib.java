package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class rib {
    public static final long a = wl2.c(0.6f, -72057594037927936L);
    public static final /* synthetic */ int b = 0;

    public static final void a(String str, bw6 bw6Var, ev6 ev6Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        ev6Var.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1584100167);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.e(bw6Var.ordinal()) ? 32 : 16) | (uu5Var.i(ev6Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(ev6Var);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new b4b(0.0f);
                uu5Var.t0(objT2);
            }
            h8e.h(et5Var, new v64(true, true, false, false), ul8.N(-613813886, new qib(bw6Var, et5Var, gt5Var, e4aVar, v8k.c(uu5Var) / n7b.Y(uu5Var), str, (b4b) objT2, (byte) 0), uu5Var), uu5Var, ((i2 >> 9) & 14) | 432);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(str, bw6Var, ev6Var, et5Var, gt5Var, i);
        }
    }
}
