package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m38 {
    public static final l38 Companion = new l38();
    public final vyh a;

    public /* synthetic */ m38(int i, vyh vyhVar) {
        if (1 == (i & 1)) {
            this.a = vyhVar;
        } else {
            n7b.c0(i, 1, k38.a.e());
            throw null;
        }
    }

    public final vyh a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m38) && e77.i(this.a, ((m38) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "ListEpisodeItem(ids=" + this.a + ")";
    }

    public m38(vyh vyhVar) {
        this.a = vyhVar;
    }
}
