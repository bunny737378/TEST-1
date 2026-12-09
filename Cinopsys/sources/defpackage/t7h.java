package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class t7h {
    public static final s7h Companion = new s7h();
    public final pyi a;
    public final pyi b;

    public /* synthetic */ t7h(int i, pyi pyiVar, pyi pyiVar2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, r7h.a.e());
            throw null;
        }
        this.a = pyiVar;
        this.b = pyiVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t7h)) {
            return false;
        }
        t7h t7hVar = (t7h) obj;
        return e77.i(this.a, t7hVar.a) && e77.i(this.b, t7hVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        pyi pyiVar = this.b;
        return iHashCode + (pyiVar == null ? 0 : pyiVar.hashCode());
    }

    public final String toString() {
        return "ThemeVideoUrls(light=" + this.a + ", dark=" + this.b + ')';
    }
}
