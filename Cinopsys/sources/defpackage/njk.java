package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;

/* JADX INFO: loaded from: classes2.dex */
public final class njk extends z26 {
    public final ojk R;

    public njk(Context context, Looper looper, bm2 bm2Var, ojk ojkVar, xhk xhkVar, xhk xhkVar2) {
        super(context, looper, 68, bm2Var, xhkVar, xhkVar2);
        ojkVar = ojkVar == null ? ojk.u : ojkVar;
        iik iikVar = new iik();
        iikVar.q = Boolean.FALSE;
        iikVar.q = Boolean.valueOf(ojkVar.q);
        iikVar.t = ojkVar.t;
        byte[] bArr = new byte[16];
        hjk.a.nextBytes(bArr);
        iikVar.t = Base64.encodeToString(bArr, 11);
        this.R = new ojk(iikVar);
    }

    @Override // defpackage.nd1, defpackage.f50
    public final int i() {
        return 12800000;
    }

    @Override // defpackage.nd1
    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof pjk ? (pjk) iInterfaceQueryLocalInterface : new pjk(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 1);
    }

    @Override // defpackage.nd1
    public final Bundle s() {
        ojk ojkVar = this.R;
        ojkVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", ojkVar.q);
        bundle.putString("log_session_id", ojkVar.t);
        return bundle;
    }

    @Override // defpackage.nd1
    public final String v() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // defpackage.nd1
    public final String w() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
