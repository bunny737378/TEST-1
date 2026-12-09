package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bob implements Runnable {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ bob(ty2 ty2Var, String str, boolean z, wl3 wl3Var) {
        this.u = ty2Var;
        this.v = str;
        this.t = z;
        this.w = wl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        Object obj = this.w;
        Object obj2 = this.v;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                ty2 ty2Var = (ty2) obj3;
                String str = (String) obj2;
                wl3 wl3Var = (wl3) obj;
                ((vg1) ty2Var.v).p(new wl3(ty2Var, this.t, str, wl3Var, (byte) 1), new pn6(wl3Var, (byte) 20), str);
                break;
            default:
                kbe kbeVar = (kbe) obj3;
                rf3 rf3Var = (rf3) obj2;
                lz4 lz4Var = (lz4) obj;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                kbeVar.b.e(rf3Var, lz4Var.a, this.t);
                break;
        }
    }

    public /* synthetic */ bob(kbe kbeVar, rf3 rf3Var, lz4 lz4Var, boolean z) {
        this.u = kbeVar;
        this.v = rf3Var;
        this.w = lz4Var;
        this.t = z;
    }
}
