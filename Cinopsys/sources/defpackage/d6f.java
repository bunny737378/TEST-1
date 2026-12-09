package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d6f {
    public static final c6f Companion = new c6f();
    public final a6f a;

    public /* synthetic */ d6f(int i, a6f a6fVar) {
        if (1 == (i & 1)) {
            this.a = a6fVar;
        } else {
            n7b.c0(i, 1, b6f.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d6f) && e77.i(this.a, ((d6f) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SimklCheckInMedia(ids=" + this.a + ")";
    }

    public d6f(a6f a6fVar) {
        this.a = a6fVar;
    }
}
