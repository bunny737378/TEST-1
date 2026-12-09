package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class lxg implements mxg {
    public static final kxg Companion = new kxg();
    public final f4g a;

    public /* synthetic */ lxg(int i, f4g f4gVar) {
        if (1 == (i & 1)) {
            this.a = f4gVar;
        } else {
            n7b.c0(i, 1, jxg.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lxg) && e77.i(this.a, ((lxg) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Toggle(stack=" + this.a + ')';
    }
}
