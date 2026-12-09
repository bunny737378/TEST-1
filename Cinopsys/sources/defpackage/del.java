package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes.dex */
public final class del implements h6l {
    public final ewk a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public del(AppMeasurementDynamiteService appMeasurementDynamiteService, ewk ewkVar) {
        this.b = appMeasurementDynamiteService;
        this.a = ewkVar;
    }

    @Override // defpackage.h6l
    public final void a(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.j(str, str2, bundle, j);
        } catch (RemoteException e) {
            f4l f4lVar = this.b.f;
            if (f4lVar != null) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.A.b("Event listener threw exception", e);
            }
        }
    }
}
