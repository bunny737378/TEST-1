package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class snk extends Exception {
    public final x43 q;

    public snk(x43 x43Var) {
        ual.j("ResolvableConnectionException can only be created with a connection result containing a resolution.", (x43Var.t == 0 || x43Var.u == null) ? false : true);
        this.q = x43Var;
    }
}
