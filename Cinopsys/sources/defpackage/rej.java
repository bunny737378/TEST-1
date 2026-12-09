package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rej {
    public static final qej Companion = new qej();
    public final long a;

    public /* synthetic */ rej(int i, long j) {
        if (1 == (i & 1)) {
            this.a = j;
        } else {
            n7b.c0(i, 1, pej.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rej) && this.a == ((rej) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return bjb.k(this.a, "WetrakrCommentTargetId(id=", ")");
    }

    public rej(long j) {
        this.a = j;
    }
}
