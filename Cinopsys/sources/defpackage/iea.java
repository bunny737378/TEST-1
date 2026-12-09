package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iea {
    public static final hea Companion = new hea();
    public final vyh a;

    public /* synthetic */ iea(int i, vyh vyhVar) {
        if (1 == (i & 1)) {
            this.a = vyhVar;
        } else {
            n7b.c0(i, 1, gea.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof iea) && e77.i(this.a, ((iea) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "NoteMediaItem(ids=" + this.a + ")";
    }

    public iea(vyh vyhVar) {
        this.a = vyhVar;
    }
}
