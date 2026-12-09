package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hxg implements mxg {
    public static final gxg Companion = new gxg();
    public final f4g a;

    public /* synthetic */ hxg(int i, f4g f4gVar) {
        if (1 == (i & 1)) {
            this.a = f4gVar;
        } else {
            n7b.c0(i, 1, fxg.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hxg) && e77.i(this.a, ((hxg) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Buttons(stack=" + this.a + ')';
    }
}
