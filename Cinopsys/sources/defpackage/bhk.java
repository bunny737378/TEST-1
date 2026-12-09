package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bhk extends wr9 {
    public final float q;

    public bhk(float f) {
        this.q = f;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        ehk ehkVar = new ehk();
        ehkVar.G = this.q;
        return ehkVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((ehk) rr9Var).G = this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bhk) && Float.compare(this.q, ((bhk) obj).q) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.q);
    }

    public final String toString() {
        return "ZIndexElement(zIndex=" + this.q + ")";
    }
}
