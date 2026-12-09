package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ekh {
    public static final dkh Companion = new dkh();
    public static final zj7[] e = {null, e77.H(ip7.t, new sjh(4)), null, null};
    public final Integer a;
    public final List b;
    public final Integer c;
    public final Integer d;

    public /* synthetic */ ekh(int i, Integer num, List list, Integer num2, Integer num3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = mp4.q;
        } else {
            this.b = list;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num3;
        }
    }

    public final Integer a() {
        return this.a;
    }

    public final List b() {
        return this.b;
    }

    public final Integer c() {
        return this.c;
    }

    public final Integer d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ekh)) {
            return false;
        }
        ekh ekhVar = (ekh) obj;
        return e77.i(this.a, ekhVar.a) && e77.i(this.b, ekhVar.b) && e77.i(this.c, ekhVar.c) && e77.i(this.d, ekhVar.d);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iF = bjb.f((num == null ? 0 : num.hashCode()) * 31, 31, this.b);
        Integer num2 = this.c;
        int iHashCode = (iF + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        return iHashCode + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TmdbPagedMovieResults(page=");
        sb.append(this.a);
        sb.append(", results=");
        sb.append(this.b);
        sb.append(", totalPages=");
        return fk2.o(sb, this.c, ", totalResults=", this.d, ")");
    }
}
