package defpackage;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: loaded from: classes2.dex */
public final class w1l implements Runnable {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ f4l t;
    public final /* synthetic */ long u;

    public /* synthetic */ w1l(f4l f4lVar, long j) {
        this.t = f4lVar;
        this.u = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        long j = this.u;
        f4l f4lVar = this.t;
        switch (b) {
            case 0:
                zrk zrkVar = f4lVar.v;
                u8l u8lVar = f4lVar.E;
                if (zrkVar.j0(null, z0l.g1)) {
                    f4l.l(u8lVar);
                    u8lVar.z0("legacy_initialize");
                }
                if (zrkVar.j0(null, z0l.l1) && zrkVar.j0(null, z0l.S0)) {
                    f4l.l(u8lVar);
                    u8lVar.B0("sdk_init", j);
                    break;
                }
                break;
            default:
                u8l u8lVar2 = f4lVar.E;
                f4l.l(u8lVar2);
                u8lVar2.B0("sdk_init", j);
                break;
        }
    }

    public w1l(AppMeasurementDynamiteService appMeasurementDynamiteService, f4l f4lVar, long j) {
        this.t = f4lVar;
        this.u = j;
    }
}
