package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zd7 {
    public final Float a;
    public ml4 b;

    public zd7(Float f, ml4 ml4Var) {
        this.a = f;
        this.b = ml4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zd7)) {
            return false;
        }
        zd7 zd7Var = (zd7) obj;
        return zd7Var.a.equals(this.a) && e77.i(zd7Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 961);
    }
}
