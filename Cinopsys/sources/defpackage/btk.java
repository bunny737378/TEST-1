package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class btk extends cjk {
    public final /* synthetic */ nd1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public btk(nd1 nd1Var, Looper looper) {
        super(looper, (byte) 3);
        this.a = nd1Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        fkk fkkVar;
        nd1 nd1Var = this.a;
        int i = nd1Var.O.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (fkkVar = (fkk) message.obj) != null) {
                synchronized (fkkVar) {
                    fkkVar.a = null;
                }
                nd1 nd1Var2 = fkkVar.c;
                synchronized (nd1Var2.D) {
                    nd1Var2.D.remove(fkkVar);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !nd1Var.d()) {
            fkk fkkVar2 = (fkk) message.obj;
            if (fkkVar2 != null) {
                synchronized (fkkVar2) {
                    fkkVar2.a = null;
                }
                nd1 nd1Var3 = fkkVar2.c;
                synchronized (nd1Var3.D) {
                    nd1Var3.D.remove(fkkVar2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            nd1Var.L = new x43(message.arg2, null, null);
            if (!nd1Var.M) {
                TextUtils.isEmpty(nd1Var.v());
            }
            x43 x43Var = nd1Var.L;
            if (x43Var == null) {
                x43Var = new x43(8, null, null);
            }
            nd1Var.B.a(x43Var);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            x43 x43Var2 = nd1Var.L;
            if (x43Var2 == null) {
                x43Var2 = new x43(8, null, null);
            }
            nd1Var.B.a(x43Var2);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            nd1Var.B.a(new x43(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            nd1Var.A(5, null);
            kd1 kd1Var = nd1Var.G;
            if (kd1Var != null) {
                kd1Var.f(message.arg2);
            }
            System.currentTimeMillis();
            nd1Var.z(5, 1, null);
            return;
        }
        if (i4 == 2 && !nd1Var.g()) {
            fkk fkkVar3 = (fkk) message.obj;
            if (fkkVar3 != null) {
                synchronized (fkkVar3) {
                    fkkVar3.a = null;
                }
                nd1 nd1Var4 = fkkVar3.c;
                synchronized (nd1Var4.D) {
                    nd1Var4.D.remove(fkkVar3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", bjb.s(new StringBuilder(String.valueOf(i5).length() + 34), "Don't know how to handle message: ", i5), new Exception());
            return;
        }
        fkk fkkVar4 = (fkk) message.obj;
        synchronized (fkkVar4) {
            bool = fkkVar4.a;
            if (fkkVar4.b) {
                String string = fkkVar4.toString();
                StringBuilder sb = new StringBuilder(string.length() + 47);
                sb.append("Callback proxy ");
                sb.append(string);
                sb.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb.toString());
            }
        }
        if (bool != null) {
            nd1 nd1Var5 = fkkVar4.f;
            int i6 = fkkVar4.d;
            if (i6 != 0) {
                nd1Var5.A(1, null);
                Bundle bundle = fkkVar4.e;
                fkkVar4.b(new x43(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!fkkVar4.a()) {
                nd1Var5.A(1, null);
                fkkVar4.b(new x43(8, null, null));
            }
        }
        synchronized (fkkVar4) {
            fkkVar4.b = true;
        }
        synchronized (fkkVar4) {
            fkkVar4.a = null;
        }
        nd1 nd1Var6 = fkkVar4.c;
        synchronized (nd1Var6.D) {
            nd1Var6.D.remove(fkkVar4);
        }
    }
}
