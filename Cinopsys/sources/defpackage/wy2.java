package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wy2 {
    public static final vy2 Companion = new vy2();
    public final p8b a;

    public /* synthetic */ wy2(int i, p8b p8bVar) {
        if (1 == (i & 1)) {
            this.a = p8bVar;
        } else {
            n7b.c0(i, 1, uy2.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wy2) && e77.i(this.a, ((wy2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComponentsConfig(base=" + this.a + ')';
    }
}
