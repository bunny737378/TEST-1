package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fs6 {
    public static final es6 Companion = new es6();
    public final String a;

    public /* synthetic */ fs6(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, ds6.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fs6) && e77.i(this.a, ((fs6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("Formats(webp="), this.a, ')');
    }
}
