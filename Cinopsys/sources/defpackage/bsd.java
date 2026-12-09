package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bsd implements isd {
    public final qh9 a;

    public bsd(qh9 qh9Var) {
        this.a = qh9Var;
    }

    public final qh9 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bsd) && e77.i(this.a, ((bsd) obj).a);
    }

    public final int hashCode() {
        qh9 qh9Var = this.a;
        if (qh9Var == null) {
            return 0;
        }
        return qh9Var.hashCode();
    }

    public final String toString() {
        return "OnResultTap(summary=" + this.a + ")";
    }
}
