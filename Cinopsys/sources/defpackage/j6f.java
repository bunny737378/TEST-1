package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j6f {
    public static final i6f Companion = new i6f();
    public final long a;
    public final String b;

    public /* synthetic */ j6f(int i, long j, String str) {
        this.a = (i & 1) == 0 ? 0L : j;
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
        if (!(obj instanceof j6f)) {
            return false;
        }
        j6f j6fVar = (j6f) obj;
        return this.a == j6fVar.a && e77.i(this.b, j6fVar.b);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "SimklCheckInResponse(id=", ", action=", this.b);
        sbJ.append(")");
        return sbJ.toString();
    }
}
