package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qfa {
    public static final pfa Companion = new pfa();
    public final vyh a;

    public /* synthetic */ qfa(int i, vyh vyhVar) {
        if (1 == (i & 1)) {
            this.a = vyhVar;
        } else {
            n7b.c0(i, 1, ofa.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qfa) && e77.i(this.a, ((qfa) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "NoteSeasonItem(ids=" + this.a + ")";
    }

    public qfa(vyh vyhVar) {
        this.a = vyhVar;
    }
}
