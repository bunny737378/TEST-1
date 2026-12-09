package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a4i {
    public static final z3i Companion = new z3i();
    public static final zj7[] e = {e77.H(ip7.t, new u3i(3)), null, null, null};
    public final List a;
    public final Integer b;
    public final Boolean c;
    public final hai d;

    public /* synthetic */ a4i(int i, List list, Integer num, Boolean bool, hai haiVar) {
        if (8 != (i & 8)) {
            n7b.c0(i, 8, y3i.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bool;
        }
        this.d = haiVar;
    }

    public final List a() {
        return this.a;
    }

    public final Integer b() {
        return this.b;
    }

    public final hai c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4i)) {
            return false;
        }
        a4i a4iVar = (a4i) obj;
        return e77.i(this.a, a4iVar.a) && e77.i(this.b, a4iVar.b) && e77.i(this.c, a4iVar.c) && e77.i(this.d, a4iVar.d);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.c;
        return this.d.hashCode() + ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TraktPersonShowCastCredit(characters=" + this.a + ", episodeCount=" + this.b + ", seriesRegular=" + this.c + ", show=" + this.d + ")";
    }
}
