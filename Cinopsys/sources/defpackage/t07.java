package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t07 {
    public final v2 a;

    public t07(v2 v2Var) {
        v2Var.getClass();
        this.a = v2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t07) && e77.i(this.a, ((t07) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InformationData(rows=" + this.a + ")";
    }
}
