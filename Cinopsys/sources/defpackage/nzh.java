package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class nzh {
    public static final mzh Companion = new mzh();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final Boolean f;
    public final Boolean g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final xzh o;
    public final oei p;
    public final a0i q;

    public /* synthetic */ nzh(int i, String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, Integer num, Integer num2, Integer num3, xzh xzhVar, oei oeiVar, a0i a0iVar) {
        if (16385 != (i & 16385)) {
            n7b.c0(i, 16385, lzh.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = bool2;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str8;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str9;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = num;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = num2;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = num3;
        }
        this.o = xzhVar;
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = oeiVar;
        }
        if ((i & 65536) == 0) {
            this.q = null;
        } else {
            this.q = a0iVar;
        }
    }

    public final List a() {
        List list;
        a0i a0iVar = this.q;
        if (a0iVar == null || (list = a0iVar.a) == null) {
            return mp4.q;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add("https://" + ((String) it.next()));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nzh)) {
            return false;
        }
        nzh nzhVar = (nzh) obj;
        return e77.i(this.a, nzhVar.a) && e77.i(this.b, nzhVar.b) && e77.i(this.c, nzhVar.c) && e77.i(this.d, nzhVar.d) && e77.i(this.e, nzhVar.e) && e77.i(this.f, nzhVar.f) && e77.i(this.g, nzhVar.g) && e77.i(this.h, nzhVar.h) && e77.i(this.i, nzhVar.i) && e77.i(this.j, nzhVar.j) && e77.i(this.k, nzhVar.k) && e77.i(this.l, nzhVar.l) && e77.i(this.m, nzhVar.m) && e77.i(this.n, nzhVar.n) && e77.i(this.o, nzhVar.o) && e77.i(this.p, nzhVar.p) && e77.i(this.q, nzhVar.q);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.g;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.k;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.l;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.m;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.n;
        int iHashCode14 = (this.o.hashCode() + ((iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31)) * 31;
        oei oeiVar = this.p;
        int iHashCode15 = (iHashCode14 + (oeiVar == null ? 0 : oeiVar.hashCode())) * 31;
        a0i a0iVar = this.q;
        return iHashCode15 + (a0iVar != null ? a0iVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktList(name=", this.a, ", description=", this.b, ", privacy=");
        tb2.A(sbT, this.c, ", shareLink=", this.d, ", type=");
        sbT.append(this.e);
        sbT.append(", displayNumbers=");
        sbT.append(this.f);
        sbT.append(", allowComments=");
        sbT.append(this.g);
        sbT.append(", sortBy=");
        sbT.append(this.h);
        sbT.append(", sortHow=");
        tb2.A(sbT, this.i, ", createdAt=", this.j, ", updatedAt=");
        b3.v(this.l, this.k, ", itemCount=", ", commentCount=", sbT);
        fk2.y(sbT, this.m, ", likes=", this.n, ", ids=");
        sbT.append(this.o);
        sbT.append(", user=");
        sbT.append(this.p);
        sbT.append(", images=");
        sbT.append(this.q);
        sbT.append(")");
        return sbT.toString();
    }
}
