package defpackage;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n70 implements OnBackInvokedCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n70(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void onBackInvoked() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t70) obj).G();
                break;
            default:
                ((qph) obj).run();
                break;
        }
    }
}
