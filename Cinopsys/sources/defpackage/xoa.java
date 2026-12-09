package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class xoa extends wr9 {
    public final gt5 q;

    public xoa(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        yoa yoaVar = new yoa();
        yoaVar.G = this.q;
        yoaVar.H = -9223372034707292160L;
        return yoaVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        yoa yoaVar = (yoa) rr9Var;
        yoaVar.G = this.q;
        yoaVar.H = -9223372034707292160L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xoa) {
            return this.q == ((xoa) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
