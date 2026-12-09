package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.util.Log;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class vtk extends ResultReceiver {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vtk(xg1 xg1Var, Handler handler, cc ccVar) {
        super(handler);
        this.t = ccVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) throws IOException {
        xx6 xx6Var;
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                cc ccVar = (cc) obj;
                if (bundle == null) {
                    xx6Var = new xx6((byte) 0);
                } else {
                    int i2 = nuk.a;
                    int i3 = bundle.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
                    bundle.getString("IN_APP_MESSAGE_PURCHASE_TOKEN");
                    bundle.getString("IN_APP_MESSAGE_PURCHASE_ID");
                    xx6Var = new xx6(i3, (byte) 0);
                }
                qs7 qs7Var = (qs7) ccVar.t;
                int i4 = xx6Var.t;
                if (i4 == 0) {
                    se8 se8Var = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.v("[Purchases] - " + se8Var.name(), "No Google Play in-app message was available.");
                    }
                } else if (i4 == 1) {
                    se8 se8Var2 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        q8k.i(se8Var2, new StringBuilder("[Purchases] - "), "Subscription status was updated from in-app message.");
                    }
                    qs7Var.b();
                } else {
                    Log.e("[Purchases] - ERROR", String.format("Unexpected billing code: %s", Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1)));
                }
                break;
            default:
                ((jyg) obj).b(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vtk(Handler handler, jyg jygVar) {
        super(handler);
        this.t = jygVar;
    }
}
