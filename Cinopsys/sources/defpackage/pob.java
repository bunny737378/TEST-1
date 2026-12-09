package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pob {
    public static final oob Companion = new oob();
    public static final zj7[] m = {null, null, null, null, null, e77.H(ip7.t, new ngb(21)), null, null, null, null, null, null};
    public final int a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final Boolean l;

    public /* synthetic */ pob(int i, int i2, Integer num, String str, String str2, String str3, List list, String str4, String str5, String str6, String str7, String str8, Boolean bool) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, nob.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = list;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str6;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str7;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str8;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pob)) {
            return false;
        }
        pob pobVar = (pob) obj;
        return this.a == pobVar.a && e77.i(this.b, pobVar.b) && e77.i(this.c, pobVar.c) && e77.i(this.d, pobVar.d) && e77.i(this.e, pobVar.e) && e77.i(this.f, pobVar.f) && e77.i(this.g, pobVar.g) && e77.i(this.h, pobVar.h) && e77.i(this.i, pobVar.i) && e77.i(this.j, pobVar.j) && e77.i(this.k, pobVar.k) && e77.i(this.l, pobVar.l);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list = this.f;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.k;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.l;
        return iHashCode11 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostSeasonItem(number=");
        sb.append(this.a);
        sb.append(", rating=");
        sb.append(this.b);
        sb.append(", ratedAt=");
        tb2.A(sb, this.c, ", watchedAt=", this.d, ", collectedAt=");
        b3.x(sb, this.e, ", episodes=", this.f, ", mediaType=");
        tb2.A(sb, this.g, ", resolution=", this.h, ", hdr=");
        tb2.A(sb, this.i, ", audio=", this.j, ", audioChannels=");
        sb.append(this.k);
        sb.append(", is3d=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }

    public pob(int i, Integer num, String str, String str2, String str3, ArrayList arrayList, int i2) {
        num = (i2 & 2) != 0 ? null : num;
        str = (i2 & 4) != 0 ? null : str;
        str2 = (i2 & 8) != 0 ? null : str2;
        str3 = (i2 & 16) != 0 ? null : str3;
        arrayList = (i2 & 32) != 0 ? null : arrayList;
        this.a = i;
        this.b = num;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = arrayList;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
    }
}
