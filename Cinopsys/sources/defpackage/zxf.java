package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zxf implements wxf {
    public final ayf a;
    public final fy1 b;

    public zxf(ayf ayfVar, fy1 fy1Var) {
        this.a = ayfVar;
        this.b = fy1Var;
    }

    public final void a() {
        fy1 fy1Var = this.b;
        if (fy1Var.v() instanceof yca) {
            fy1Var.f(hyf.q);
        }
    }

    public final ayf b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zxf.class == obj.getClass()) {
            zxf zxfVar = (zxf) obj;
            return e77.i(this.a, zxfVar.a) && this.b == zxfVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
