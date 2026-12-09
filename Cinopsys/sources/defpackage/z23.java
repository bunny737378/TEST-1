package defpackage;

import android.content.Context;
import android.text.format.DateUtils;
import android.util.Log;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class z23 {
    public static final int[] i = {2, 4, 8, 16, 32, 64, 128, 256};
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public z23() {
        Boolean bool = Boolean.FALSE;
        this.a = tl8.B(bool);
        this.b = new b4b(1.0f);
        this.c = tl8.B(bool);
        this.d = new b4b(1.0f);
        this.e = tl8.B(bool);
        this.f = tl8.B(new yfi(v7h.I(0.5f, 0.5f)));
        this.g = tl8.B(bool);
        this.h = tl8.B(new wl2(0L));
    }

    public static void k(String str, JSONObject jSONObject) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public final y23 a(String str, String str2, Date date, HashMap map) throws qe5 {
        String str3;
        try {
            HttpURLConnection httpURLConnectionB = ((ConfigFetchHttpClient) this.f).b();
            ConfigFetchHttpClient configFetchHttpClient = (ConfigFetchHttpClient) this.f;
            HashMap mapF = f();
            String string = ((g33) this.g).a.getString("last_fetch_etag", null);
            io ioVar = (io) ((hgc) this.b).get();
            y23 y23VarFetch = configFetchHttpClient.fetch(httpURLConnectionB, str, str2, mapF, string, map, ioVar != null ? (Long) ((jo) ioVar).a.a.a(null, null, true).get("_fot") : null, date, ((g33) this.g).b());
            u23 u23Var = y23VarFetch.b;
            if (u23Var != null) {
                g33 g33Var = (g33) this.g;
                long j = u23Var.f;
                synchronized (g33Var.b) {
                    try {
                        g33Var.a.edit().putLong("last_template_version", j).apply();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            String str4 = y23VarFetch.c;
            if (str4 != null) {
                g33 g33Var2 = (g33) this.g;
                synchronized (g33Var2.b) {
                    try {
                        g33Var2.a.edit().putString("last_fetch_etag", str4).apply();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            ((g33) this.g).d(0, g33.f);
            return y23VarFetch;
        } catch (te5 e) {
            int i2 = e.t;
            g33 g33Var3 = (g33) this.g;
            if (i2 == 429 || i2 == 502 || i2 == 503 || i2 == 504) {
                int iG = g33Var3.a().g() + 1;
                long millis = TimeUnit.MINUTES.toMillis(i[Math.min(iG, 8) - 1]);
                g33Var3.d(iG, new Date(date.getTime() + (millis / 2) + ((long) ((Random) this.d).nextInt((int) millis))));
            }
            dm dmVarA = g33Var3.a();
            int i3 = e.t;
            if (dmVarA.g() > 1 || i3 == 429) {
                dmVarA.f().getTime();
                throw new re5();
            }
            int i4 = e.t;
            if (i4 == 401) {
                str3 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
            } else if (i4 == 403) {
                str3 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
            } else {
                if (i4 == 429) {
                    throw new pe5("The throttled response from the server was not handled correctly by the FRC SDK.");
                }
                if (i4 != 500) {
                    switch (i4) {
                        case 502:
                        case 503:
                        case 504:
                            str3 = "The server is unavailable. Please try again later.";
                            break;
                        default:
                            str3 = "The server returned an unexpected error.";
                            break;
                    }
                } else {
                    str3 = "There was an internal server error.";
                }
            }
            throw new te5(e.t, "Fetch failed: ".concat(str3), e);
        }
    }

    public final nfl b(nfl nflVar, long j, final HashMap map) {
        nfl nflVarF;
        boolean zBefore;
        Executor executor = (Executor) this.c;
        wd5 wd5Var = (wd5) this.a;
        g33 g33Var = (g33) this.g;
        final Date date = new Date(System.currentTimeMillis());
        byte b = 2;
        if (nflVar.j()) {
            Date date2 = new Date(g33Var.a.getLong("last_fetch_time_in_millis", -1L));
            if (date2.equals(g33.e)) {
                zBefore = false;
            } else {
                zBefore = date.before(new Date(TimeUnit.SECONDS.toMillis(j) + date2.getTime()));
            }
            if (zBefore) {
                return leg.l0(new y23(2, null, null));
            }
        }
        Date dateF = g33Var.a().f();
        Date date3 = date.before(dateF) ? dateF : null;
        if (date3 != null) {
            String str = "Fetch is throttled. Please wait before calling fetch again: " + DateUtils.formatElapsedTime((date3.getTime() - date.getTime()) / 1000);
            date3.getTime();
            nflVarF = leg.k0(new re5(str));
        } else {
            vd5 vd5Var = (vd5) wd5Var;
            final nfl nflVarC = vd5Var.c();
            final nfl nflVarE = vd5Var.e();
            nflVarF = leg.Z0(nflVarC, nflVarE).f(executor, new ka3() { // from class: w23
                @Override // defpackage.ka3
                public final Object h(nfl nflVar2) {
                    z23 z23Var = this.q;
                    Date date4 = date;
                    HashMap map2 = map;
                    nfl nflVar3 = nflVarC;
                    if (!nflVar3.j()) {
                        return leg.k0(new pe5(nflVar3.g(), "Firebase Installations failed to get installation ID for fetch."));
                    }
                    nfl nflVar4 = nflVarE;
                    if (!nflVar4.j()) {
                        return leg.k0(new pe5(nflVar4.g(), "Firebase Installations failed to get installation auth token for fetch."));
                    }
                    try {
                        y23 y23VarA = z23Var.a((String) nflVar3.h(), ((rq0) nflVar4.h()).a, date4, map2);
                        return y23VarA.a != 0 ? leg.l0(y23VarA) : ((s23) z23Var.e).d(y23VarA.b).k((Executor) z23Var.c, new cc(y23VarA, (byte) 4));
                    } catch (qe5 e) {
                        return leg.k0(e);
                    }
                }
            });
        }
        return nflVarF.f(executor, new ww2(this, date, b));
    }

    public final nfl c(int i2) {
        HashMap map = new HashMap((HashMap) this.h);
        map.put("X-Firebase-RC-Fetch-Type", "REALTIME/" + i2);
        return ((s23) this.e).b().f((Executor) this.c, new x23(this, map));
    }

    public final mce d(int i2) {
        mce mceVar = null;
        try {
            if (!lra.a(2, i2)) {
                JSONObject jSONObjectD = ((ehd) this.d).D();
                if (jSONObjectD != null) {
                    mce mceVarV = ((p26) this.c).v(jSONObjectD);
                    k("Loaded cached settings: ", jSONObjectD);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (lra.a(3, i2) || mceVarV.c >= jCurrentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return mceVarV;
                        } catch (Exception e) {
                            mceVar = mceVarV;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return mceVar;
                        }
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                        return null;
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public final mce e() {
        return (mce) ((AtomicReference) this.g).get();
    }

    public final HashMap f() {
        HashMap map = new HashMap();
        io ioVar = (io) ((hgc) this.b).get();
        if (ioVar != null) {
            for (Map.Entry entry : ((jo) ioVar).a.a.a(null, null, false).entrySet()) {
                map.put((String) entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object g(la3 la3Var) {
        cch cchVar;
        Object objV;
        n61 n61Var = (n61) this.b;
        if (la3Var instanceof cch) {
            cchVar = (cch) la3Var;
            int i2 = cchVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cchVar.x = i2 - Integer.MIN_VALUE;
            } else {
                cchVar = new cch(this, la3Var);
            }
        } else {
            cchVar = new cch(this, la3Var);
        }
        Object objV2 = cchVar.v;
        int i3 = cchVar.x;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objV2);
            nj njVar = n61Var.c;
            cchVar.x = 1;
            objV2 = bf3.v(njVar, cchVar);
            if (objV2 != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            d26.N(objV2);
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    d26.N(objV2);
                    return objV2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV2);
        }
        if (!((Boolean) objV2).booleanValue()) {
            nj njVar2 = n61Var.m;
            cchVar.x = 3;
            objV = bf3.v(njVar2, cchVar);
            if (objV != jc3Var) {
                return jc3Var;
            }
            return objV;
        }
        return Boolean.TRUE;
        if (!((Boolean) objV2).booleanValue()) {
            nj njVar3 = n61Var.g;
            cchVar.x = 2;
            objV2 = bf3.v(njVar3, cchVar);
            if (objV2 != jc3Var) {
                if (!((Boolean) objV2).booleanValue()) {
                    nj njVar4 = n61Var.m;
                    cchVar.x = 3;
                    objV = bf3.v(njVar4, cchVar);
                    if (objV != jc3Var) {
                        return objV;
                    }
                }
            }
            return jc3Var;
        }
        return Boolean.TRUE;
    }

    public final boolean h() {
        return ((Boolean) ((f4b) this.a).getValue()).booleanValue();
    }

    public final boolean i() {
        return ((Boolean) ((f4b) this.c).getValue()).booleanValue();
    }

    public final boolean j() {
        return ((Boolean) ((f4b) this.g).getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01cb, code lost:
    
        if (r8 == r1) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0114, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008d, code lost:
    
        if (r8 != r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c6, code lost:
    
        if (r8 != r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0107, code lost:
    
        if (r8 != r1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0114, code lost:
    
        if (r8 != false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0123, code lost:
    
        if (r8 != r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0140, code lost:
    
        if (r8 != r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0166, code lost:
    
        if (r8 != r1) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0182, code lost:
    
        if (r8 != r1) goto L97;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0107 -> B:60:0x0109). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.g85 r7, defpackage.la3 r8) {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z23.l(g85, la3):java.lang.Object");
    }

    public final void m() {
        ((b4b) this.b).i(1.0f);
        f4b f4bVar = (f4b) this.a;
        Boolean bool = Boolean.FALSE;
        f4bVar.setValue(bool);
        ((b4b) this.d).i(1.0f);
        ((f4b) this.c).setValue(bool);
        ((f4b) this.f).setValue(new yfi(v7h.I(0.5f, 0.5f)));
        ((f4b) this.e).setValue(bool);
        ((f4b) this.h).setValue(new wl2(0L));
        ((f4b) this.g).setValue(bool);
    }

    public final int n() {
        ws4 ws4Var = wv0.z;
        int i2 = 0;
        if (ws4Var != null && ws4Var.isEmpty()) {
            return 0;
        }
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        while (g2VarE.hasNext()) {
            if (((ew0) this.a).b((wv0) g2VarE.next()) && (i2 = i2 + 1) < 0) {
                bn1.a0();
                throw null;
            }
        }
        return i2;
    }

    public z23(ew0 ew0Var, n61 n61Var, yia yiaVar, v7k v7kVar, i3g i3gVar, p57 p57Var, zsg zsgVar, gw0 gw0Var) {
        ew0Var.getClass();
        n61Var.getClass();
        yiaVar.getClass();
        v7kVar.getClass();
        i3gVar.getClass();
        p57Var.getClass();
        zsgVar.getClass();
        gw0Var.getClass();
        this.a = ew0Var;
        this.b = n61Var;
        this.c = yiaVar;
        this.d = v7kVar;
        this.e = i3gVar;
        this.f = p57Var;
        this.g = zsgVar;
        this.h = gw0Var;
    }

    public z23(Context context, sge sgeVar, evg evgVar, p26 p26Var, ehd ehdVar, mu5 mu5Var, pn3 pn3Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.g = atomicReference;
        this.h = new AtomicReference(new jyg());
        this.a = context;
        this.b = sgeVar;
        this.c = p26Var;
        this.d = ehdVar;
        this.e = mu5Var;
        this.f = pn3Var;
        atomicReference.set(bg2.j(evgVar));
    }

    public /* synthetic */ z23(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
        this.g = obj7;
        this.h = obj8;
    }
}
