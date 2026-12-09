package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gyk implements suk, h0l, gl4, ook {
    public final /* synthetic */ byte q;
    public static final /* synthetic */ gyk t = new gyk(0);
    public static final /* synthetic */ gyk u = new gyk(1);
    public static final /* synthetic */ gyk v = new gyk(2);
    public static final /* synthetic */ gyk w = new gyk(3);
    public static final /* synthetic */ gyk x = new gyk(4);
    public static final /* synthetic */ gyk y = new gyk(5);
    public static final /* synthetic */ gyk z = new gyk(6);
    public static final /* synthetic */ gyk A = new gyk(7);
    public static final /* synthetic */ gyk B = new gyk(8);
    public static final /* synthetic */ gyk C = new gyk(9);
    public static final /* synthetic */ gyk D = new gyk(11);
    public static final /* synthetic */ gyk E = new gyk(12);
    public static final /* synthetic */ gyk F = new gyk(13);

    public /* synthetic */ gyk(byte b) {
        this.q = b;
    }

    @Override // defpackage.suk
    public final Object a() {
        switch (this.q) {
            case 0:
                List list = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(72, 100L, "measurement.upload.max_bundles").get()).longValue());
            case 1:
                List list2 = z0l.a;
                irk.t.get();
                y9e y9eVar = jrk.a;
                AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) y9eVar.t;
                idl idlVar = (idl) atomicReferenceArray.get(2);
                idl idlVar2 = idlVar;
                if (idlVar == null) {
                    fdl fdlVar = new fdl((u93) ((b0l) y9eVar.u).t);
                    boolean zH = vck.h(atomicReferenceArray, fdlVar);
                    idlVar2 = fdlVar;
                    if (!zH) {
                        idl idlVar3 = (idl) atomicReferenceArray.get(2);
                        idlVar3.getClass();
                        idlVar2 = idlVar3;
                    }
                }
                return (Double) idlVar2.get();
            case 2:
                List list3 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(3, 100L, "measurement.max_bundles_per_iteration").get()).longValue());
            case 3:
                List list4 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(25, 7L, "measurement.rb.attribution.client.min_ad_services_version").get()).longValue());
            case 4:
                List list5 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(61, "measurement.rb.attribution.uri_authority", "google-analytics.com").get();
            case 5:
                List list6 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(85, "measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot").get();
            case 6:
                List list7 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(62, 864000000L, "measurement.rb.attribution.max_queue_time").get();
            case 7:
                List list8 = z0l.a;
                eqk.t.get();
                return (Boolean) fqk.a.C(2, "measurement.config.bundle_for_all_apps_on_backgrounded", true).get();
            case 8:
                List list9 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(11, 3600000L, "45769094").get();
            case 9:
                List list10 = z0l.a;
                return (Boolean) xqk.c.get();
            case 10:
            default:
                return new Boolean(((Boolean) prk.a.get()).booleanValue());
            case 11:
                List list11 = z0l.a;
                return Boolean.valueOf(uqk.b());
            case 12:
                List list12 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(0, 10000L, "measurement.ad_id_cache_time").get();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r3
      0x001b: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // defpackage.gl4
    public final fl4 d(Context context, String str, el4 el4Var) {
        fl4 fl4Var = new fl4();
        fl4Var.a = el4Var.c(context, str);
        int i = 1;
        int iB = el4Var.b(context, str, true);
        fl4Var.b = iB;
        int i2 = fl4Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (iB == 0) {
                i = 0;
            } else if (i2 >= iB) {
                i = -1;
            }
        } else if (i2 >= iB) {
            i = -1;
        }
        fl4Var.c = i;
        return fl4Var;
    }

    @Override // defpackage.h0l
    public final void b(String str, String str2) {
    }
}
