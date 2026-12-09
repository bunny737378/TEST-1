package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fea {
    public static final eea Companion = new eea();
    public final vyh a;

    public /* synthetic */ fea(int i, vyh vyhVar) {
        if (1 == (i & 1)) {
            this.a = vyhVar;
        } else {
            n7b.c0(i, 1, dea.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fea) && e77.i(this.a, ((fea) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "NoteEpisodeItem(ids=" + this.a + ")";
    }

    public fea(vyh vyhVar) {
        this.a = vyhVar;
    }
}
