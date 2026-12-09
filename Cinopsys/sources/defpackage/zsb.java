package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zsb {
    public static final ysb Companion = new ysb();
    public final rag a;
    public final rag b;

    public /* synthetic */ zsb(int i, rag ragVar, rag ragVar2) {
        this.a = (i & 1) == 0 ? rag.w : ragVar;
        if ((i & 2) == 0) {
            this.b = rag.x;
        } else {
            this.b = ragVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zsb)) {
            return false;
        }
        zsb zsbVar = (zsb) obj;
        return e77.i(this.a, zsbVar.a) && e77.i(this.b, zsbVar.b);
    }

    public final int hashCode() {
        return this.b.q.hashCode() + (this.a.q.hashCode() * 31);
    }

    public final String toString() {
        return "ProductChangeConfig(upgradeReplacementMode=" + this.a + ", downgradeReplacementMode=" + this.b + ')';
    }
}
