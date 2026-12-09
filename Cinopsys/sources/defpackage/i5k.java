package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i5k {
    public static final h5k Companion = new h5k();
    public final l5k a;

    public /* synthetic */ i5k(int i, l5k l5kVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l5kVar;
        }
    }

    public final l5k a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i5k) && e77.i(this.a, ((i5k) obj).a);
    }

    public final int hashCode() {
        l5k l5kVar = this.a;
        if (l5kVar == null) {
            return 0;
        }
        return l5kVar.hashCode();
    }

    public final String toString() {
        return "WetrakrWatchTime(all=" + this.a + ")";
    }
}
