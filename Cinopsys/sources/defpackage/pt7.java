package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pt7 {
    public static final ot7 Companion = new ot7();
    public final String a;
    public final String b;
    public final nzh c;

    public /* synthetic */ pt7(int i, String str, String str2, nzh nzhVar) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, nt7.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = nzhVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt7)) {
            return false;
        }
        pt7 pt7Var = (pt7) obj;
        return e77.i(this.a, pt7Var.a) && e77.i(this.b, pt7Var.b) && e77.i(this.c, pt7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("LikedListWrapper(likedAt=", this.a, ", type=", this.b, ", list=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
