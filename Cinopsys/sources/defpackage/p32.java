package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p32 {
    public final rg1 a;
    public final gt5 b;
    public final id5 c;

    public p32(rg1 rg1Var, id5 id5Var, gt5 gt5Var) {
        this.a = rg1Var;
        this.b = gt5Var;
        this.c = id5Var;
    }

    public final um a() {
        return this.a;
    }

    public final id5 b() {
        return this.c;
    }

    public final gt5 c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p32)) {
            return false;
        }
        p32 p32Var = (p32) obj;
        return this.a.equals(p32Var.a) && this.b == p32Var.b && e77.i(this.c, p32Var.c);
    }

    public final int hashCode() {
        return ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31) + 1231;
    }

    public final String toString() {
        return "ChangeSizeConfig(alignment=" + this.a + ", size=" + this.b + ", animationSpec=" + this.c + ", clip=true)";
    }
}
