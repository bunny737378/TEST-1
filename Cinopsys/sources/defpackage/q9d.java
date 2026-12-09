package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q9d {
    public static final p9d Companion = new p9d();
    public final String a;
    public final boolean b;
    public final euh c;

    public /* synthetic */ q9d(int i, String str, boolean z, euh euhVar) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, o9d.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = euhVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9d)) {
            return false;
        }
        q9d q9dVar = (q9d) obj;
        return e77.i(this.a, q9dVar.a) && this.b == q9dVar.b && e77.i(this.c, q9dVar.c);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        euh euhVar = this.c;
        return iD + (euhVar == null ? 0 : euhVar.hashCode());
    }

    public final String toString() {
        return "ReplyCommentRequest(comment=" + this.a + ", spoiler=" + this.b + ", gif=" + this.c + ")";
    }

    public q9d(String str, boolean z, euh euhVar) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = euhVar;
    }
}
