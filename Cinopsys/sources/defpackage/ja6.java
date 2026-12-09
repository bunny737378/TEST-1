package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ja6 implements g8b {
    public static final ia6 Companion = new ia6();
    public final f4g a;

    public /* synthetic */ ja6(int i, f4g f4gVar) {
        if (1 == (i & 1)) {
            this.a = f4gVar;
        } else {
            n7b.c0(i, 1, ha6.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ja6) && e77.i(this.a, ((ja6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "HeaderComponent(stack=" + this.a + ')';
    }
}
