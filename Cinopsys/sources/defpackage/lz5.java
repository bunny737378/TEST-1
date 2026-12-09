package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lz5 {
    public final j96 a;
    public nz5 b;
    public h16 c;
    public xw2 d;
    public uad e;
    public qz5 f;
    public jhd g;
    public float h = Float.NaN;
    public float i = 1.0f;

    public lz5(j96 j96Var) {
        this.a = j96Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lz5) && this.a.equals(((lz5) obj).a);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + 1231;
    }

    public final String toString() {
        return "GlassMemberBinding(input=" + this.a + ", expandLayerBounds=true)";
    }
}
