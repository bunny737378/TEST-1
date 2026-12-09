package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class b15 {
    public static final a15 Companion = new a15();
    public final String a;

    public /* synthetic */ b15(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, z05.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b15) && e77.i(this.a, ((b15) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("ExitOffer(offeringId="), this.a, ')');
    }
}
