package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class p11 implements t11 {
    public static final o11 Companion = new o11();
    public final String a;

    public /* synthetic */ p11(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, n11.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p11) && e77.i(this.a, ((p11) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("Unknown(type="), this.a, ')');
    }

    public p11(String str) {
        this.a = str;
    }
}
