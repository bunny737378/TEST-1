package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o9f {
    public static final n9f Companion = new n9f();
    public final Integer a;
    public final Integer b;
    public final String c;
    public final String d;
    public final String e;
    public final Integer f;
    public final Integer g;
    public final String h;
    public final String i;
    public final iqf j;
    public final xaf k;
    public final v9f l;

    public /* synthetic */ o9f(int i, Integer num, Integer num2, String str, String str2, String str3, Integer num3, Integer num4, String str4, String str5, iqf iqfVar, xaf xafVar, v9f v9fVar) {
        if (1024 != (i & 1024)) {
            n7b.c0(i, 1024, m9f.a.e());
            throw null;
        }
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
            this.f = num3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = num4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str4;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str5;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = iqfVar;
        }
        this.k = xafVar;
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = v9fVar;
        }
    }

    public static o9f a(o9f o9fVar, Integer num) {
        Integer num2 = o9fVar.a;
        String str = o9fVar.c;
        String str2 = o9fVar.d;
        String str3 = o9fVar.e;
        Integer num3 = o9fVar.f;
        Integer num4 = o9fVar.g;
        String str4 = o9fVar.h;
        String str5 = o9fVar.i;
        iqf iqfVar = o9fVar.j;
        xaf xafVar = o9fVar.k;
        v9f v9fVar = o9fVar.l;
        xafVar.getClass();
        return new o9f(num2, num, str, str2, str3, num3, num4, str4, str5, iqfVar, xafVar, v9fVar);
    }

    public final String b() {
        return this.e;
    }

    public final Integer c() {
        return this.a;
    }

    public final xaf d() {
        return this.k;
    }

    public final String e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o9f)) {
            return false;
        }
        o9f o9fVar = (o9f) obj;
        return e77.i(this.a, o9fVar.a) && e77.i(this.b, o9fVar.b) && e77.i(this.c, o9fVar.c) && e77.i(this.d, o9fVar.d) && e77.i(this.e, o9fVar.e) && e77.i(this.f, o9fVar.f) && e77.i(this.g, o9fVar.g) && e77.i(this.h, o9fVar.h) && e77.i(this.i, o9fVar.i) && e77.i(this.j, o9fVar.j) && e77.i(this.k, o9fVar.k) && e77.i(this.l, o9fVar.l);
    }

    public final String f() {
        return this.h;
    }

    public final iqf g() {
        return this.j;
    }

    public final Integer h() {
        return this.f;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        iqf iqfVar = this.j;
        int iHashCode10 = (this.k.hashCode() + ((iHashCode9 + (iqfVar == null ? 0 : iqfVar.hashCode())) * 31)) * 31;
        v9f v9fVar = this.l;
        return iHashCode10 + (v9fVar != null ? v9fVar.hashCode() : 0);
    }

    public final Integer i() {
        return this.b;
    }

    public final String j() {
        return this.d;
    }

    public final String k() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sbM = bvc.m("SimklEpisodeDetailDto(episode=", this.a, ", season=", this.b, ", type=");
        tb2.A(sbM, this.c, ", title=", this.d, ", date=");
        b3.v(this.f, this.e, ", runtime=", ", finaleType=", sbM);
        fk2.v(this.g, ", overview=", this.h, ", img=", sbM);
        sbM.append(this.i);
        sbM.append(", ratings=");
        sbM.append(this.j);
        sbM.append(", ids=");
        sbM.append(this.k);
        sbM.append(", tvdb=");
        sbM.append(this.l);
        sbM.append(")");
        return sbM.toString();
    }

    public o9f(Integer num, Integer num2, String str, String str2, String str3, Integer num3, Integer num4, String str4, String str5, iqf iqfVar, xaf xafVar, v9f v9fVar) {
        this.a = num;
        this.b = num2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = num3;
        this.g = num4;
        this.h = str4;
        this.i = str5;
        this.j = iqfVar;
        this.k = xafVar;
        this.l = v9fVar;
    }
}
