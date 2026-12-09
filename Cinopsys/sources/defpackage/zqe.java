package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zqe implements e9k {
    public final xqe a;

    public zqe(xqe xqeVar) {
        this.a = xqeVar;
    }

    @Override // defpackage.e9k
    public final int a(w04 w04Var) {
        int i;
        float fH = this.a.e.j.h();
        if (Float.isNaN(fH) || (i = (int) fH) < 0) {
            return 0;
        }
        return i;
    }

    @Override // defpackage.e9k
    public final int b(w04 w04Var, eh7 eh7Var) {
        return 0;
    }

    @Override // defpackage.e9k
    public final int c(w04 w04Var) {
        return 0;
    }

    @Override // defpackage.e9k
    public final int d(w04 w04Var, eh7 eh7Var) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zqe)) {
            return false;
        }
        return e77.i(this.a, ((zqe) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
