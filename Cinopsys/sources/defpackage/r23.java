package defpackage;

import java.io.FileOutputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r23 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                s23 s23Var = (s23) this.b;
                u23 u23Var = (u23) this.c;
                h33 h33Var = s23Var.b;
                synchronized (h33Var) {
                    FileOutputStream fileOutputStreamOpenFileOutput = h33Var.a.openFileOutput(h33Var.b, 0);
                    try {
                        fileOutputStreamOpenFileOutput.write(u23Var.a.toString().getBytes("UTF-8"));
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Throwable th) {
                        fileOutputStreamOpenFileOutput.close();
                        throw th;
                    }
                }
                return null;
            default:
                oe5 oe5Var = (oe5) this.b;
                dh0 dh0Var = (dh0) this.c;
                g33 g33Var = oe5Var.i;
                synchronized (g33Var.b) {
                    g33Var.a.edit().putLong("fetch_timeout_in_seconds", dh0Var.a).putLong("minimum_fetch_interval_in_seconds", dh0Var.b).commit();
                    break;
                }
                return null;
        }
    }
}
