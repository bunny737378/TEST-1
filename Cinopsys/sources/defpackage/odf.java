package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class odf {
    public final String a;
    public final wh9 b;
    public final long c;
    public final f8f d;
    public final long e;

    public odf(String str, wh9 wh9Var, long j, f8f f8fVar, long j2) {
        this.a = str;
        this.b = wh9Var;
        this.c = j;
        this.d = f8fVar;
        this.e = j2;
    }

    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.e;
    }

    public final boolean c() {
        return e77.i(this.d.c, "anime");
    }

    public final String d() {
        return q6e.L(this.d);
    }

    public final pb8 e(long j, String str, String str2) {
        String str3;
        String str4;
        dcf dcfVar;
        str.getClass();
        String strValueOf = String.valueOf(this.c);
        f8f f8fVar = this.d;
        rbf rbfVar = f8fVar.e;
        String str5 = f8fVar.a;
        if (str5 == null) {
            str5 = "";
        }
        String strA = wl6.a(str5);
        String strL = q6e.L(f8fVar);
        Integer num = f8fVar.b;
        ubf ubfVar = f8fVar.h;
        Double d = (ubfVar == null || (dcfVar = ubfVar.a) == null) ? null : dcfVar.a;
        String str6 = f8fVar.i;
        boolean zC = c();
        Integer numG0 = (rbfVar == null || (str4 = rbfVar.d) == null) ? null : edg.G0(10, str4);
        return new pb8(str, this.b, strValueOf, strA, strL, num, (String) null, d, str6, (Integer) null, (Integer) null, (Integer) null, str2, j, (String) null, rbfVar != null ? rbfVar.c : null, numG0, rbfVar != null ? rbfVar.b : null, (rbfVar == null || (str3 = rbfVar.e) == null) ? null : edg.G0(10, str3), zC, (String) null, (Integer) null, (String) null, 14720129);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof odf)) {
            return false;
        }
        odf odfVar = (odf) obj;
        return this.a.equals(odfVar.a) && this.b == odfVar.b && this.c == odfVar.c && this.d.equals(odfVar.d) && this.e == odfVar.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ((this.d.hashCode() + bjb.d(fk2.e(this.b, this.a.hashCode() * 31, 31), 31, this.c)) * 31);
    }

    public final String toString() {
        return "RemoteRow(key=" + this.a + ", mediaType=" + this.b + ", simklId=" + this.c + ", item=" + this.d + ", rank=" + this.e + ")";
    }
}
