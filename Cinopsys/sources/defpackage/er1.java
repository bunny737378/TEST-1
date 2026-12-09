package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class er1 implements mr1 {
    public static final dr1 Companion = new dr1();
    public final String a;
    public final String b;
    public final f4g c;
    public final boolean d;
    public final xsf e;

    public /* synthetic */ er1(int i, String str, String str2, f4g f4gVar, boolean z, xsf xsfVar) {
        this.a = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = f4gVar;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = xsfVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof er1)) {
            return false;
        }
        er1 er1Var = (er1) obj;
        return e77.i(this.a, er1Var.a) && e77.i(this.b, er1Var.b) && e77.i(this.c, er1Var.c) && this.d == er1Var.d && e77.i(this.e, er1Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        f4g f4gVar = this.c;
        int iD = tb2.d((iHashCode2 + (f4gVar == null ? 0 : f4gVar.hashCode())) * 31, 31, this.d);
        xsf xsfVar = this.e;
        return iD + (xsfVar != null ? xsfVar.hashCode() : 0);
    }

    public final String toString() {
        return "Sheet(id=" + this.a + ", name=" + this.b + ", stack=" + this.c + ", backgroundBlur=" + this.d + ", size=" + this.e + ')';
    }

    public er1() {
        this.a = "";
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = null;
    }
}
