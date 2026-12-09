package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vd8 implements zd8 {
    public static final ud8 Companion = new ud8();
    public final n6h a;

    public /* synthetic */ vd8(n6h n6hVar) {
        this.a = n6hVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vd8) {
            return this.a.equals(((vd8) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Image(value=" + this.a + ')';
    }
}
