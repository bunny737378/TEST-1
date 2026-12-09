package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class re7 {
    public static final qe7 Companion = new qe7();
    public final ue7 a;
    public final ue7 b;

    public /* synthetic */ re7(int i, ue7 ue7Var, ue7 ue7Var2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = ue7Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = ue7Var2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re7)) {
            return false;
        }
        re7 re7Var = (re7) obj;
        return e77.i(this.a, re7Var.a) && e77.i(this.b, re7Var.b);
    }

    public final int hashCode() {
        ue7 ue7Var = this.a;
        int iHashCode = (ue7Var == null ? 0 : ue7Var.hashCode()) * 31;
        ue7 ue7Var2 = this.b;
        return iHashCode + (ue7Var2 != null ? ue7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "KlipyGifFormats(gif=" + this.a + ", webp=" + this.b + ")";
    }
}
