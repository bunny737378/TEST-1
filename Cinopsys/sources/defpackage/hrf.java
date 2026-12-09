package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hrf {
    public static final grf Companion = new grf();
    public static final zj7[] g = {null, null, null, null, null, e77.H(ip7.t, new anf(3))};
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final Integer e;
    public final List f;

    public /* synthetic */ hrf(int i, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list;
        }
    }

    public final List a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hrf)) {
            return false;
        }
        hrf hrfVar = (hrf) obj;
        return e77.i(this.a, hrfVar.a) && e77.i(this.b, hrfVar.b) && e77.i(this.c, hrfVar.c) && e77.i(this.d, hrfVar.d) && e77.i(this.e, hrfVar.e) && e77.i(this.f, hrfVar.f);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.d;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.e;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        List list = this.f;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = bvc.m("SimklWriteAddedCounts(movies=", this.a, ", shows=", this.b, ", episodes=");
        fk2.y(sbM, this.c, ", rewatches=", this.d, ", rewatchEpisodes=");
        sbM.append(this.e);
        sbM.append(", statuses=");
        sbM.append(this.f);
        sbM.append(")");
        return sbM.toString();
    }
}
