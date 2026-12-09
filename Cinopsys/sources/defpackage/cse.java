package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cse {
    public final String a;
    public final int b;

    public cse(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cse)) {
            return false;
        }
        cse cseVar = (cse) obj;
        return e77.i(this.a, cseVar.a) && this.b == cseVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("ShowRating(backendId=", this.a, ", userRating=", this.b, ")");
    }
}
