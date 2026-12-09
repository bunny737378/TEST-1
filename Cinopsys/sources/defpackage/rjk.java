package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class rjk extends z26 {
    public final Bundle R;

    public rjk(Context context, Looper looper, bm2 bm2Var, xhk xhkVar, xhk xhkVar2) {
        super(context, looper, 219, bm2Var, xhkVar, xhkVar2);
        Bundle bundle = new Bundle();
        bundle.putString("session_id", null);
        this.R = bundle;
    }

    @Override // defpackage.nd1, defpackage.f50
    public final int i() {
        return 17895000;
    }

    @Override // defpackage.nd1
    public final IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.IAuthorizationService");
        return iInterfaceQueryLocalInterface instanceof tjk ? (tjk) iInterfaceQueryLocalInterface : new tjk(iBinder, "com.google.android.gms.auth.api.identity.internal.IAuthorizationService", (byte) 1);
    }

    @Override // defpackage.nd1
    public final a85[] r() {
        return o7g.h;
    }

    @Override // defpackage.nd1
    public final Bundle s() {
        return this.R;
    }

    @Override // defpackage.nd1
    public final String v() {
        return "com.google.android.gms.auth.api.identity.internal.IAuthorizationService";
    }

    @Override // defpackage.nd1
    public final String w() {
        return "com.google.android.gms.auth.api.identity.service.authorization.START";
    }

    @Override // defpackage.nd1
    public final boolean x() {
        return true;
    }
}
