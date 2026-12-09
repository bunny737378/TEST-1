package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f3f {
    public static final e3f Companion = new e3f();
    public final String a;
    public final Long b;
    public final String c;

    public /* synthetic */ f3f(int i, Long l, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public final Long a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f3f)) {
            return false;
        }
        f3f f3fVar = (f3f) obj;
        return e77.i(this.a, f3fVar.a) && e77.i(this.b, f3fVar.b) && e77.i(this.c, f3fVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklAddStatusResponse(animeType=");
        sb.append(this.a);
        sb.append(", rewatchId=");
        sb.append(this.b);
        sb.append(", rewatchStatus=");
        return tb2.q(sb, this.c, ")");
    }
}
