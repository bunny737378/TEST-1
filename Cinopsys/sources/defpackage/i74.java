package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class i74 implements t74 {
    public static final h74 Companion = new h74();
    public final eyi a;
    public final wf5 b;

    public /* synthetic */ i74(int i, eyi eyiVar, wf5 wf5Var) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, g74.a.e());
            throw null;
        }
        this.a = eyiVar;
        this.b = wf5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i74)) {
            return false;
        }
        i74 i74Var = (i74) obj;
        return this.a == i74Var.a && this.b == i74Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.a + ", distribution=" + this.b + ')';
    }
}
