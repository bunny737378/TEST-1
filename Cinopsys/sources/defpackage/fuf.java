package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fuf {
    public final gt5 a;
    public final id5 b;

    public fuf(id5 id5Var, gt5 gt5Var) {
        this.a = gt5Var;
        this.b = id5Var;
    }

    public final id5 a() {
        return this.b;
    }

    public final gt5 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fuf)) {
            return false;
        }
        fuf fufVar = (fuf) obj;
        return this.a == fufVar.a && e77.i(this.b, fufVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SlideConfig(slideOffset=" + this.a + ", animationSpec=" + this.b + ")";
    }
}
