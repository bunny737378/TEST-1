package defpackage;

import android.os.Trace;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ts implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt t;

    public /* synthetic */ ts(gt gtVar, byte b) {
        this.q = b;
        this.t = gtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        gt gtVar = this.t;
        switch (b) {
            case 0:
                je0 je0Var = gtVar.A;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!je0Var.isEmpty()) {
                    try {
                        ((et5) je0Var.removeLast()).b();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Trace.endSection();
                return;
            default:
                gtVar.R0 = false;
                MotionEvent motionEvent = gtVar.H0;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    gtVar.K(motionEvent);
                    return;
                } else {
                    ds.r("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
        }
    }
}
