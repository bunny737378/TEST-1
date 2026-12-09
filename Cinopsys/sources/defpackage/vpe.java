package defpackage;

import android.util.Log;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vpe {
    public final xbe a;
    public final tae b;
    public final sae c;
    public final sah d;
    public final eo3 e;
    public final hsb f;
    public final yb3 g;
    public hae h;
    public boolean i;
    public boolean j;
    public String k;

    public vpe(xbe xbeVar, tae taeVar, sae saeVar, sah sahVar, eo3 eo3Var, hsb hsbVar, yb3 yb3Var) {
        xbeVar.getClass();
        taeVar.getClass();
        saeVar.getClass();
        sahVar.getClass();
        eo3Var.getClass();
        hsbVar.getClass();
        yb3Var.getClass();
        this.a = xbeVar;
        this.b = taeVar;
        this.c = saeVar;
        this.d = sahVar;
        this.e = eo3Var;
        this.f = hsbVar;
        this.g = yb3Var;
        this.k = "";
        i53.A(bv3.a(yb3Var), null, null, new x40(this, null, (byte) 18), 3);
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        i53.A(bv3.a(this.g), null, null, new l26(this, null, (byte) 26), 3);
    }

    public final void b() {
        this.i = true;
        hae haeVar = this.h;
        if (haeVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        ja3 ja3Var = null;
        if (haeVar == null) {
            e77.X("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
        if (d(haeVar) || c(haeVar)) {
            i53.A(bv3.a(this.g), null, null, new sb2((byte) 5, ja3Var, (Object) this, (Object) haeVar), 3);
        }
    }

    public final boolean c(hae haeVar) {
        Map map = haeVar.c;
        boolean z = true;
        hsb hsbVar = this.f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + hsbVar.a());
            return true;
        }
        hsbVar.getClass();
        fsb fsbVar = (fsb) map.get(hsbVar.a());
        if (fsbVar != null && fsbVar.a == hsbVar.c && e77.i(fsbVar.b, hsbVar.b())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + hsbVar.a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    public final boolean d(hae haeVar) {
        uk4 uk4VarC;
        long jD0;
        j9h j9hVar = haeVar.b;
        lae laeVar = haeVar.a;
        if (j9hVar == null) {
            Log.d("FirebaseSessions", "Session " + laeVar.a + " has not backgrounded yet");
            return false;
        }
        this.d.getClass();
        j9h j9hVarA = sah.a();
        xw2 xw2Var = uk4.t;
        long jE0 = bki.e0(j9hVarA.a - j9hVar.a, yk4.MILLISECONDS);
        xbe xbeVar = this.a;
        uk4 uk4VarC2 = xbeVar.a.c();
        if (uk4VarC2 != null) {
            jD0 = uk4VarC2.q;
            if (jD0 <= 0 || uk4.g(jD0)) {
                uk4VarC = xbeVar.b.c();
                if (uk4VarC != null) {
                    jD0 = uk4VarC.q;
                    if (jD0 > 0 || uk4.g(jD0)) {
                        jD0 = bki.d0(30, yk4.MINUTES);
                    }
                } else {
                    jD0 = bki.d0(30, yk4.MINUTES);
                }
            }
        } else {
            uk4VarC = xbeVar.b.c();
            if (uk4VarC != null) {
                jD0 = uk4VarC.q;
                if (jD0 > 0) {
                    jD0 = bki.d0(30, yk4.MINUTES);
                } else {
                    jD0 = bki.d0(30, yk4.MINUTES);
                }
            } else {
                jD0 = bki.d0(30, yk4.MINUTES);
            }
        }
        boolean z = uk4.c(jE0, jD0) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + laeVar.a + " is expired");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, tpe tpeVar, ja3 ja3Var) {
        upe upeVar;
        String str2;
        if (ja3Var instanceof upe) {
            upeVar = (upe) ja3Var;
            int i = upeVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                upeVar.z = i - Integer.MIN_VALUE;
            } else {
                upeVar = new upe(this, ja3Var);
            }
        } else {
            upeVar = new upe(this, ja3Var);
        }
        Object objB = upeVar.x;
        jc3 jc3Var = jc3.q;
        int i2 = upeVar.z;
        if (i2 == 0) {
            d26.N(objB);
            if (e77.i(this.k, str)) {
                return woi.a;
            }
            this.k = str;
            bf5 bf5Var = bf5.a;
            upeVar.v = str;
            upeVar.w = tpeVar;
            upeVar.z = 1;
            objB = bf5Var.b(upeVar);
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tpeVar = upeVar.w;
            str = upeVar.v;
            d26.N(objB);
        }
        for (ge3 ge3Var : ((Map) objB).values()) {
            mbe mbeVar = new mbe(str);
            ge3Var.getClass();
            String str3 = "App Quality Sessions session changed: " + mbeVar;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
            ai2 ai2Var = ge3Var.b;
            synchronized (ai2Var) {
                if (!Objects.equals((String) ai2Var.v, str)) {
                    ai2.Y((lb5) ai2Var.t, (String) ai2Var.u, str);
                    ai2Var.v = str;
                }
            }
            int iOrdinal = tpeVar.ordinal();
            if (iOrdinal == 0) {
                str2 = "Notified " + lbe.q + " of new session " + str;
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return null;
                }
                str2 = "Notified " + lbe.q + " of new fallback session " + str;
            }
            Log.d("FirebaseSessions", str2);
        }
        return woi.a;
    }
}
