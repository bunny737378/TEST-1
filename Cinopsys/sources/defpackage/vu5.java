package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vu5 implements n13 {
    public final k13 q;

    public vu5(k13 k13Var) {
        this.q = k13Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vu5) {
            return this.q.equals(((vu5) obj).q);
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode() * 31;
    }
}
