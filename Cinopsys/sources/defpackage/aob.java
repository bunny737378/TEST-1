package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class aob {
    public static final znb Companion = new znb();
    public static final zj7[] q;
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final vyh f;
    public final Integer g;
    public final Integer h;
    public final List i;
    public final List j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final Boolean p;

    static {
        ngb ngbVar = new ngb((byte) 18);
        ip7 ip7Var = ip7.t;
        q = new zj7[]{null, null, null, null, null, null, null, null, e77.H(ip7Var, ngbVar), e77.H(ip7Var, new ngb((byte) 19)), null, null, null, null, null, null};
    }

    public /* synthetic */ aob(int i, Integer num, String str, String str2, String str3, String str4, vyh vyhVar, Integer num2, Integer num3, List list, List list2, String str5, String str6, String str7, String str8, String str9, Boolean bool) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = vyhVar;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num3;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = list;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = list2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str5;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str6;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str7;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str8;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = str9;
        }
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = bool;
        }
    }

    public final vyh a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aob)) {
            return false;
        }
        aob aobVar = (aob) obj;
        return e77.i(this.a, aobVar.a) && e77.i(this.b, aobVar.b) && e77.i(this.c, aobVar.c) && e77.i(this.d, aobVar.d) && e77.i(this.e, aobVar.e) && e77.i(this.f, aobVar.f) && e77.i(this.g, aobVar.g) && e77.i(this.h, aobVar.h) && e77.i(this.i, aobVar.i) && e77.i(this.j, aobVar.j) && e77.i(this.k, aobVar.k) && e77.i(this.l, aobVar.l) && e77.i(this.m, aobVar.m) && e77.i(this.n, aobVar.n) && e77.i(this.o, aobVar.o) && e77.i(this.p, aobVar.p);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        vyh vyhVar = this.f;
        int iHashCode6 = (iHashCode5 + (vyhVar == null ? 0 : Integer.hashCode(vyhVar.a))) * 31;
        Integer num2 = this.g;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.h;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List list = this.i;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.j;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.m;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.n;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.o;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.p;
        return iHashCode15 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostMediaItem(rating=");
        sb.append(this.a);
        sb.append(", ratedAt=");
        sb.append(this.b);
        sb.append(", collectedAt=");
        tb2.A(sb, this.c, ", watchedAt=", this.d, ", listedAt=");
        sb.append(this.e);
        sb.append(", ids=");
        sb.append(this.f);
        sb.append(", number=");
        fk2.y(sb, this.g, ", season=", this.h, ", seasons=");
        b3.y(sb, this.i, ", episodes=", this.j, ", mediaType=");
        tb2.A(sb, this.k, ", resolution=", this.l, ", hdr=");
        tb2.A(sb, this.m, ", audio=", this.n, ", audioChannels=");
        sb.append(this.o);
        sb.append(", is3d=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    public aob(Integer num, String str, String str2, String str3, String str4, vyh vyhVar, ArrayList arrayList, int i) {
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 16) != 0 ? null : str4;
        arrayList = (i & 256) != 0 ? null : arrayList;
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = vyhVar;
        this.g = null;
        this.h = null;
        this.i = arrayList;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
    }
}
