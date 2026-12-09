package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fj0 implements hj0 {
    public final h3b a;

    public fj0(h3b h3bVar) {
        this.a = h3bVar;
    }

    @Override // defpackage.hj0
    public final h3b a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fj0) && e77.i(this.a, ((fj0) obj).a);
    }

    public final int hashCode() {
        h3b h3bVar = this.a;
        if (h3bVar == null) {
            return 0;
        }
        return h3bVar.hashCode();
    }

    public final String toString() {
        return "Loading(painter=" + this.a + ")";
    }
}
