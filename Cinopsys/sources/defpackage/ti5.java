package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ti5 {
    public final void a(sa9 sa9Var, sa9 sa9Var2, long j) {
        long jC0 = xg7.c0(j, qi7.q);
        if (sa9Var != null) {
            int iU = sa9Var.u(g63.g(jC0));
            new k47(k47.a(iU, sa9Var.e0(iU)));
        }
        if (sa9Var2 != null) {
            int iU2 = sa9Var2.u(g63.g(jC0));
            new k47(k47.a(iU2, sa9Var2.e0(iU2)));
        }
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ti5);
    }

    public final int hashCode() {
        return si5.q.hashCode() * 961;
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + si5.q + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
