package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q58 {
    public static final p58 Companion = new p58();
    public final vyh a;

    public /* synthetic */ q58(int i, vyh vyhVar) {
        if (1 == (i & 1)) {
            this.a = vyhVar;
        } else {
            n7b.c0(i, 1, o58.a.e());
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
        return (obj instanceof q58) && e77.i(this.a, ((q58) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "ListSeasonItem(ids=" + this.a + ")";
    }

    public q58(vyh vyhVar) {
        this.a = vyhVar;
    }
}
