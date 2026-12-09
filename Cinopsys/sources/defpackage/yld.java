package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yld {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;

    public yld(long j, String str, String str2, int i, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
    }

    public final String a() {
        return this.c;
    }

    public final long b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.e;
    }

    public final String e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yld)) {
            return false;
        }
        yld yldVar = (yld) obj;
        return this.a == yldVar.a && e77.i(this.b, yldVar.b) && e77.i(this.c, yldVar.c) && this.d == yldVar.d && e77.i(this.e, yldVar.e) && e77.i(this.f, yldVar.f) && e77.i(this.g, yldVar.g) && e77.i(this.h, yldVar.h) && e77.i(this.i, yldVar.i);
    }

    public final String f() {
        return this.h;
    }

    public final int g() {
        return this.d;
    }

    public final String h() {
        return this.f;
    }

    public final int hashCode() {
        int iE = bjb.e(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return this.i.hashCode() + bjb.e(bjb.e(bjb.e(bjb.e(bjb.b(this.d, (iE + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String i() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "SavedFilterEntity(id=", ", localId=", this.b);
        sbJ.append(", backendId=");
        sbJ.append(this.c);
        sbJ.append(", rank=");
        sbJ.append(this.d);
        tb2.A(sbJ, ", name=", this.e, ", section=", this.f);
        tb2.A(sbJ, ", path=", this.g, ", query=", this.h);
        return bjb.t(sbJ, ", updatedAt=", this.i, ")");
    }

    public /* synthetic */ yld(String str, String str2, String str3, String str4, String str5, String str6) {
        this(0L, str, null, 0, str2, str3, str4, str5, str6);
    }
}
