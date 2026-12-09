package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nlh {
    public static final mlh Companion = new mlh();
    public final String a;
    public final String b;

    public /* synthetic */ nlh(int i, String str, String str2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, llh.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nlh)) {
            return false;
        }
        nlh nlhVar = (nlh) obj;
        return e77.i(this.a, nlhVar.a) && e77.i(this.b, nlhVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("TmdbProductionCountry(iso31661=", this.a, ", name=", this.b, ")");
    }
}
