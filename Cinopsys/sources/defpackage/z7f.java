package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class z7f {
    public static final y7f Companion = new y7f();
    public final long a;
    public final String b;
    public final String c;
    public final fbf d;
    public final String e;
    public final String f;
    public final String g;
    public final Boolean h;
    public final cbf i;
    public final String j;
    public final String k;
    public final String l;
    public final wa7 m;
    public final wa7 n;

    public /* synthetic */ z7f(int i, long j, String str, String str2, fbf fbfVar, String str3, String str4, String str5, Boolean bool, cbf cbfVar, String str6, String str7, String str8, wa7 wa7Var, wa7 wa7Var2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, x7f.a.e());
            throw null;
        }
        this.a = j;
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
            this.d = fbfVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str5;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = bool;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = cbfVar;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str6;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str7;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str8;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = wa7Var;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = wa7Var2;
        }
    }

    public final cbf a() {
        return this.i;
    }

    public final String b() {
        return this.k;
    }

    public final fbf c() {
        return this.d;
    }

    public final Boolean d() {
        return this.h;
    }

    public final long e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z7f)) {
            return false;
        }
        z7f z7fVar = (z7f) obj;
        return this.a == z7fVar.a && e77.i(this.b, z7fVar.b) && e77.i(this.c, z7fVar.c) && e77.i(this.d, z7fVar.d) && e77.i(this.e, z7fVar.e) && e77.i(this.f, z7fVar.f) && e77.i(this.g, z7fVar.g) && e77.i(this.h, z7fVar.h) && e77.i(this.i, z7fVar.i) && e77.i(this.j, z7fVar.j) && e77.i(this.k, z7fVar.k) && e77.i(this.l, z7fVar.l) && e77.i(this.m, z7fVar.m) && e77.i(this.n, z7fVar.n);
    }

    public final String f() {
        return this.g;
    }

    public final String g() {
        return this.b;
    }

    public final HashSet h() {
        wa7 wa7Var = this.n;
        Iterable<wa7> iterable = wa7Var instanceof ja7 ? (ja7) wa7Var : null;
        if (iterable == null) {
            iterable = mp4.q;
        }
        HashSet hashSet = new HashSet();
        for (wa7 wa7Var2 : iterable) {
            zb7 zb7Var = wa7Var2 instanceof zb7 ? (zb7) wa7Var2 : null;
            String strE = zb7Var != null ? xa7.e(zb7Var) : null;
            if (strE != null) {
                hashSet.add(strE);
            }
        }
        return hashSet;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        fbf fbfVar = this.d;
        int iHashCode4 = (iHashCode3 + (fbfVar == null ? 0 : fbfVar.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        cbf cbfVar = this.i;
        int iHashCode9 = (iHashCode8 + (cbfVar == null ? 0 : cbfVar.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.k;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.l;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        wa7 wa7Var = this.m;
        int iHashCode13 = (iHashCode12 + (wa7Var == null ? 0 : wa7Var.hashCode())) * 31;
        wa7 wa7Var2 = this.n;
        return iHashCode13 + (wa7Var2 != null ? wa7Var2.hashCode() : 0);
    }

    public final String i() {
        return this.e;
    }

    public final String j() {
        return this.c;
    }

    public final String k() {
        return this.f;
    }

    public final String l() {
        return this.j;
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "SimklCustomList(id=", ", name=", this.b);
        sbJ.append(", slug=");
        sbJ.append(this.c);
        sbJ.append(", description=");
        sbJ.append(this.d);
        tb2.A(sbJ, ", privacy=", this.e, ", type=", this.f);
        sbJ.append(", mediaType=");
        sbJ.append(this.g);
        sbJ.append(", displayNumber=");
        sbJ.append(this.h);
        sbJ.append(", counts=");
        sbJ.append(this.i);
        sbJ.append(", updatedAt=");
        sbJ.append(this.j);
        tb2.A(sbJ, ", createdAt=", this.k, ", role=", this.l);
        sbJ.append(", user=");
        sbJ.append(this.m);
        sbJ.append(", permissions=");
        sbJ.append(this.n);
        sbJ.append(")");
        return sbJ.toString();
    }
}
