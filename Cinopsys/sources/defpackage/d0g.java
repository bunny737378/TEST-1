package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d0g {
    public final List a;
    public final b3b b;
    public final String c;
    public final boolean d;

    public d0g(List list, b3b b3bVar, String str, int i) {
        list = (i & 1) != 0 ? mp4.q : list;
        b3bVar = (i & 2) != 0 ? null : b3bVar;
        str = (i & 4) != 0 ? null : str;
        boolean z = (i & 8) == 0;
        this.a = list;
        this.b = b3bVar;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0g)) {
            return false;
        }
        d0g d0gVar = (d0g) obj;
        return this.a.equals(d0gVar.a) && e77.i(this.b, d0gVar.b) && e77.i(this.c, d0gVar.c) && this.d == d0gVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        b3b b3bVar = this.b;
        int iHashCode2 = (iHashCode + (b3bVar == null ? 0 : b3bVar.hashCode())) * 31;
        String str = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "SocialListResult(items=" + this.a + ", pagination=" + this.b + ", error=" + this.c + ", hidden=" + this.d + ")";
    }
}
