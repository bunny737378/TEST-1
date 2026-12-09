package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ayh {
    public static final zxh Companion = new zxh();
    public final String a;
    public final oei b;

    public /* synthetic */ ayh(int i, String str, oei oeiVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, yxh.a.e());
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
        if (!(obj instanceof ayh)) {
            return false;
        }
        ayh ayhVar = (ayh) obj;
        return e77.i(this.a, ayhVar.a) && e77.i(this.b, ayhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TraktFollower(followedAt=" + this.a + ", user=" + this.b + ")";
    }
}
