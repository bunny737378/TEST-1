package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cw3 extends iw3 {
    public final String a;
    public final Integer b;

    public cw3(String str, Integer num, int i) {
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? null : num;
        this.a = str;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cw3)) {
            return false;
        }
        cw3 cw3Var = (cw3) obj;
        return e77.i(this.a, cw3Var.a) && e77.i(this.b, cw3Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "PersonDetail(backendId=" + this.a + ", tmdbPersonId=" + this.b + ")";
    }
}
