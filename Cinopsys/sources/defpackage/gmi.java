package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gmi implements kmi {
    public static final fmi Companion = new fmi();
    public final String a;

    public /* synthetic */ gmi(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, emi.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gmi) && e77.i(this.a, ((gmi) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("GoogleFonts(value="), this.a, ')');
    }
}
