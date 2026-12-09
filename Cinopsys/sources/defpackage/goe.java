package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class goe extends wr9 {
    public final moe q;

    public goe(moe moeVar) {
        this.q = moeVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new foe(this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        foe foeVar = (foe) rr9Var;
        moe moeVar = foeVar.L;
        moe moeVar2 = this.q;
        if (moeVar2 != moeVar) {
            moeVar.q.setValue(Boolean.FALSE);
            foeVar.L = moeVar2;
            moeVar2.q.setValue(Boolean.valueOf(foeVar.F));
            if (foeVar.F) {
                foeVar.w1();
                foeVar.I0();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof goe) && this.q == ((goe) obj).q;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }

    public final String toString() {
        return "SharedBoundsNodeElement(sharedElementEntry=" + this.q + ")";
    }
}
