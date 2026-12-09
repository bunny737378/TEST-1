package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m4i {
    public static final l4i Companion = new l4i();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Boolean e;
    public final Boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final int k;
    public final Integer l;
    public final Integer m;
    public final xzh n;
    public final a0i o;
    public final j0i p;

    public /* synthetic */ m4i(int i, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, String str5, String str6, String str7, String str8, int i2, Integer num, Integer num2, xzh xzhVar, a0i a0iVar, j0i j0iVar) {
        if (8193 != (i & 8193)) {
            n7b.c0(i, 8193, k4i.a.e());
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
            this.e = bool;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = bool2;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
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
            this.k = 0;
        } else {
            this.k = i2;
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
        this.n = xzhVar;
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = a0iVar;
        }
        if ((i & 32768) == 0) {
            this.p = null;
        } else {
            this.p = j0iVar;
        }
    }

    public final Boolean a() {
        return this.f;
    }

    public final String b() {
        return this.i;
    }

    public final String c() {
        return this.b;
    }

    public final Boolean d() {
        return this.e;
    }

    public final xzh e() {
        return this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m4i)) {
            return false;
        }
        m4i m4iVar = (m4i) obj;
        return e77.i(this.a, m4iVar.a) && e77.i(this.b, m4iVar.b) && e77.i(this.c, m4iVar.c) && e77.i(this.d, m4iVar.d) && e77.i(this.e, m4iVar.e) && e77.i(this.f, m4iVar.f) && e77.i(this.g, m4iVar.g) && e77.i(this.h, m4iVar.h) && e77.i(this.i, m4iVar.i) && e77.i(this.j, m4iVar.j) && this.k == m4iVar.k && e77.i(this.l, m4iVar.l) && e77.i(this.m, m4iVar.m) && e77.i(this.n, m4iVar.n) && e77.i(this.o, m4iVar.o) && e77.i(this.p, m4iVar.p);
    }

    public final int f() {
        return this.k;
    }

    public final Integer g() {
        return this.m;
    }

    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.e;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iB = bjb.b(this.k, (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31, 31);
        Integer num = this.l;
        int iHashCode10 = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.m;
        int iHashCode11 = (this.n.hashCode() + ((iHashCode10 + (num2 == null ? 0 : num2.hashCode())) * 31)) * 31;
        a0i a0iVar = this.o;
        int iHashCode12 = (iHashCode11 + (a0iVar == null ? 0 : a0iVar.hashCode())) * 31;
        j0i j0iVar = this.p;
        return iHashCode12 + (j0iVar != null ? j0iVar.hashCode() : 0);
    }

    public final List i() {
        List list;
        a0i a0iVar = this.o;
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

    public final String j() {
        return this.c;
    }

    public final String k() {
        return this.d;
    }

    public final String l() {
        return this.g;
    }

    public final String m() {
        return this.h;
    }

    public final String n() {
        return this.j;
    }

    public final j0i o() {
        return this.p;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("TraktPersonalList(name=", this.a, ", description=", this.b, ", privacy=");
        tb2.A(sbT, this.c, ", shareLink=", this.d, ", displayNumbers=");
        sbT.append(this.e);
        sbT.append(", allowComments=");
        sbT.append(this.f);
        sbT.append(", sortBy=");
        tb2.A(sbT, this.g, ", sortHow=", this.h, ", createdAt=");
        tb2.A(sbT, this.i, ", updatedAt=", this.j, ", itemCount=");
        sbT.append(this.k);
        sbT.append(", commentCount=");
        sbT.append(this.l);
        sbT.append(", likes=");
        sbT.append(this.m);
        sbT.append(", ids=");
        sbT.append(this.n);
        sbT.append(", images=");
        sbT.append(this.o);
        sbT.append(", user=");
        sbT.append(this.p);
        sbT.append(")");
        return sbT.toString();
    }
}
