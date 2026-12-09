package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i1i {
    public static final h1i Companion = new h1i();
    public final Integer a;
    public final String b;

    public /* synthetic */ i1i(int i, String str, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1i)) {
            return false;
        }
        i1i i1iVar = (i1i) obj;
        return e77.i(this.a, i1iVar.a) && e77.i(this.b, i1iVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "TraktMetascoreRating(rating=" + this.a + ", link=" + this.b + ")";
    }
}
