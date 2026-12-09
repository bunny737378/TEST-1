package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class x5g implements w5g {
    public final vk0 q = new vk0(0);

    static {
        int i = vk0.q;
    }

    public final boolean e(int i) {
        return (this.q.get() & i) != 0;
    }

    public final void g(int i) {
        vk0 vk0Var;
        int i2;
        do {
            vk0Var = this.q;
            i2 = vk0Var.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!vk0Var.compareAndSet(i2, i2 | i));
    }
}
