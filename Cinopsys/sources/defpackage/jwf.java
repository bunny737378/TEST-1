package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jwf {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;

    public jwf(long j, String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.h;
    }

    public final long c() {
        return this.a;
    }

    public final String d() {
        return this.b;
    }

    public final String e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jwf)) {
            return false;
        }
        jwf jwfVar = (jwf) obj;
        return this.a == jwfVar.a && e77.i(this.b, jwfVar.b) && e77.i(this.c, jwfVar.c) && this.d == jwfVar.d && e77.i(this.e, jwfVar.e) && e77.i(this.f, jwfVar.f) && e77.i(this.g, jwfVar.g) && e77.i(this.h, jwfVar.h) && e77.i(this.i, jwfVar.i) && e77.i(this.j, jwfVar.j);
    }

    public final String f() {
        return this.e;
    }

    public final String g() {
        return this.i;
    }

    public final int h() {
        return this.d;
    }

    public final int hashCode() {
        int iE = bjb.e(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return this.j.hashCode() + bjb.e(bjb.e(bjb.e(bjb.e(bjb.e(bjb.b(this.d, (iE + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String i() {
        return this.f;
    }

    public final String j() {
        return this.j;
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "SmartListEntity(id=", ", localId=", this.b);
        sbJ.append(", backendId=");
        sbJ.append(this.c);
        sbJ.append(", rank=");
        sbJ.append(this.d);
        tb2.A(sbJ, ", name=", this.e, ", source=", this.f);
        tb2.A(sbJ, ", mediaType=", this.g, ", filters=", this.h);
        tb2.A(sbJ, ", privacy=", this.i, ", updatedAt=", this.j);
        sbJ.append(")");
        return sbJ.toString();
    }

    public jwf(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this(0L, str, str2, i, str3, str4, str5, str6, str7, str8);
    }
}
