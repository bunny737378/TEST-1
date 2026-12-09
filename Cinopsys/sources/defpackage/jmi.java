package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jmi implements kmi {
    public static final imi Companion = new imi();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final eo5 f;

    public /* synthetic */ jmi(int i, String str, String str2, String str3, String str4, Integer num, eo5 eo5Var) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, hmi.a.e());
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
            this.e = num;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = eo5Var;
        }
    }

    public final /* synthetic */ String a() {
        return this.b;
    }

    public final /* synthetic */ String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jmi)) {
            return false;
        }
        jmi jmiVar = (jmi) obj;
        return e77.i(this.a, jmiVar.a) && e77.i(this.b, jmiVar.b) && e77.i(this.c, jmiVar.c) && e77.i(this.d, jmiVar.d) && e77.i(this.e, jmiVar.e) && this.f == jmiVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        eo5 eo5Var = this.f;
        return iHashCode5 + (eo5Var != null ? eo5Var.hashCode() : 0);
    }

    public final String toString() {
        return "Name(value=" + this.a + ", url=" + this.b + ", hash=" + this.c + ", family=" + this.d + ", weight=" + this.e + ", style=" + this.f + ')';
    }
}
