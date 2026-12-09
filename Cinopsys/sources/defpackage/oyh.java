package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oyh {
    public static final nyh Companion = new nyh();
    public final String a;
    public final String b;

    public /* synthetic */ oyh(int i, String str, String str2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, myh.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oyh)) {
            return false;
        }
        oyh oyhVar = (oyh) obj;
        return e77.i(this.a, oyhVar.a) && e77.i(this.b, oyhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("TraktGenre(name=", this.a, ", slug=", this.b, ")");
    }
}
