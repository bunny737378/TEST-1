package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xxh {
    public static final wxh Companion = new wxh();
    public final String a;
    public final oei b;

    public /* synthetic */ xxh(int i, String str, oei oeiVar) {
        if (2 != (i & 2)) {
            n7b.c0(i, 2, vxh.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = oeiVar;
    }

    public final String a() {
        return this.a;
    }

    public final oei b() {
        return this.b;
    }

    public final boolean c() {
        return this.a == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xxh)) {
            return false;
        }
        xxh xxhVar = (xxh) obj;
        return e77.i(this.a, xxhVar.a) && e77.i(this.b, xxhVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "TraktFollowResponse(approvedAt=" + this.a + ", user=" + this.b + ")";
    }
}
