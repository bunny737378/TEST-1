package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class shd {
    public float a = 0.0f;
    public boolean b = true;
    public sy1 c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof shd)) {
            return false;
        }
        shd shdVar = (shd) obj;
        return Float.compare(this.a, shdVar.a) == 0 && this.b == shdVar.b && e77.i(this.c, shdVar.c);
    }

    public final int hashCode() {
        int iD = tb2.d(Float.hashCode(this.a) * 31, 31, this.b);
        sy1 sy1Var = this.c;
        return (iD + (sy1Var == null ? 0 : sy1Var.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=null)";
    }
}
