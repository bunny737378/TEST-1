package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qab {
    public static final lab Companion = new lab();
    public final pab a;
    public final nab b;
    public final a8b c;

    public /* synthetic */ qab(int i, pab pabVar, nab nabVar, a8b a8bVar) {
        if (2 != (i & 2)) {
            n7b.c0(i, 2, kab.a.e());
            throw null;
        }
        this.a = (i & 1) == 0 ? pab.FADE : pabVar;
        this.b = nabVar;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = a8bVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qab)) {
            return false;
        }
        qab qabVar = (qab) obj;
        return this.a == qabVar.a && this.b == qabVar.b && e77.i(this.c, qabVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        a8b a8bVar = this.c;
        return iHashCode + (a8bVar == null ? 0 : a8bVar.hashCode());
    }

    public final String toString() {
        return "PaywallTransition(type=" + this.a + ", displacementStrategy=" + this.b + ", animation=" + this.c + ')';
    }
}
