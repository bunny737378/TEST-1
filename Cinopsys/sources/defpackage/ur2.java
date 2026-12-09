package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ur2 {
    public static final tr2 Companion = new tr2();
    public final int a;

    public /* synthetic */ ur2(int i, int i2) {
        if (1 == (i & 1)) {
            this.a = i2;
        } else {
            n7b.c0(i, 1, sr2.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ur2) && this.a == ((ur2) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "CommentTraktId(trakt=", ")");
    }

    public ur2(int i) {
        this.a = i;
    }
}
