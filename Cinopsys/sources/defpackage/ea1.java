package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ea1 {
    public final fa1 a;
    public final fa1 b;
    public final fa1 c;
    public final fa1 d;
    public final float e;
    public final float f;

    public ea1(fa1 fa1Var, fa1 fa1Var2, fa1 fa1Var3, fa1 fa1Var4, float f, float f2) {
        this.a = fa1Var;
        this.b = fa1Var2;
        this.c = fa1Var3;
        this.d = fa1Var4;
        this.e = f;
        this.f = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea1)) {
            return false;
        }
        ea1 ea1Var = (ea1) obj;
        return this.a.equals(ea1Var.a) && this.b.equals(ea1Var.b) && this.c.equals(ea1Var.c) && this.d.equals(ea1Var.d) && Float.compare(this.e, ea1Var.e) == 0 && Float.compare(this.f, ea1Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + fk2.b(this.e, (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "LevelShading(face=" + this.a + ", pale=" + this.b + ", deep=" + this.c + ", hd=" + this.d + ", fx=" + this.e + ", rx=" + this.f + ")";
    }
}
