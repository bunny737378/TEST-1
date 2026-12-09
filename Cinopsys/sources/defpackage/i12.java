package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i12 implements uc2 {
    public static final h12 Companion = new h12();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new rq1(9))};
    public final String a;
    public final Integer b;
    public final wh9 c;

    public /* synthetic */ i12(int i, String str, Integer num, wh9 wh9Var) {
        this.a = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = wh9Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i12)) {
            return false;
        }
        i12 i12Var = (i12) obj;
        return e77.i(this.a, i12Var.a) && e77.i(this.b, i12Var.b) && this.c == i12Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        wh9 wh9Var = this.c;
        return iHashCode2 + (wh9Var != null ? wh9Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("CastCrewKey(title=", this.a, ", tmdbId=", this.b, ", mediaType=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }

    public i12(wh9 wh9Var, Integer num, String str) {
        this.a = str;
        this.b = num;
        this.c = wh9Var;
    }
}
