package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r62 {
    public static final q62 Companion = new q62();
    public final vyh a;

    public /* synthetic */ r62(int i, vyh vyhVar) {
        if (1 == (i & 1)) {
            this.a = vyhVar;
        } else {
            n7b.c0(i, 1, p62.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r62) && e77.i(this.a, ((r62) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "CheckInMedia(ids=" + this.a + ")";
    }

    public r62(vyh vyhVar) {
        this.a = vyhVar;
    }
}
