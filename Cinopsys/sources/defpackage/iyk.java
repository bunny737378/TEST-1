package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iyk implements suk, el4, gl4, jel {
    public final /* synthetic */ byte q;
    public static final /* synthetic */ iyk t = new iyk(0);
    public static final /* synthetic */ iyk u = new iyk(1);
    public static final /* synthetic */ iyk v = new iyk(2);
    public static final /* synthetic */ iyk w = new iyk(4);
    public static final /* synthetic */ iyk x = new iyk(5);
    public static final /* synthetic */ iyk y = new iyk(6);
    public static final /* synthetic */ iyk z = new iyk(7);
    public static final /* synthetic */ iyk A = new iyk(8);
    public static final /* synthetic */ iyk B = new iyk(9);
    public static final /* synthetic */ iyk C = new iyk(10);
    public static final /* synthetic */ iyk D = new iyk(12);
    public static final /* synthetic */ iyk E = new iyk(13);

    public /* synthetic */ iyk(byte b) {
        this.q = b;
    }

    @Override // defpackage.suk
    public final Object a() {
        switch (this.q) {
            case 0:
                List list = z0l.a;
                irk.t.get();
                return (Long) jrk.a.E(4, -1L, "measurement.test.long_flag").get();
            case 1:
                List list2 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(21, 50L, "measurement.experiment.max_ids").get()).longValue());
            case 2:
                List list3 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(66, 604800000L, "measurement.sdk.attribution.cache.ttl").get();
            case 3:
            case 11:
            default:
                return new Boolean(wrk.a());
            case 4:
                List list4 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(63, "measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion").get();
            case 5:
                List list5 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(14, "measurement.rb.attribution.event_params", "value|currency").get();
            case 6:
                List list6 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(59, 16L, "measurement.rb.attribution.max_retry_delay_seconds").get()).longValue());
            case 7:
                List list7 = z0l.a;
                eqk.t.get();
                return (Boolean) fqk.a.C(30, "measurement.config.notify_trigger_uris_on_backgrounded", true).get();
            case 8:
                List list8 = z0l.a;
                return (Boolean) xqk.b.get();
            case 9:
                List list9 = z0l.a;
                return Boolean.valueOf(crk.a());
            case 10:
                List list10 = z0l.a;
                return (Boolean) vrk.a.get();
            case 12:
                return new Boolean(((Boolean) brk.a.get()).booleanValue());
        }
    }

    @Override // defpackage.el4
    public final int b(Context context, String str, boolean z2) {
        return hl4.d(context, str, z2);
    }

    @Override // defpackage.el4
    public final int c(Context context, String str) {
        return hl4.a(context, str);
    }

    @Override // defpackage.gl4
    public final fl4 d(Context context, String str, el4 el4Var) {
        int iB;
        fl4 fl4Var = new fl4();
        int iC = el4Var.c(context, str);
        fl4Var.a = iC;
        int i = 1;
        int i2 = 0;
        if (iC != 0) {
            iB = el4Var.b(context, str, false);
            fl4Var.b = iB;
        } else {
            iB = el4Var.b(context, str, true);
            fl4Var.b = iB;
        }
        int i3 = fl4Var.a;
        if (i3 == 0) {
            if (iB == 0) {
                i = 0;
            }
            fl4Var.c = i;
            return fl4Var;
        }
        i2 = i3;
        if (i2 >= iB) {
            i = -1;
        }
        fl4Var.c = i;
        return fl4Var;
    }
}
