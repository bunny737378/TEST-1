package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yqf {
    public static final xqf Companion = new xqf();
    public final String a;
    public final long b;

    public /* synthetic */ yqf(int i, long j, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, wqf.a.e());
            throw null;
        }
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yqf)) {
            return false;
        }
        yqf yqfVar = (yqf) obj;
        return e77.i(this.a, yqfVar.a) && this.b == yqfVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SimklWatchedQuery(type=" + this.a + ", simkl=" + this.b + ")";
    }

    public yqf(String str, long j) {
        this.a = str;
        this.b = j;
    }
}
