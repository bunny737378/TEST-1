package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class v6k {
    public static final u6k Companion = new u6k();
    public static final zj7[] i = {null, null, null, null, null, null, null, e77.H(ip7.t, new o2k((byte) 12))};
    public final Long a;
    public final String b;
    public final String c;
    public final Boolean d;
    public final Double e;
    public final String f;
    public final String g;
    public final List h;

    public /* synthetic */ v6k(int i2, Long l, String str, String str2, Boolean bool, Double d, String str3, String str4, List list) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = bool;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = d;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6k)) {
            return false;
        }
        v6k v6kVar = (v6k) obj;
        return e77.i(this.a, v6kVar.a) && e77.i(this.b, v6kVar.b) && e77.i(this.c, v6kVar.c) && e77.i(this.d, v6kVar.d) && e77.i(this.e, v6kVar.e) && e77.i(this.f, v6kVar.f) && e77.i(this.g, v6kVar.g) && e77.i(this.h, v6kVar.h);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d = this.e;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List list = this.h;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = bvc.n("WetrakrWriteItem(id=", this.a, ", status=", this.b, ", trackedAt=");
        sbN.append(this.c);
        sbN.append(", trackedAtUnknown=");
        sbN.append(this.d);
        sbN.append(", rating=");
        sbN.append(this.e);
        sbN.append(", ratedAt=");
        sbN.append(this.f);
        sbN.append(", text=");
        sbN.append(this.g);
        sbN.append(", seasons=");
        sbN.append(this.h);
        sbN.append(")");
        return sbN.toString();
    }

    public v6k(Long l, String str, String str2, Double d, String str3, String str4, ArrayList arrayList, int i2) {
        Boolean bool = Boolean.TRUE;
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        bool = (i2 & 8) != 0 ? null : bool;
        d = (i2 & 16) != 0 ? null : d;
        str3 = (i2 & 32) != 0 ? null : str3;
        str4 = (i2 & 64) != 0 ? null : str4;
        arrayList = (i2 & 128) != 0 ? null : arrayList;
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = bool;
        this.e = d;
        this.f = str3;
        this.g = str4;
        this.h = arrayList;
    }
}
