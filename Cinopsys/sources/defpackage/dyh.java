package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dyh {
    public static final cyh Companion = new cyh();
    public final String a;
    public final oei b;

    public /* synthetic */ dyh(int i, String str, oei oeiVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, byh.a.e());
            throw null;
        }
        this.a = str;
        this.b = oeiVar;
    }

    public final String a() {
        return this.a;
    }

    public final oei b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dyh)) {
            return false;
        }
        dyh dyhVar = (dyh) obj;
        return e77.i(this.a, dyhVar.a) && e77.i(this.b, dyhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TraktFollowing(followedAt=" + this.a + ", user=" + this.b + ")";
    }
}
