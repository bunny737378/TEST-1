package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w1g {
    public final vtc a;
    public final String b;
    public final Integer c;
    public final boolean d;
    public final jw6 e;

    public w1g(vtc vtcVar, String str, Integer num, boolean z, jw6 jw6Var, int i) {
        num = (i & 4) != 0 ? null : num;
        z = (i & 8) != 0 ? false : z;
        jw6Var = (i & 16) != 0 ? null : jw6Var;
        str.getClass();
        this.a = vtcVar;
        this.b = str;
        this.c = num;
        this.d = z;
        this.e = jw6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1g)) {
            return false;
        }
        w1g w1gVar = (w1g) obj;
        return this.a == w1gVar.a && e77.i(this.b, w1gVar.b) && e77.i(this.c, w1gVar.c) && this.d == w1gVar.d && e77.i(this.e, w1gVar.e);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        Integer num = this.c;
        int iD = tb2.d((iE + (num == null ? 0 : num.hashCode())) * 31, 31, this.d);
        jw6 jw6Var = this.e;
        return iD + (jw6Var != null ? jw6Var.hashCode() : 0);
    }

    public final String toString() {
        return "SourceOption(source=" + this.a + ", label=" + this.b + ", brand=" + this.c + ", monochromeBrand=" + this.d + ", fallback=" + this.e + ")";
    }
}
