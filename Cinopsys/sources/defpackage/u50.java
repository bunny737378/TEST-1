package defpackage;

import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u50 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ IntConsumer t;
    public final /* synthetic */ int u;

    public /* synthetic */ u50(IntConsumer intConsumer, int i, byte b) {
        this.q = b;
        this.t = intConsumer;
        this.u = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        int i = this.u;
        IntConsumer intConsumer = this.t;
        switch (b) {
            case 0:
                intConsumer.accept(i);
                break;
            default:
                intConsumer.accept(i);
                break;
        }
    }
}
