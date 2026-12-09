package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class afj {
    public static final zej Companion = new zej();
    public final ndj a;

    public /* synthetic */ afj(int i, ndj ndjVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = ndjVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof afj) && e77.i(this.a, ((afj) obj).a);
    }

    public final int hashCode() {
        ndj ndjVar = this.a;
        if (ndjVar == null) {
            return 0;
        }
        return ndjVar.hashCode();
    }

    public final String toString() {
        return "WetrakrCommentUserState(like=" + this.a + ")";
    }
}
