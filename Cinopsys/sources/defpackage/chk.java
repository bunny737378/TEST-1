package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class chk extends wr9 {
    public final float q;
    public final Object t;

    public chk(float f, Object obj) {
        this.q = f;
        this.t = obj;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        dhk dhkVar = new dhk();
        dhkVar.G = this.q;
        dhkVar.H = this.t;
        return dhkVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        dhk dhkVar = (dhk) rr9Var;
        dhkVar.G = this.q;
        dhkVar.H = this.t;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof chk)) {
            return false;
        }
        chk chkVar = (chk) obj;
        return chkVar.q == this.q && e77.i(chkVar.t, this.t);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.q) * 31;
        Object obj = this.t;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }
}
