package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cs8 {
    public static final bs8 Companion = new bs8();
    public static final zj7[] d = {e77.H(ip7.t, new cl8(11)), null, null};
    public final List a;
    public final String b;
    public final boolean c;

    public /* synthetic */ cs8(int i, String str, List list, boolean z) {
        this.a = (i & 1) == 0 ? mp4.q : list;
        this.b = (i & 2) == 0 ? null : str;
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z;
        }
    }

    public final boolean a() {
        return this.c;
    }

    public final List b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cs8)) {
            return false;
        }
        cs8 cs8Var = (cs8) obj;
        return e77.i(this.a, cs8Var.a) && e77.i(this.b, cs8Var.b) && this.c == cs8Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistFollowPage(items=");
        sb.append(this.a);
        sb.append(", nextCursor=");
        sb.append(this.b);
        sb.append(", hasMore=");
        return lra.r(sb, this.c, ")");
    }
}
