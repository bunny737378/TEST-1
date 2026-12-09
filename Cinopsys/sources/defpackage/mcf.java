package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mcf {
    public static final lcf Companion = new lcf();
    public static final zj7[] g;
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final List e;
    public final List f;

    static {
        b4f b4fVar = new b4f((byte) 17);
        ip7 ip7Var = ip7.t;
        g = new zj7[]{null, null, null, null, e77.H(ip7Var, b4fVar), e77.H(ip7Var, new b4f((byte) 18))};
    }

    public /* synthetic */ mcf(int i, Integer num, Integer num2, Integer num3, Integer num4, List list, List list2) {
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
            this.e = list;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list2;
        }
    }

    public final List a() {
        return this.e;
    }

    public final List b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mcf)) {
            return false;
        }
        mcf mcfVar = (mcf) obj;
        return e77.i(this.a, mcfVar.a) && e77.i(this.b, mcfVar.b) && e77.i(this.c, mcfVar.c) && e77.i(this.d, mcfVar.d) && e77.i(this.e, mcfVar.e) && e77.i(this.f, mcfVar.f);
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
        List list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = bvc.m("SimklListItemsResponse(added=", this.a, ", updated=", this.b, ", existing=");
        fk2.y(sbM, this.c, ", deleted=", this.d, ", notFound=");
        sbM.append(this.e);
        sbM.append(", wrongType=");
        sbM.append(this.f);
        sbM.append(")");
        return sbM.toString();
    }
}
