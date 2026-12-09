package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ns8 {
    public static final ms8 Companion = new ms8();
    public static final zj7[] d = {e77.H(ip7.t, new cl8(12)), null, null};
    public final List a;
    public final qs8 b;
    public final Integer c;

    public /* synthetic */ ns8(int i, List list, qs8 qs8Var, Integer num) {
        this.a = (i & 1) == 0 ? mp4.q : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = qs8Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns8)) {
            return false;
        }
        ns8 ns8Var = (ns8) obj;
        return e77.i(this.a, ns8Var.a) && e77.i(this.b, ns8Var.b) && e77.i(this.c, ns8Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        qs8 qs8Var = this.b;
        int iHashCode2 = (iHashCode + (qs8Var == null ? 0 : qs8Var.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistFollowingActivityPage(items=");
        sb.append(this.a);
        sb.append(", pagination=");
        sb.append(this.b);
        sb.append(", retentionDays=");
        return fk2.n(sb, this.c, ")");
    }
}
