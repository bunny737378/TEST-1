package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c30 implements d5g {
    public final zji q;
    public final f4b t;
    public j30 u;
    public long v;
    public long w;
    public boolean x;

    public c30(zji zjiVar, Object obj, j30 j30Var, long j, long j2, boolean z) {
        j30 j30VarP;
        this.q = zjiVar;
        this.t = tl8.B(obj);
        if (j30Var != null) {
            j30VarP = v7h.P(j30Var);
        } else {
            j30VarP = (j30) zjiVar.a.j(obj);
            j30VarP.d();
        }
        this.u = j30VarP;
        this.v = j;
        this.w = j2;
        this.x = z;
    }

    public final Object b() {
        return this.q.b.j(this.u);
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return this.t.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.t.getValue() + ", velocity=" + b() + ", isRunning=" + this.x + ", lastFrameTimeNanos=" + this.v + ", finishedTimeNanos=" + this.w + ")";
    }

    public /* synthetic */ c30(zji zjiVar, Object obj, j30 j30Var, int i) {
        this(zjiVar, obj, (i & 4) != 0 ? null : j30Var, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
