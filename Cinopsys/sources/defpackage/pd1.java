package defpackage;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: loaded from: classes2.dex */
public final class pd1 extends cjk {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("BasePendingResult", bjb.C(i, "Don't know how to handle message: "), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).c(Status.z);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        if (pair.first != null) {
            w46.o();
            return;
        }
        try {
            throw null;
        } catch (RuntimeException e) {
            m35 m35Var = BasePendingResult.j;
            throw e;
        }
    }
}
