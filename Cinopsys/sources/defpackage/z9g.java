package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class z9g implements g8b {
    public static final y9g Companion = new y9g();
    public final f4g a;

    public /* synthetic */ z9g(int i, f4g f4gVar) {
        if (1 == (i & 1)) {
            this.a = f4gVar;
        } else {
            n7b.c0(i, 1, x9g.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z9g) && e77.i(this.a, ((z9g) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "StickyFooterComponent(stack=" + this.a + ')';
    }
}
