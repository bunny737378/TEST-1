package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wc6 {
    public static final vc6 Companion = new vc6();
    public final cc6 a;
    public final be6 b;

    public /* synthetic */ wc6(int i, cc6 cc6Var, be6 be6Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = cc6Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = be6Var;
        }
    }

    public final cc6 a() {
        return this.a;
    }

    public final be6 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc6)) {
            return false;
        }
        wc6 wc6Var = (wc6) obj;
        return e77.i(this.a, wc6Var.a) && e77.i(this.b, wc6Var.b);
    }

    public final int hashCode() {
        cc6 cc6Var = this.a;
        int iHashCode = (cc6Var == null ? 0 : cc6Var.hashCode()) * 31;
        be6 be6Var = this.b;
        return iHashCode + (be6Var != null ? be6Var.hashCode() : 0);
    }

    public final String toString() {
        return "HiddenItemsAddedResponse(added=" + this.a + ", notFound=" + this.b + ")";
    }
}
