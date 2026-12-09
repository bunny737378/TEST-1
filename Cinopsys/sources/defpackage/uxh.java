package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uxh {
    public static final txh Companion = new txh();
    public final String a;
    public final oei b;

    public /* synthetic */ uxh(int i, String str, oei oeiVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, sxh.a.e());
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
        if (!(obj instanceof uxh)) {
            return false;
        }
        uxh uxhVar = (uxh) obj;
        return e77.i(this.a, uxhVar.a) && e77.i(this.b, uxhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TraktFollowRequestApproval(followedAt=" + this.a + ", user=" + this.b + ")";
    }
}
