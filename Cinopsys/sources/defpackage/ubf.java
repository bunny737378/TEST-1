package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ubf {
    public static final tbf Companion = new tbf();
    public final dcf a;

    public /* synthetic */ ubf(int i, dcf dcfVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = dcfVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ubf) && e77.i(this.a, ((ubf) obj).a);
    }

    public final int hashCode() {
        dcf dcfVar = this.a;
        if (dcfVar == null) {
            return 0;
        }
        return dcfVar.hashCode();
    }

    public final String toString() {
        return "SimklListItemRatings(simkl=" + this.a + ")";
    }
}
