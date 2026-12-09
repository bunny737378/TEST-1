package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n0k {
    public static final m0k Companion = new m0k();
    public final qaj a;

    public /* synthetic */ n0k(int i, qaj qajVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = qajVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n0k) && e77.i(this.a, ((n0k) obj).a);
    }

    public final int hashCode() {
        qaj qajVar = this.a;
        if (qajVar == null) {
            return 0;
        }
        return qajVar.hashCode();
    }

    public final String toString() {
        return "WetrakrSourceRating(audience=" + this.a + ")";
    }
}
