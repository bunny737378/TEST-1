package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class y6l implements Runnable {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public y6l(u8l u8lVar, AtomicReference atomicReference, String str, String str2, boolean z) {
        this.w = atomicReference;
        this.t = str;
        this.u = str2;
        this.v = z;
        Objects.requireNonNull(u8lVar);
        this.x = u8lVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleG1;
        CharSequence charSequence;
        j6l j6lVar;
        Object obj;
        Uri uri;
        byte b = this.q;
        Object obj2 = this.w;
        Object obj3 = this.x;
        switch (b) {
            case 0:
                eal ealVarO = ((AppMeasurementDynamiteService) obj3).f.o();
                ealVarO.P();
                ealVarO.a0();
                ealVarO.o0(new f9l(ealVarO, this.t, this.u, ealVarO.q0(false), this.v, (pvk) obj2));
                break;
            case 1:
                eal ealVarO2 = ((f4l) ((u8l) obj3).q).o();
                ealVarO2.P();
                ealVarO2.a0();
                ealVarO2.o0(new f9l(ealVarO2, (AtomicReference) obj2, this.t, this.u, ealVarO2.q0(false), this.v));
                break;
            default:
                u8l u8lVar = (u8l) ((eb2) obj3).t;
                u8lVar.P();
                j6l j6lVar2 = u8lVar.E;
                f4l f4lVar = (f4l) u8lVar.q;
                String str = this.u;
                Uri uri2 = (Uri) obj2;
                try {
                    gcl gclVar = f4lVar.A;
                    k2l k2lVar = f4lVar.x;
                    zrk zrkVar = f4lVar.v;
                    f4l.k(gclVar);
                    String str2 = "utm_campaign";
                    String str3 = "gclid";
                    if (TextUtils.isEmpty(str)) {
                        bundleG1 = null;
                    } else if (TextUtils.isEmpty(str) || !(str.contains("gclid") || str.contains("gbraid") || str.contains("utm_campaign") || str.contains("utm_source") || str.contains("utm_medium") || str.contains("utm_id") || str.contains("dclid") || str.contains("srsltid") || str.contains("sfmc_id"))) {
                        k2l k2lVar2 = ((f4l) gclVar.q).x;
                        f4l.m(k2lVar2);
                        k2lVar2.E.a("Activity created with data 'referrer' without required params");
                        bundleG1 = null;
                    } else {
                        String[] strArr = gcl.y;
                        bundleG1 = gclVar.g1(Uri.parse("https://google.com/search?".concat(str)));
                        if (bundleG1 != null) {
                            bundleG1.putString("_cis", "referrer");
                        }
                    }
                    boolean z = this.v;
                    String str4 = this.t;
                    if (z) {
                        f4l.k(gclVar);
                        Bundle bundleG2 = gclVar.g1(uri2);
                        charSequence = "utm_source";
                        if (bundleG2 != null) {
                            bundleG2.putString("_cis", "intent");
                            if (!bundleG2.containsKey("gclid") && bundleG1 != null && bundleG1.containsKey("gclid")) {
                                bundleG2.putString("_cer", "gclid=" + bundleG1.getString("gclid"));
                            }
                            kqk.a();
                            if (zrkVar.j0(null, z0l.E0) && gcl.x0(f4lVar.q().f0())) {
                                gclVar.f1(bundleG2, uri2, true);
                            }
                            u8lVar.k0(str4, "_cmp", bundleG2);
                            j6lVar = j6lVar2;
                            j6lVar.b(str4, bundleG2);
                        } else {
                            str3 = "gclid";
                            str2 = "utm_campaign";
                            j6lVar = j6lVar2;
                            kqk.a();
                            if (zrkVar.j0(null, z0l.E0) && gcl.x0(f4lVar.q().f0()) && uri2.isHierarchical()) {
                                Bundle bundle = new Bundle();
                                gclVar.f1(bundle, uri2, false);
                                bundle.putString("_cis", "intent");
                                u8lVar.k0(str4, "_cmp", bundle);
                            }
                        }
                    } else {
                        charSequence = "utm_source";
                        str3 = "gclid";
                        str2 = "utm_campaign";
                        j6lVar = j6lVar2;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        f4l.m(k2lVar);
                        h2l h2lVar = k2lVar.E;
                        h2lVar.b("Activity created with referrer", str);
                        if (zrkVar.j0(null, z0l.D0)) {
                            if (bundleG1 != null) {
                                kqk.a();
                                if (zrkVar.j0(null, z0l.E0)) {
                                    f4l.k(gclVar);
                                    if (gcl.x0(f4lVar.q().f0()) && (uri = Uri.parse("https://google.com/search?".concat(String.valueOf(str)))) != null) {
                                        gclVar.f1(bundleG1, uri, true);
                                    }
                                }
                                u8lVar.k0(str4, "_cmp", bundleG1);
                                j6lVar.b(str4, bundleG1);
                                obj = null;
                            } else {
                                f4l.m(k2lVar);
                                h2lVar.b("Referrer does not contain valid parameters", str);
                                kqk.a();
                                obj = null;
                                if (zrkVar.j0(null, z0l.E0)) {
                                    f4l.k(gclVar);
                                    if (gcl.x0(f4lVar.q().f0())) {
                                        Uri uri3 = Uri.parse("https://google.com/search?".concat(String.valueOf(str)));
                                        Bundle bundle2 = new Bundle();
                                        gclVar.f1(bundle2, uri3, false);
                                        bundle2.putString("_cis", "referrer");
                                        u8lVar.k0(str4, "_cmp", bundle2);
                                    }
                                }
                            }
                            f4lVar.C.getClass();
                            u8lVar.n0("auto", "_ldl", obj, true, System.currentTimeMillis());
                        } else if (!str.contains(str3) || (!str.contains(str2) && !str.contains(charSequence) && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                            f4l.m(k2lVar);
                            h2lVar.a("Activity created with data 'referrer' without required params");
                        } else if (!TextUtils.isEmpty(str)) {
                            f4lVar.C.getClass();
                            u8lVar.n0("auto", "_ldl", str, true, System.currentTimeMillis());
                        }
                    }
                } catch (RuntimeException e) {
                    k2l k2lVar3 = ((f4l) u8lVar.q).x;
                    f4l.m(k2lVar3);
                    k2lVar3.x.b("Throwable caught in handleReferrerForOnActivityCreated", e);
                }
                break;
        }
    }

    public y6l(AppMeasurementDynamiteService appMeasurementDynamiteService, pvk pvkVar, String str, String str2, boolean z) {
        this.w = pvkVar;
        this.t = str;
        this.u = str2;
        this.v = z;
        this.x = appMeasurementDynamiteService;
    }

    public y6l(eb2 eb2Var, boolean z, Uri uri, String str, String str2) {
        this.v = z;
        this.w = uri;
        this.t = str;
        this.u = str2;
        this.x = eb2Var;
    }
}
