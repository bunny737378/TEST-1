package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bnj implements cnj {
    public final stj a;

    public bnj(stj stjVar) {
        stjVar.getClass();
        this.a = stjVar;
    }

    public final stj a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bnj) && e77.i(this.a, ((bnj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Settled(result=" + this.a + ")";
    }
}
