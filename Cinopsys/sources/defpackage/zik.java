package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class zik extends z26 {
    public final tyg R;

    public zik(Context context, Looper looper, bm2 bm2Var, tyg tygVar, xhk xhkVar, xhk xhkVar2) {
        super(context, looper, 270, bm2Var, xhkVar, xhkVar2);
        this.R = tygVar;
    }

    @Override // defpackage.nd1, defpackage.f50
    public final int i() {
        return 203400000;
    }

    @Override // defpackage.nd1
    public final /* synthetic */ IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof tik ? (tik) iInterfaceQueryLocalInterface : new tik(iBinder);
    }

    @Override // defpackage.nd1
    public final a85[] r() {
        return qt.g;
    }

    @Override // defpackage.nd1
    public final Bundle s() {
        tyg tygVar = this.R;
        tygVar.getClass();
        Bundle bundle = new Bundle();
        String str = tygVar.q;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // defpackage.nd1
    public final String v() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // defpackage.nd1
    public final String w() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // defpackage.nd1
    public final boolean x() {
        return true;
    }
}
