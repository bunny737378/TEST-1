package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class jqi extends wr9 {
    public final float q;
    public final float t;

    public jqi(float f, float f2) {
        this.q = f;
        this.t = f2;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        kqi kqiVar = new kqi();
        kqiVar.G = this.q;
        kqiVar.H = this.t;
        return kqiVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        kqi kqiVar = (kqi) rr9Var;
        kqiVar.G = this.q;
        kqiVar.H = this.t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jqi)) {
            return false;
        }
        jqi jqiVar = (jqi) obj;
        return cf4.c(this.q, jqiVar.q) && cf4.c(this.t, jqiVar.t);
    }

    public final int hashCode() {
        return Float.hashCode(this.t) + (Float.hashCode(this.q) * 31);
    }
}
