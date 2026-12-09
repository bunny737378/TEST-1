package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class je1 implements pca {
    public final oa5 a;

    public je1(oa5 oa5Var) {
        this.a = oa5Var;
    }

    @Override // defpackage.np5
    public final c23 a() {
        return this.a.a();
    }

    @Override // defpackage.np5
    public final v4b b() {
        return this.a.b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof je1) {
            return this.a.equals(((je1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "BasicFormatStructure(" + this.a + ')';
    }
}
