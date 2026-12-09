package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ndj {
    public static final mdj Companion = new mdj();
    public final Boolean a;

    public /* synthetic */ ndj(int i, Boolean bool) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ndj) && e77.i(this.a, ((ndj) obj).a);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "WetrakrCommentLike(value=" + this.a + ")";
    }
}
