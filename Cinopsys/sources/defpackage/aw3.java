package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aw3 extends iw3 {
    public final String a;
    public final boolean b;

    public aw3(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aw3)) {
            return false;
        }
        aw3 aw3Var = (aw3) obj;
        return e77.i(this.a, aw3Var.a) && this.b == aw3Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MovieDetail(backendId=" + this.a + ", isAnime=" + this.b + ")";
    }

    public /* synthetic */ aw3(String str) {
        this(str, false);
    }
}
