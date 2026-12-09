package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vyh {
    public static final uyh Companion = new uyh();
    public final int a;

    public /* synthetic */ vyh(int i, int i2) {
        if (1 == (i & 1)) {
            this.a = i2;
        } else {
            n7b.c0(i, 1, tyh.a.e());
            throw null;
        }
    }

    public final int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vyh) && this.a == ((vyh) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return tb2.k(this.a, "TraktIdOnly(trakt=", ")");
    }

    public vyh(int i) {
        this.a = i;
    }
}
