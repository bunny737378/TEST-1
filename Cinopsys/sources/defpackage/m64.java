package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class m64 {
    public static final UUID i;
    public final k90 a;
    public final f64 b;
    public final pe8 c;
    public final sc4 d;
    public final UUID e;
    public final AtomicReference f;
    public final Map g;
    public v70 h;

    static {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        i = uuidRandomUUID;
    }

    public m64(k90 k90Var, f64 f64Var, pe8 pe8Var, sc4 sc4Var) {
        UUID uuid = i;
        uuid.getClass();
        this.a = k90Var;
        this.b = f64Var;
        this.c = pe8Var;
        this.d = sc4Var;
        this.e = uuid;
        this.f = new AtomicReference(l64.UNDETERMINED);
        this.g = k90Var.c == kag.PLAY_STORE ? zsk.F(jk8.S(new k3b("play_store_version", k90Var.o), new k3b("play_services_version", k90Var.p))) : np4.q;
    }

    public final void a(Boolean bool) {
        byte b = 0;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        l64 l64Var = zBooleanValue ? l64.ENABLED : l64.DISABLED;
        if (this.f.getAndSet(l64Var) != l64Var) {
            se8 se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                String strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                StringBuilder sb = new StringBuilder("Diagnostics collection ");
                sb.append(zBooleanValue ? "enabled" : "disabled");
                sb.append(" (remote setting: ");
                sb.append(bool);
                sb.append(", SDK configuration: false).");
                Log.d(strL, sb.toString());
            }
            if (!zBooleanValue) {
                this.d.a(new qs(new bf0(this, (byte) 10), (byte) 3), lz3.NONE);
                return;
            }
            v70 v70Var = this.h;
            if (v70Var != null) {
                ((sc4) v70Var.w).a(new qs(new j64(v70Var, b), (byte) 2), lz3.NONE);
            }
        }
    }

    public final void b(ujc ujcVar) {
        String str;
        String str2 = ujcVar.t;
        wjc wjcVar = ujcVar.q;
        if (wjcVar == wjc.UnsupportedError && e77.i(str2, "Offline entitlements are not supported for one time purchases. Found one time purchases. See for more info: https://rev.cat/offline-entitlements")) {
            str = "one_time_purchase_found";
        } else {
            str = (wjcVar == wjc.CustomerInfoError && e77.i(str2, "Product entitlement mapping is required for offline entitlements. Skipping offline customer info calculation.")) ? "no_entitlement_mapping_available" : "unknown";
        }
        c(e64.ERROR_ENTERING_OFFLINE_ENTITLEMENTS_MODE, jk8.S(new k3b("offline_entitlement_error_reason", str), new k3b("error_message", wjcVar.b() + " Underlying error: " + str2)));
    }

    public final void c(e64 e64Var, Map map) {
        d64 d64Var = new d64(e64Var, jk8.W(this.g, map), this.e);
        if (this.f.get() == l64.DISABLED) {
            return;
        }
        this.d.a(new qs(new tt(this, new tt(this, d64Var, (byte) 9), (byte) 10), (byte) 3), lz3.NONE);
    }

    public final void d(d64 d64Var) {
        Object obj = this.f.get();
        l64 l64Var = l64.DISABLED;
        se8 se8Var = se8.VERBOSE;
        if (obj == l64Var) {
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Diagnostics collection is disabled. Dropping entry: " + d64Var.b);
                return;
            }
            return;
        }
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Tracking diagnostics entry: " + d64Var);
        }
        try {
            this.b.g(d64Var);
            v70 v70Var = this.h;
            if (v70Var != null) {
                ((sc4) v70Var.w).a(new qs(new j64(v70Var, (byte) 1), (byte) 2), lz3.NONE);
            }
        } catch (IOException e) {
            se8 se8Var2 = se8.VERBOSE;
            if (m23.a.compareTo(se8Var2) <= 0) {
                Log.v(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), "Error tracking diagnostics entry: " + e);
            }
        }
    }

    public final void e(Integer num, String str, long j) {
        c(e64.RESTORE_PURCHASES_RESULT, zsk.F(jk8.S(new k3b("error_code", num), new k3b("error_message", str), new k3b("response_time_millis", Long.valueOf(uk4.d(j))))));
    }
}
