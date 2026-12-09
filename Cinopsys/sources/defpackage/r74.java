package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class r74 implements t74 {
    public static final q74 Companion = new q74();
    public final xji a;

    public /* synthetic */ r74(int i, xji xjiVar) {
        if (1 == (i & 1)) {
            this.a = xjiVar;
        } else {
            n7b.c0(i, 1, p74.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r74) && this.a == ((r74) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ZLayer(alignment=" + this.a + ')';
    }
}
