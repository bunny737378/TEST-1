package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ja5 {
    public final boolean a;
    public final Integer b;

    public ja5(boolean z, Integer num) {
        this.a = z;
        this.b = num;
    }

    public final Integer a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ja5)) {
            return false;
        }
        ja5 ja5Var = (ja5) obj;
        return this.a == ja5Var.a && this.b.equals(ja5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FetchOutcome(success=" + this.a + ", httpCode=" + this.b + ")";
    }
}
