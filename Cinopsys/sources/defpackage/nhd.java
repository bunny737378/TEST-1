package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nhd {
    public final ohd a;
    public final o43 b;
    public final Throwable c;

    public nhd(ohd ohdVar, o43 o43Var, Throwable th) {
        this.a = ohdVar;
        this.b = o43Var;
        this.c = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nhd)) {
            return false;
        }
        nhd nhdVar = (nhd) obj;
        return e77.i(this.a, nhdVar.a) && e77.i(this.b, nhdVar.b) && e77.i(this.c, nhdVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        o43 o43Var = this.b;
        int iHashCode2 = (iHashCode + (o43Var == null ? 0 : o43Var.hashCode())) * 31;
        Throwable th = this.c;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ConnectResult(plan=" + this.a + ", nextPlan=" + this.b + ", throwable=" + this.c + ')';
    }

    public /* synthetic */ nhd(ohd ohdVar, Throwable th, int i) {
        this(ohdVar, (o43) null, (i & 4) != 0 ? null : th);
    }
}
