package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class p70 extends p4 {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ t70 d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p70(t70 t70Var, Context context) {
        super(t70Var);
        this.d = t70Var;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // defpackage.p4
    public final IntentFilter e() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // defpackage.p4
    public final void p() {
        byte b = this.c;
        t70 t70Var = this.d;
        switch (b) {
            case 0:
                t70Var.r(true, true);
                break;
            default:
                t70Var.r(true, true);
                break;
        }
    }

    public final int v() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return !((PowerManager) obj).isPowerSaveMode() ? 1 : 2;
            default:
                w1 w1Var = (w1) obj;
                vji vjiVar = (vji) w1Var.v;
                LocationManager locationManager = (LocationManager) w1Var.u;
                if (vjiVar.b <= System.currentTimeMillis()) {
                    Context context = (Context) w1Var.t;
                    Location lastKnownLocation2 = null;
                    if (q7b.F(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (q7b.F(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 != null && (location == null || lastKnownLocation2.getTime() > location.getTime())) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        uji ujiVar = uji.d;
                        if (ujiVar == null) {
                            ujiVar = new uji();
                            uji.d = ujiVar;
                        }
                        uji ujiVar2 = ujiVar;
                        ujiVar2.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        ujiVar2.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z = ujiVar2.c;
                        long j2 = ujiVar2.b;
                        long j3 = ujiVar2.a;
                        ujiVar2.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j4 = ujiVar2.b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        vjiVar.a = z;
                        vjiVar.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = vjiVar.a;
                }
                return !z ? 1 : 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p70(t70 t70Var, w1 w1Var) {
        super(t70Var);
        this.d = t70Var;
        this.e = w1Var;
    }
}
