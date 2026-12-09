package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mh3 implements pgi {
    public final pv6 a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public mh3(pv6 pv6Var, int i) {
        this.a = pv6Var;
        this.b = i;
        if (i > 0) {
            return;
        }
        ds.i("durationMillis must be > 0.");
        throw null;
    }

    @Override // defpackage.pgi
    public final void a() {
        pv6 pv6Var = this.a;
        if (pv6Var.a() != null) {
            vbd.i();
            return;
        }
        boolean z = pv6Var instanceof lfg;
        ih3 ih3Var = new ih3(null, null, pv6Var.b().n, this.b, (z && ((lfg) pv6Var).g) ? false : true);
        if (z) {
            qgl.j(ih3Var);
        } else if (pv6Var instanceof by4) {
            qgl.j(ih3Var);
        } else {
            qp3.c();
        }
    }
}
