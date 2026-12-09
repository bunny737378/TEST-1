package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ud5 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vd5 t;

    public /* synthetic */ ud5(vd5 vd5Var, byte b) {
        this.q = b;
        this.t = vd5Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0042 A[Catch: xd5 -> 0x00d7, TRY_LEAVE, TryCatch #3 {xd5 -> 0x00d7, blocks: (B:11:0x0021, B:21:0x0035, B:23:0x003d, B:24:0x0042), top: B:103:0x0021 }] */
    @Override // java.lang.Runnable
    public final void run() {
        ar0 ar0VarG;
        ar0 ar0VarG2;
        byte b = this.q;
        vd5 vd5Var = this.t;
        switch (b) {
            case 0:
                vd5Var.a();
                return;
            case 1:
                vd5Var.a();
                return;
            default:
                Object obj = vd5.l;
                synchronized (obj) {
                    nd5 nd5Var = vd5Var.a;
                    nd5Var.a();
                    pe8 pe8VarA = pe8.a(nd5Var.a);
                    try {
                        ar0VarG = vd5Var.c.G();
                        if (pe8VarA != null) {
                            pe8VarA.D();
                        }
                    } catch (Throwable th) {
                        if (pe8VarA != null) {
                            pe8VarA.D();
                        }
                        throw th;
                    }
                }
                try {
                    int i = ar0VarG.b;
                    boolean z = false;
                    if (i == 5) {
                        ar0VarG2 = vd5Var.g(ar0VarG);
                    } else {
                        if (i == 3) {
                            ar0VarG2 = vd5Var.g(ar0VarG);
                        } else if (!vd5Var.d.a(ar0VarG)) {
                            return;
                        } else {
                            ar0VarG2 = vd5Var.b(ar0VarG);
                        }
                    }
                    synchronized (obj) {
                        nd5 nd5Var2 = vd5Var.a;
                        nd5Var2.a();
                        pe8 pe8VarA2 = pe8.a(nd5Var2.a);
                        try {
                            vd5Var.c.A(ar0VarG2);
                            if (pe8VarA2 != null) {
                                pe8VarA2.D();
                            }
                        } catch (Throwable th2) {
                            if (pe8VarA2 != null) {
                                pe8VarA2.D();
                            }
                            throw th2;
                        }
                    }
                    synchronized (vd5Var) {
                        boolean z2 = ar0VarG2.b == 4;
                        String str = ar0VarG2.a;
                        if (z2 && !TextUtils.isEmpty(str)) {
                            if (TextUtils.equals(ar0VarG.a, str)) {
                                z = !(ar0VarG.b == 4);
                            } else {
                                z = true;
                            }
                        }
                        if (z) {
                            Iterator it = vd5Var.j.iterator();
                            if (it.hasNext()) {
                                lra.z(it.next());
                                throw null;
                            }
                        }
                    }
                    if (ar0VarG2.b == 4) {
                        String str2 = ar0VarG2.a;
                        synchronized (vd5Var) {
                            vd5Var.i = str2;
                        }
                    }
                    int i2 = ar0VarG2.b;
                    if (i2 == 5) {
                        vd5Var.h(new xd5());
                        return;
                    } else if (i2 == 2 || i2 == 1) {
                        vd5Var.h(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        vd5Var.i(ar0VarG2);
                        return;
                    }
                } catch (xd5 e) {
                    vd5Var.h(e);
                    return;
                }
        }
    }
}
