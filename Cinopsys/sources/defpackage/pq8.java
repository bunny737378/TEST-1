package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pq8 {
    public static final oq8 Companion = new oq8();
    public final mq8 a;

    public /* synthetic */ pq8(int i, mq8 mq8Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = mq8Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pq8) && e77.i(this.a, ((pq8) obj).a);
    }

    public final int hashCode() {
        mq8 mq8Var = this.a;
        if (mq8Var == null) {
            return 0;
        }
        return mq8Var.hashCode();
    }

    public final String toString() {
        return "MdblistDiscussionCommentEnvelope(comment=" + this.a + ")";
    }
}
