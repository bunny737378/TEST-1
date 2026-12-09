package defpackage;

import android.content.pm.PackageManager;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y54 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ byte t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Serializable v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y54(Object obj, int i, Serializable serializable, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
        this.v = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        Serializable serializable = this.v;
        byte b2 = this.t;
        Object obj = this.u;
        switch (b) {
            case 0:
                ((lvb) ((p23) obj).d).a(b2, serializable);
                break;
            default:
                ((ehd) obj).a(b2, (PackageManager.NameNotFoundException) serializable);
                break;
        }
    }
}
