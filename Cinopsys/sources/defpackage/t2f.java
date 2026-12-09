package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t2f {
    public static final s2f Companion = new s2f();
    public final long a;
    public final String b;

    public /* synthetic */ t2f(int i, long j, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, r2f.a.e());
            throw null;
        }
        this.a = j;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final long a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t2f)) {
            return false;
        }
        t2f t2fVar = (t2f) obj;
        return this.a == t2fVar.a && e77.i(this.b, t2fVar.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "SimklAccount(id=", ", type=", this.b);
        sbJ.append(")");
        return sbJ.toString();
    }
}
