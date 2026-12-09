package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class n74 implements t74 {
    public static final m74 Companion = new m74();
    public final wk6 a;
    public final wf5 b;

    public /* synthetic */ n74(int i, wk6 wk6Var, wf5 wf5Var) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, l74.a.e());
            throw null;
        }
        this.a = wk6Var;
        this.b = wf5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n74)) {
            return false;
        }
        n74 n74Var = (n74) obj;
        return this.a == n74Var.a && this.b == n74Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Vertical(alignment=" + this.a + ", distribution=" + this.b + ')';
    }

    public n74(wk6 wk6Var, wf5 wf5Var) {
        wk6Var.getClass();
        wf5Var.getClass();
        this.a = wk6Var;
        this.b = wf5Var;
    }
}
