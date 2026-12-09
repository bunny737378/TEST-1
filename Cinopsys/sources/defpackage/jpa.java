package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jpa implements hy1 {
    public final ma0 q;
    public final vk0 t = new vk0(0);

    static {
        int i = vk0.q;
    }

    public jpa(ma0 ma0Var) {
        this.q = ma0Var;
    }

    @Override // defpackage.hy1
    public final void cancel() {
        if (this.t.compareAndSet(1, 1)) {
            return;
        }
        this.q.b();
    }
}
