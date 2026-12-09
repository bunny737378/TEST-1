package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ww2 implements vw2, kfg, ka3, yy3, bvg {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ww2(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.yy3
    public final void a(hgc hgcVar) {
        yy3 yy3Var = (yy3) this.t;
        yy3 yy3Var2 = (yy3) this.u;
        yy3Var.a(hgcVar);
        yy3Var2.a(hgcVar);
    }

    @Override // defpackage.bvg
    public final Object f() {
        byte b = this.q;
        Object obj = this.u;
        tq0 tq0Var = (tq0) this.t;
        switch (b) {
            case 6:
                ArrayList arrayList = (ArrayList) obj;
                ijd ijdVar = (ijd) tq0Var.c;
                ijdVar.getClass();
                if (arrayList.iterator().hasNext()) {
                    ijdVar.c().compileStatement("DELETE FROM events WHERE _id in ".concat(ijd.r(arrayList))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((ijd) tq0Var.i).m(((Integer) entry.getValue()).intValue(), ne8.y, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.vw2
    public final Object g(v70 v70Var) {
        byte b = this.q;
        Object obj = this.u;
        String str = (String) this.t;
        switch (b) {
            case 0:
                dw2 dw2Var = (dw2) obj;
                try {
                    Trace.beginSection(str);
                    return dw2Var.f.g(v70Var);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) v70Var.a(Context.class);
                byte b2 = ((qp3) obj).q;
                String strValueOf = "";
                switch (b2) {
                    case 14:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case 15:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 16:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.a(installerPackageName);
                        }
                        break;
                }
                return new sq0(str, strValueOf);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x015a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0160  */
    /* JADX WARN: Code duplicated, block: B:108:0x016e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0185  */
    /* JADX WARN: Code duplicated, block: B:152:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5 A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #8 {all -> 0x0133, blocks: (B:11:0x003c, B:13:0x003f, B:14:0x0040, B:17:0x0054, B:58:0x00c1, B:60:0x00c5, B:62:0x00c8, B:65:0x00cb, B:68:0x00ce, B:61:0x00c6), top: B:158:0x0018, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #8 {all -> 0x0133, blocks: (B:11:0x003c, B:13:0x003f, B:14:0x0040, B:17:0x0054, B:58:0x00c1, B:60:0x00c5, B:62:0x00c8, B:65:0x00cb, B:68:0x00ce, B:61:0x00c6), top: B:158:0x0018, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0103  */
    /* JADX WARN: Code duplicated, block: B:84:0x0111  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [e33] */
    /* JADX WARN: Type inference failed for: r11v16, types: [nfl] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v50, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r11v61 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Integer, java.lang.Object] */
    @Override // defpackage.ka3
    public final Object h(nfl nflVar) throws Throwable {
        InputStream errorStream;
        ?? r8;
        ?? ValueOf;
        String strF;
        String strF2;
        te5 te5Var;
        switch (this.q) {
            case 2:
                z23 z23Var = (z23) this.t;
                Date date = (Date) this.u;
                if (nflVar.j()) {
                    g33 g33Var = (g33) z23Var.g;
                    synchronized (g33Var.b) {
                        g33Var.a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
                        break;
                    }
                } else {
                    Exception excG = nflVar.g();
                    if (excG != null) {
                        boolean z = excG instanceof re5;
                        g33 g33Var2 = (g33) z23Var.g;
                        Object obj = g33Var2.b;
                        if (!z) {
                            synchronized (obj) {
                                g33Var2.a.edit().putInt("last_fetch_status", 1).apply();
                            }
                        } else {
                            synchronized (obj) {
                                g33Var2.a.edit().putInt("last_fetch_status", 2).apply();
                            }
                        }
                    }
                    break;
                }
                return nflVar;
            default:
                ?? r0 = (e33) this.t;
                ?? inputStream = (nfl) this.u;
                ?? r5 = 0;
                try {
                    try {
                        if (!inputStream.j()) {
                            throw new IOException(inputStream.g());
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) inputStream.h();
                        r0.f = httpURLConnection;
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            errorStream = r0.f.getErrorStream();
                            try {
                                int responseCode = r0.f.getResponseCode();
                                ValueOf = Integer.valueOf(responseCode);
                                if (responseCode == 200) {
                                    try {
                                        synchronized (r0) {
                                            r0.c = 8;
                                        }
                                        r0.p.e(0, g33.f);
                                        p23 p23VarJ = r0.j(r0.f);
                                        r0.g = p23VarJ;
                                        p23VarJ.d();
                                    } catch (IOException e) {
                                        e = e;
                                        if (r0.e) {
                                            synchronized (r0) {
                                                try {
                                                    r0.c = 8;
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        } else {
                                            Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                                        }
                                        r0.b(inputStream, errorStream);
                                        synchronized (r0) {
                                            r0.b = false;
                                        }
                                        if (!r0.e || (ValueOf != 0 && !e33.d(ValueOf.intValue()))) {
                                            if (ValueOf.intValue() != 200) {
                                                strF2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", ValueOf);
                                                if (ValueOf.intValue() == 403) {
                                                    strF2 = e33.f(r0.f.getErrorStream());
                                                }
                                                te5Var = new te5(ValueOf.intValue(), 0, strF2);
                                                r0.g(te5Var);
                                            }
                                            r0.f = null;
                                            r0.g = null;
                                            return leg.l0(null);
                                        }
                                        r0.k(new Date(System.currentTimeMillis()));
                                    }
                                }
                                r0.b(inputStream, errorStream);
                                synchronized (r0) {
                                    r0.b = false;
                                }
                                if (r0.e || !e33.d(responseCode)) {
                                    if (responseCode != 200) {
                                        String strF3 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", ValueOf);
                                        if (responseCode == 403) {
                                            strF3 = e33.f(r0.f.getErrorStream());
                                        }
                                        te5Var = new te5(responseCode, 0, strF3);
                                        r0.g(te5Var);
                                    }
                                    r0.f = null;
                                    r0.g = null;
                                    return leg.l0(null);
                                }
                                r0.k(new Date(System.currentTimeMillis()));
                            } catch (IOException e2) {
                                e = e2;
                                ValueOf = 0;
                            } catch (Throwable th2) {
                                th = th2;
                                ValueOf = 0;
                                r5 = inputStream;
                                r8 = ValueOf;
                                r0.b(r5, errorStream);
                                synchronized (r0) {
                                    r0.b = false;
                                    if (r0.e) {
                                        if (r8.intValue() != 200) {
                                            strF = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", r8);
                                            if (r8.intValue() == 403) {
                                                strF = e33.f(r0.f.getErrorStream());
                                            }
                                            r0.g(new te5(r8.intValue(), 0, strF));
                                        } else {
                                            r0.h();
                                        }
                                    } else if (r8.intValue() != 200) {
                                        strF = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", r8);
                                        if (r8.intValue() == 403) {
                                            strF = e33.f(r0.f.getErrorStream());
                                        }
                                        r0.g(new te5(r8.intValue(), 0, strF));
                                    } else {
                                        r0.h();
                                    }
                                    throw th;
                                }
                            }
                        } catch (IOException e3) {
                            e = e3;
                            errorStream = null;
                            inputStream = inputStream;
                            ValueOf = errorStream;
                            if (r0.e) {
                                synchronized (r0) {
                                    r0.c = 8;
                                }
                            } else {
                                Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                            }
                            r0.b(inputStream, errorStream);
                            synchronized (r0) {
                                r0.b = false;
                                if (!r0.e) {
                                    if (ValueOf.intValue() != 200) {
                                        strF2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", ValueOf);
                                        if (ValueOf.intValue() == 403) {
                                            strF2 = e33.f(r0.f.getErrorStream());
                                        }
                                        te5Var = new te5(ValueOf.intValue(), 0, strF2);
                                        r0.g(te5Var);
                                    }
                                    r0.f = null;
                                    r0.g = null;
                                    return leg.l0(null);
                                }
                                if (ValueOf.intValue() != 200) {
                                    strF2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", ValueOf);
                                    if (ValueOf.intValue() == 403) {
                                        strF2 = e33.f(r0.f.getErrorStream());
                                    }
                                    te5Var = new te5(ValueOf.intValue(), 0, strF2);
                                    r0.g(te5Var);
                                }
                                r0.f = null;
                                r0.g = null;
                                return leg.l0(null);
                                r0.h();
                                r0.f = null;
                                r0.g = null;
                                return leg.l0(null);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            errorStream = null;
                            ValueOf = 0;
                        }
                        r0.h();
                        r0.f = null;
                        r0.g = null;
                        return leg.l0(null);
                    } catch (Throwable th4) {
                        th = th4;
                        r5 = inputStream;
                        r8 = ValueOf;
                        r0.b(r5, errorStream);
                        synchronized (r0) {
                            r0.b = false;
                            if (r0.e || !(r8 == 0 || e33.d(r8.intValue()))) {
                                if (r8.intValue() != 200) {
                                    strF = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", r8);
                                    if (r8.intValue() == 403) {
                                        strF = e33.f(r0.f.getErrorStream());
                                    }
                                    r0.g(new te5(r8.intValue(), 0, strF));
                                }
                                throw th;
                            }
                            r0.k(new Date(System.currentTimeMillis()));
                            r0.h();
                            throw th;
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                    inputStream = 0;
                    errorStream = null;
                } catch (Throwable th5) {
                    th = th5;
                    errorStream = null;
                    r8 = 0;
                    r0.b(r5, errorStream);
                    synchronized (r0) {
                        r0.b = false;
                        if (r0.e) {
                            if (r8.intValue() != 200) {
                                strF = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", r8);
                                if (r8.intValue() == 403) {
                                    strF = e33.f(r0.f.getErrorStream());
                                }
                                r0.g(new te5(r8.intValue(), 0, strF));
                            } else {
                                r0.h();
                            }
                        } else if (r8.intValue() != 200) {
                            strF = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", r8);
                            if (r8.intValue() == 403) {
                                strF = e33.f(r0.f.getErrorStream());
                            }
                            r0.g(new te5(r8.intValue(), 0, strF));
                        } else {
                            r0.h();
                        }
                        throw th;
                    }
                }
                break;
        }
    }

    @Override // defpackage.kfg
    public final nfl m(Object obj) {
        s23 s23Var = (s23) this.t;
        u23 u23Var = (u23) this.u;
        synchronized (s23Var) {
            s23Var.c = leg.l0(u23Var);
        }
        return leg.l0(u23Var);
    }
}
