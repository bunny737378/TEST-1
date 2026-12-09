package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class n33 {
    public final Executor a;
    public final ay3 b;
    public final Executor c;
    public final dvg d;
    public final qt e;
    public final p26 f;
    public final xw2 g;

    public n33(p26 p26Var) {
        ay3 ay3Var = xc4.a;
        byte b = 1;
        this.a = e77.k(ay3Var.i0(Math.max(1, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4))));
        this.b = ay3Var;
        this.c = e77.k(ay3Var);
        this.d = new dvg((byte) 1);
        qt qtVar = (uc0) p26Var.t;
        this.e = qtVar == null ? xy3.i : qtVar;
        this.f = new p26((byte) 10);
        this.g = new xw2(b);
    }
}
