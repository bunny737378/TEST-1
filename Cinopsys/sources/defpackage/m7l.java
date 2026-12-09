package defpackage;

import android.os.Bundle;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes2.dex */
public final class m7l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Bundle t;
    public final /* synthetic */ u8l u;

    public /* synthetic */ m7l(u8l u8lVar, Bundle bundle, byte b) {
        this.q = b;
        this.t = bundle;
        this.u = u8lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        Bundle bundle = this.t;
        u8l u8lVar = this.u;
        switch (b) {
            case 0:
                u8lVar.P();
                u8lVar.a0();
                String string = bundle.getString("name");
                String string2 = bundle.getString("origin");
                ual.m(string);
                ual.m(string2);
                ual.p(bundle.get("value"));
                f4l f4lVar = (f4l) u8lVar.q;
                boolean zB = f4lVar.b();
                zrk zrkVar = f4lVar.v;
                if (!zB) {
                    k2l k2lVar = f4lVar.x;
                    f4l.m(k2lVar);
                    k2lVar.F.a("Conditional property not set since app measurement is disabled");
                } else {
                    acl aclVar = new acl(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
                    gcl gclVar = f4lVar.A;
                    x0l x0lVar = z0l.S0;
                    h0l h0lVarA0 = zrkVar.j0(null, x0lVar) ? u8lVar.A0() : h0l.s;
                    try {
                        f4l.k(gclVar);
                        itk itkVarJ0 = gclVar.J0(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, 0L, true, h0lVarA0);
                        itk itkVarJ1 = gclVar.J0(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, 0L, true, h0lVarA0);
                        itk itkVarJ2 = gclVar.J0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, 0L, true, h0lVarA0);
                        if (zrkVar.j0(null, x0lVar)) {
                            u8lVar.A0().l();
                        }
                        f4lVar.o().u0(new dpk(bundle.getString("app_id"), string2, aclVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), itkVarJ1, bundle.getLong("trigger_timeout"), itkVarJ0, bundle.getLong("time_to_live"), itkVarJ2));
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
                break;
            case 1:
                u8lVar.P();
                u8lVar.a0();
                String string3 = bundle.getString("name");
                ual.m(string3);
                f4l f4lVar2 = (f4l) u8lVar.q;
                if (!f4lVar2.b()) {
                    k2l k2lVar2 = f4lVar2.x;
                    f4l.m(k2lVar2);
                    k2lVar2.F.a("Conditional property not cleared since app measurement is disabled");
                } else {
                    acl aclVar2 = new acl(0L, null, string3, "");
                    try {
                        gcl gclVar2 = f4lVar2.A;
                        f4l.k(gclVar2);
                        itk itkVarJ3 = gclVar2.J0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), 0L, true, u8lVar.A0());
                        if (f4lVar2.v.j0(null, z0l.S0)) {
                            u8lVar.A0().l();
                        }
                        f4lVar2.o().u0(new dpk(bundle.getString("app_id"), "", aclVar2, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), itkVarJ3));
                    } catch (IllegalArgumentException unused2) {
                        return;
                    }
                }
                break;
            default:
                mxi mxiVar = u8lVar.L;
                f4l f4lVar3 = (f4l) u8lVar.q;
                if (!bundle.isEmpty()) {
                    h3l h3lVar = f4lVar3.w;
                    gcl gclVar3 = f4lVar3.A;
                    zrk zrkVar2 = f4lVar3.v;
                    k2l k2lVar3 = f4lVar3.x;
                    f4l.k(h3lVar);
                    Bundle bundle2 = new Bundle(h3lVar.O.w());
                    for (String str : bundle.keySet()) {
                        Object obj = bundle.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            f4l.k(gclVar3);
                            if (gcl.f0(obj)) {
                                gcl.t0(mxiVar, null, 27, null, null, 0);
                            }
                            f4l.m(k2lVar3);
                            k2lVar3.C.c(str, obj, "Invalid default event parameter type. Name, value");
                        } else if (gcl.G0(str)) {
                            f4l.m(k2lVar3);
                            k2lVar3.C.b("Invalid default event parameter name. Name", str);
                        } else if (obj == null) {
                            bundle2.remove(str);
                        } else {
                            f4l.k(gclVar3);
                            zrkVar2.getClass();
                            if (gclVar3.g0("param", str, 500, obj)) {
                                gclVar3.s0(bundle2, str, obj);
                            }
                        }
                    }
                    f4l.k(gclVar3);
                    gcl gclVar4 = ((f4l) zrkVar2.q).A;
                    f4l.k(gclVar4);
                    int i = gclVar4.M0(201500000) ? 100 : 25;
                    if (bundle2.size() > i) {
                        TreeSet<String> treeSet = new TreeSet(bundle2.keySet());
                        int size = treeSet.size();
                        treeSet.removeAll(gcl.z);
                        int size2 = size - treeSet.size();
                        for (String str2 : treeSet) {
                            size2++;
                            if (size2 > i) {
                                bundle2.remove(str2);
                            }
                        }
                        f4l.k(gclVar3);
                        gcl.t0(mxiVar, null, 26, null, null, 0);
                        f4l.m(k2lVar3);
                        k2lVar3.C.a("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    bundle = bundle2;
                }
                h3l h3lVar2 = f4lVar3.w;
                f4l.k(h3lVar2);
                h3lVar2.O.z(bundle);
                f4lVar3.o().e0(bundle);
                break;
        }
    }
}
