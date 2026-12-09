package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ys4 {
    public static final Set a = ze0.f1(new rmg[]{rmg.q, rmg.u, rmg.x, rmg.S, rmg.U, rmg.J, rmg.G});

    public static final boolean a(rmg rmgVar) {
        rmgVar.getClass();
        return rmgVar == rmg.z || rmgVar == rmg.A || rmgVar == rmg.B || rmgVar == rmg.C;
    }

    public static final boolean b(rmg rmgVar) {
        rmgVar.getClass();
        return rmgVar == rmg.J || rmgVar == rmg.K;
    }

    public static final boolean c(rmg rmgVar) {
        rmgVar.getClass();
        return rmgVar == rmg.u || rmgVar == rmg.v || rmgVar == rmg.w;
    }

    public static final boolean d(rmg rmgVar) {
        rmgVar.getClass();
        return ze0.f1(new rmg[]{rmg.D, rmg.E, rmg.F, rmg.G, rmg.H, rmg.I, rmg.O, rmg.P, rmg.Q, rmg.R}).contains(rmgVar);
    }

    public static final boolean e(rmg rmgVar) {
        rmgVar.getClass();
        return ze0.f1(new rmg[]{rmg.L, rmg.M, rmg.N}).contains(rmgVar);
    }

    public static final boolean f(rmg rmgVar) {
        rmgVar.getClass();
        return ze0.f1(new rmg[]{rmg.a0, rmg.b0, rmg.c0}).contains(rmgVar);
    }

    public static final boolean g(rmg rmgVar) {
        rmgVar.getClass();
        return a.contains(rmgVar);
    }

    public static final boolean h(rmg rmgVar) {
        rmgVar.getClass();
        return ze0.f1(new rmg[]{rmg.X, rmg.Y, rmg.Z}).contains(rmgVar);
    }
}
