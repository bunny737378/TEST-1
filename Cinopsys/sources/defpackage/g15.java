package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g15 {
    public static final f15 Companion = new f15();
    public final b15 a;

    public /* synthetic */ g15(int i, b15 b15Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = b15Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g15) && e77.i(this.a, ((g15) obj).a);
    }

    public final int hashCode() {
        b15 b15Var = this.a;
        if (b15Var == null) {
            return 0;
        }
        return b15Var.a.hashCode();
    }

    public final String toString() {
        return "ExitOffers(dismiss=" + this.a + ')';
    }
}
