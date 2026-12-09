package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q48 {
    public static final p48 Companion = new p48();
    public final vyh a;

    public /* synthetic */ q48(int i, vyh vyhVar) {
        if (1 == (i & 1)) {
            this.a = vyhVar;
        } else {
            n7b.c0(i, 1, o48.a.e());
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
        return (obj instanceof q48) && e77.i(this.a, ((q48) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "ListMediaItem(ids=" + this.a + ")";
    }

    public q48(vyh vyhVar) {
        this.a = vyhVar;
    }
}
