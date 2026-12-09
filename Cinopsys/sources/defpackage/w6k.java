package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w6k {
    public final String a;
    public final long b;
    public final String c;
    public final String d;

    public w6k(long j, String str, String str2, String str3) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
    }

    public final long a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w6k)) {
            return false;
        }
        w6k w6kVar = (w6k) obj;
        return this.a.equals(w6kVar.a) && this.b == w6kVar.b && this.c.equals(w6kVar.c) && e77.i(this.d, w6kVar.d);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.d(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrWritePlay(type=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        tb2.A(sb, ", playId=", this.c, ", watchedAt=", this.d);
        sb.append(")");
        return sb.toString();
    }
}
