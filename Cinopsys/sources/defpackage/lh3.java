package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lh3 implements kgi {
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public lh3(int i) {
        this.b = i;
        if (i > 0) {
            return;
        }
        ds.i("durationMillis must be > 0.");
        throw null;
    }

    @Override // defpackage.kgi
    public final pgi a(pv6 pv6Var) {
        if (pv6Var instanceof lfg) {
            return ((lfg) pv6Var).c == bo3.q ? new wca(pv6Var) : new mh3(pv6Var, this.b);
        }
        return new wca(pv6Var);
    }
}
