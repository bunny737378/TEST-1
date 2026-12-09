package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b1f {
    public final String a;
    public final int b;

    public b1f(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1f)) {
            return false;
        }
        b1f b1fVar = (b1f) obj;
        return e77.i(this.a, b1fVar.a) && this.b == b1fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("ShowSeasonKey(showBackendId=", this.a, ", seasonNumber=", this.b, ")");
    }
}
