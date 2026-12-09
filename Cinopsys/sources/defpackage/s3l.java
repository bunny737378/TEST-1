package defpackage;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes2.dex */
public final class s3l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pvk t;
    public final /* synthetic */ AppMeasurementDynamiteService u;

    public /* synthetic */ s3l(AppMeasurementDynamiteService appMeasurementDynamiteService, pvk pvkVar, byte b) {
        this.q = b;
        this.t = pvkVar;
        this.u = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.q) {
            case 0:
                eal ealVarO = this.u.f.o();
                pvk pvkVar = this.t;
                ealVarO.P();
                ealVarO.a0();
                ealVarO.o0(new y9d(ealVarO, ealVarO.q0(false), pvkVar, (byte) 13));
                break;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.u;
                gcl gclVar = appMeasurementDynamiteService.f.A;
                f4l.k(gclVar);
                f4l f4lVar = appMeasurementDynamiteService.f;
                if (f4lVar.R != null && f4lVar.R.booleanValue()) {
                    z = true;
                }
                gclVar.T0(this.t, z);
                break;
        }
    }
}
