package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sxk implements Callable {
    public static final /* synthetic */ sxk b = new sxk(0);
    public static final /* synthetic */ sxk c = new sxk(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ sxk(byte b2) {
        this.a = b2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                hal halVar = new hal("internal.platform", (byte) 4);
                halVar.t.put("getVersion", new hal("getVersion", (byte) 3));
                return halVar;
            default:
                return null;
        }
    }
}
