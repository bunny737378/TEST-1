package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sob {
    public static final rob Companion = new rob();
    public final int a;

    public /* synthetic */ sob(int i, int i2) {
        if (1 == (i & 1)) {
            this.a = i2;
        } else {
            n7b.c0(i, 1, qob.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sob) && this.a == ((sob) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "PostSeasonNumber(number=", ")");
    }
}
