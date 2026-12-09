package defpackage;

import android.os.StrictMode;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rdl implements cu5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rdl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.cu5
    public final /* synthetic */ Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Log.w("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(((xdl) obj2).c)), (Throwable) obj);
                return null;
            default:
                afl aflVar = (afl) obj2;
                ycl yclVar = (ycl) obj;
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                try {
                    try {
                        synchronized (afl.i) {
                            afl.c((String) aflVar.f.get(), yclVar.t(), "ce-tmp");
                            aflVar.g = yclVar.t();
                            break;
                        }
                        synchronized (afl.j) {
                            afl.c((String) aflVar.h.get(), yclVar.u(), "de-tmp");
                            yclVar.u();
                            break;
                        }
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        return null;
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
        }
    }
}
