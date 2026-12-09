package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jfc {
    public static final ifc Companion = new ifc();
    public final String a;

    public /* synthetic */ jfc(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, hfc.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jfc) && e77.i(this.a, ((jfc) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("PromoOfferConfig(offerId="), this.a, ')');
    }
}
