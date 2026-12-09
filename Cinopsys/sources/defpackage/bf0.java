package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.File;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bf0 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ bf0(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x034b  */
    @Override // defpackage.et5
    public final Object b() throws JSONException, InterruptedException {
        int largeMemoryClass;
        boolean z = true;
        Float fValueOf = null;
        JSONObject jSONObject = null;
        switch (this.q) {
            case 0:
                return nal.y((Object[]) this.t);
            case 1:
                return ri1.b((ri1) this.t);
            case 2:
                r5g r5gVar = (r5g) ((em1) this.t).b.listIterator();
                if (r5gVar.hasNext()) {
                    float fFloatValue = ((Number) ((et5) r5gVar.next()).b()).floatValue();
                    while (r5gVar.hasNext()) {
                        fFloatValue = Math.max(fFloatValue, ((Number) ((et5) r5gVar.next()).b()).floatValue());
                    }
                    fValueOf = Float.valueOf(fFloatValue);
                }
                if ((fValueOf != null ? fValueOf.floatValue() : 0.0f) >= 1.0f) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                ju1 ju1Var = (ju1) this.t;
                dpd dpdVar = ju1Var.I;
                if (dpdVar == null) {
                    dpdVar = new dpd();
                    ju1Var.I = dpdVar;
                }
                if (dpdVar.c() == null) {
                    dpdVar.e(rn3.Q(ju1Var));
                }
                return dpdVar;
            case 4:
                return ((Iterable) this.t).iterator();
            case 5:
                et5 et5Var = ((mo2) this.t).d0;
                if (et5Var != null) {
                    et5Var.b();
                }
                return Boolean.TRUE;
            case 6:
                return bn1.N((k3b) this.t);
            case 7:
                View view = ((x03) this.t).a;
                return a57.b(0L, 0L) ? h8e.q(view) : ez1.s(rn3.h(view.getContext()));
            case 8:
                return j33.b((j33) this.t);
            case 9:
                xzc xzcVar = (xzc) this.t;
                Date date = new Date();
                np4 np4Var = np4.q;
                ds4 ds4Var = new ds4(np4Var, yxi.NOT_REQUESTED);
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("subscriptions", new JSONObject());
                jSONObject3.put("non_subscriptions", new JSONObject());
                jSONObject2.put("subscriber", jSONObject3);
                cm3.Companion.getClass();
                xzcVar.m(new pl3(ds4Var, np4Var, np4Var, date, 3, date, "$RC_PREVIEW_MODE_USER", null, null, jSONObject2, cm3.DEFAULT, true, tp4.q));
                return woi.a;
            case 10:
                m64 m64Var = (m64) this.t;
                se8 se8Var = se8.VERBOSE;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.v("[Purchases] - " + se8Var.name(), "Diagnostics collection disabled. Deleting the diagnostics file.");
                }
                m64Var.c.G();
                return woi.a;
            case 11:
                File file = (File) this.t;
                synchronized (fb5.e) {
                    fb5.d.remove(file.getAbsolutePath());
                }
                return woi.a;
            case 12:
                ((ze5) this.t).a.await();
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                File cacheDir = ((Context) ((tq0) this.t).a).getCacheDir();
                if (cacheDir != null) {
                    return new File(cacheDir, "rc_paywall_fonts");
                }
                return null;
            case 14:
                wr5 wr5Var = (wr5) this.t;
                Context context = wr5Var.q;
                String str = wr5Var.t;
                vr5 vr5Var = (str == null || !wr5Var.v) ? new vr5(context, wr5Var.t, new vgl((byte) 13), wr5Var.u, wr5Var.w) : new vr5(context, new File(context.getNoBackupFilesDir(), str).getAbsolutePath(), new vgl((byte) 13), wr5Var.u, wr5Var.w);
                vr5Var.setWriteAheadLoggingEnabled(wr5Var.y);
                return vr5Var;
            case 15:
                return new ysf(((w86) this.t).a.t0);
            case 16:
                h16 h16Var = (h16) this.t;
                if (cf4.b(h16Var.p.h, 0.0f) <= 0 && bki.G(h16Var.p.a)) {
                    z = false;
                }
                h16Var.q0 = z;
                return woi.a;
            case 17:
                String str2 = ((v66) this.t).h;
                if (xcg.X0(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    try {
                        jSONObject = new JSONObject(str2);
                    } catch (JSONException e) {
                        Log.e("[Purchases] - ERROR", "Failed to parse payload as JSON: ".concat(str2), e);
                    }
                    if (jSONObject != null) {
                        return jSONObject;
                    }
                }
                return new JSONObject();
            case 18:
                return ((q86) this.t).c();
            case 19:
                ((ti8) this.t).P("android.permission.POST_NOTIFICATIONS", null);
                return woi.a;
            case 20:
                ((gt5) this.t).j(x84.INSTANCE);
                return woi.a;
            case 21:
                return Integer.valueOf(((qx3) this.t).p());
            case 22:
                u54 u54Var = ((it6) this.t).a;
                synchronized (u54Var) {
                    SharedPreferences.Editor editorEdit = u54Var.a.edit();
                    for (String str3 : u54Var.a.getAll().keySet()) {
                        if (str3 != null && edg.E0(str3, u54Var.g, false)) {
                            editorEdit.remove(str3);
                        }
                    }
                    editorEdit.apply();
                }
                return woi.a;
            case 23:
                Context context2 = (Context) ((v70) this.t).q;
                double d = 0.2d;
                try {
                    Object systemService = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    if (((ActivityManager) systemService).isLowRamDevice()) {
                        d = 0.15d;
                    }
                } catch (Exception unused) {
                }
                if (0.0d > d || d > 1.0d) {
                    ds.i("percent must be in the range [0.0, 1.0].");
                    return null;
                }
                xv2 xv2Var = new xv2();
                try {
                    Object systemService2 = context2.getSystemService((Class<Object>) ActivityManager.class);
                    systemService2.getClass();
                    ActivityManager activityManager = (ActivityManager) systemService2;
                    largeMemoryClass = (context2.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    break;
                } catch (Exception unused2) {
                    largeMemoryClass = 256;
                }
                return new fzc(new mzc((long) (d * (((long) largeMemoryClass) << 20)), xv2Var), xv2Var);
            case 24:
                return Float.valueOf(v76.H(((hc3) this.t).i()));
            case 25:
                Object systemService3 = ((gt) ((ai2) this.t).t).getContext().getSystemService("input_method");
                systemService3.getClass();
                return (InputMethodManager) systemService3;
            case 26:
                WorkDatabase_Impl workDatabase_Impl = ((y87) this.t).a;
                if (workDatabase_Impl.j() && !workDatabase_Impl.m()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 27:
                return ((dki) this.t).q.a();
            case 28:
                return if8.c((String) this.t);
            default:
                gd4 gd4Var = ((im7) this.t).j;
                if (gd4Var != null) {
                    leg.u0(gd4Var);
                }
                return woi.a;
        }
    }
}
