package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vlf {
    public final String a;
    public final long b;

    public vlf(String str, long j) {
        str.getClass();
        this.a = str;
        this.b = j;
    }

    public final long a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vlf)) {
            return false;
        }
        vlf vlfVar = (vlf) obj;
        return e77.i(this.a, vlfVar.a) && this.b == vlfVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "EpKey(showBackendId=" + this.a + ", rewatchId=" + this.b + ")";
    }
}
