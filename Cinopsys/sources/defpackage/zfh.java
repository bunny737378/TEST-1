package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zfh {
    public static final yfh Companion = new yfh();
    public static final zj7[] d;
    public final List a;
    public final List b;
    public final List c;

    static {
        bdh bdhVar = new bdh((byte) 13);
        ip7 ip7Var = ip7.t;
        d = new zj7[]{e77.H(ip7Var, bdhVar), e77.H(ip7Var, new bdh((byte) 14)), e77.H(ip7Var, new bdh((byte) 15))};
    }

    public /* synthetic */ zfh(int i, List list, List list2, List list3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list3;
        }
    }

    public final List a() {
        return this.a;
    }

    public final List b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zfh)) {
            return false;
        }
        zfh zfhVar = (zfh) obj;
        return e77.i(this.a, zfhVar.a) && e77.i(this.b, zfhVar.b) && e77.i(this.c, zfhVar.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List list3 = this.c;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        return ee6.i(")", ee6.k("TmdbCreditsResponse(cast=", ", guestStars=", ", crew=", this.a, this.b), this.c);
    }
}
