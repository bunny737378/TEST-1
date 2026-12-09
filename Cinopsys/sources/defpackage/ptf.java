package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ptf implements qtf {
    public static final otf Companion = new otf();
    public final int a;

    public /* synthetic */ ptf(int i, dli dliVar) {
        if (1 == (i & 1)) {
            this.a = dliVar.q;
        } else {
            n7b.c0(i, 1, ntf.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ptf) && this.a == ((ptf) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "Fixed(value=" + ((Object) dli.a(this.a)) + ')';
    }
}
