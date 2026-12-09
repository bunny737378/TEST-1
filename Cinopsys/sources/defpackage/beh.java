package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class beh {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;

    public beh(String str, boolean z, String str2, String str3, int i, int i2, int i3) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = i2;
        this.g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof beh)) {
            return false;
        }
        beh behVar = (beh) obj;
        return e77.i(this.a, behVar.a) && this.b == behVar.b && e77.i(this.c, behVar.c) && e77.i(this.d, behVar.d) && this.e == behVar.e && this.f == behVar.f && this.g == behVar.g;
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return Integer.hashCode(this.g) + bjb.b(this.f, bjb.b(this.e, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TitleWatchTime(backendId=");
        sb.append(this.a);
        sb.append(", isMovie=");
        sb.append(this.b);
        sb.append(", title=");
        tb2.A(sb, this.c, ", posterUrl=", this.d, ", episodes=");
        lra.B(sb, this.e, ", plays=", this.f, ", minutes=");
        return bjb.r(sb, this.g, ")");
    }
}
