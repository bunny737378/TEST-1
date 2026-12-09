package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class f02 {
    public static final e02 Companion = new e02();
    public final int a;
    public final int b;
    public final bn2 c;
    public final bn2 d;
    public final dli e;

    public /* synthetic */ f02(int i, dli dliVar, dli dliVar2, bn2 bn2Var, bn2 bn2Var2, dli dliVar3) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, d02.a.e());
            throw null;
        }
        this.a = dliVar.q;
        this.b = dliVar2.q;
        this.c = bn2Var;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bn2Var2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = dliVar3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f02)) {
            return false;
        }
        f02 f02Var = (f02) obj;
        return this.a == f02Var.a && this.b == f02Var.b && e77.i(this.c, f02Var.c) && e77.i(this.d, f02Var.d) && e77.i(this.e, f02Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (((this.a * 31) + this.b) * 31)) * 31;
        bn2 bn2Var = this.d;
        int iHashCode2 = (iHashCode + (bn2Var == null ? 0 : bn2Var.hashCode())) * 31;
        dli dliVar = this.e;
        return iHashCode2 + (dliVar != null ? Integer.hashCode(dliVar.q) : 0);
    }

    public final String toString() {
        return "Indicator(width=" + ((Object) dli.a(this.a)) + ", height=" + ((Object) dli.a(this.b)) + ", color=" + this.c + ", strokeColor=" + this.d + ", strokeWidth=" + this.e + ')';
    }
}
