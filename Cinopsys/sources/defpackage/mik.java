package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class mik extends cjk {
    public final Context a;
    public final /* synthetic */ d36 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mik(d36 d36Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 0);
        this.b = d36Var;
        this.a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
            return;
        }
        int i2 = e36.a;
        d36 d36Var = this.b;
        Context context = this.a;
        int iB = d36Var.b(context, i2);
        AtomicBoolean atomicBoolean = m46.a;
        if (iB == 1 || iB == 2 || iB == 3 || iB == 9) {
            Intent intentA = d36Var.a(iB, context, "n");
            d36Var.d(context, iB, intentA == null ? null : dbb.A(context, intentA));
        }
    }
}
