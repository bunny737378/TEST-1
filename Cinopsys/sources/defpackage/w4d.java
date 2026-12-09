package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w4d implements rge {
    public static final int g;
    public static final z1d h;
    public final sah a;
    public final wd5 b;
    public final zc0 c;
    public final x4d d;
    public final zfe e;
    public final v4a f;

    static {
        xw2 xw2Var = uk4.t;
        g = (int) uk4.i(bki.d0(24, yk4.HOURS), yk4.SECONDS);
        h = new z1d("com/google/firebase/sessions//");
    }

    public w4d(sah sahVar, wd5 wd5Var, zc0 zc0Var, x4d x4dVar, zfe zfeVar) {
        sahVar.getClass();
        wd5Var.getClass();
        zc0Var.getClass();
        x4dVar.getClass();
        zfeVar.getClass();
        this.a = sahVar;
        this.b = wd5Var;
        this.c = zc0Var;
        this.d = x4dVar;
        this.e = zfeVar;
        this.f = new v4a();
    }

    @Override // defpackage.rge
    public final Boolean a() {
        return this.e.a().a;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009d A[Catch: all -> 0x013b, TRY_LEAVE, TryCatch #0 {all -> 0x013b, blocks: (B:21:0x004a, B:39:0x0093, B:41:0x009d, B:44:0x00a6), top: B:59:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a6 A[Catch: all -> 0x013b, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x013b, blocks: (B:21:0x004a, B:39:0x0093, B:41:0x009d, B:44:0x00a6), top: B:59:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0130  */
    /* JADX WARN: Code duplicated, block: B:49:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00a6, please report this as an issue */
    @Override // defpackage.rge
    public final Object b(ja3 ja3Var) throws Throwable {
        v4d v4dVar;
        v4a v4aVar;
        v4a v4aVar2;
        v4a v4aVar3;
        String str;
        Object objT;
        if (ja3Var instanceof v4d) {
            v4dVar = (v4d) ja3Var;
            int i = v4dVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                v4dVar.y = i - Integer.MIN_VALUE;
            } else {
                v4dVar = new v4d(this, (la3) ja3Var);
            }
        } else {
            v4dVar = new v4d(this, (la3) ja3Var);
        }
        Object obj = v4dVar.w;
        int i2 = v4dVar.y;
        zfe zfeVar = this.e;
        woi woiVar = woi.a;
        ja3 ja3Var2 = null;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                v4aVar = this.f;
                if (!v4aVar.e() && !zfeVar.b()) {
                    return woiVar;
                }
                v4dVar.v = v4aVar;
                v4dVar.y = 1;
                if (v4aVar.c(v4dVar) != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    v4aVar3 = v4dVar.v;
                    try {
                        d26.N(obj);
                        str = ((l37) obj).a;
                        if (str.equals("")) {
                            Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                            v4aVar3.g(null);
                            return woiVar;
                        }
                        k3b k3bVar = new k3b("X-Crashlytics-Installation-ID", str);
                        String str2 = Build.MANUFACTURER + Build.MODEL;
                        z1d z1dVar = h;
                        k3b k3bVar2 = new k3b("X-Crashlytics-Device-Model", z1dVar.g(str2, ""));
                        String str3 = Build.VERSION.INCREMENTAL;
                        str3.getClass();
                        k3b k3bVar3 = new k3b("X-Crashlytics-OS-Build-Version", z1dVar.g(str3, ""));
                        String str4 = Build.VERSION.RELEASE;
                        str4.getClass();
                        k3b k3bVar4 = new k3b("X-Crashlytics-OS-Display-Version", z1dVar.g(str4, ""));
                        this.c.getClass();
                        Map mapS = jk8.S(k3bVar, k3bVar2, k3bVar3, k3bVar4, new k3b("X-Crashlytics-API-Client-Version", "4.0.2"));
                        Log.d("FirebaseSessions", "Fetching settings from server.");
                        x4d x4dVar = this.d;
                        lbc lbcVar = new lbc(this, ja3Var2, (byte) 7);
                        fv9 fv9Var = new fv9((byte) 14);
                        v4dVar.v = v4aVar3;
                        v4dVar.y = 3;
                        objT = i53.T(x4dVar.b, new ii(x4dVar, mapS, lbcVar, fv9Var, null, (byte) 23), v4dVar);
                        if (objT != jc3Var) {
                            objT = woiVar;
                        }
                        if (objT != jc3Var) {
                            v4aVar2 = v4aVar3;
                            v4aVar2.g(null);
                            return woiVar;
                        }
                        return jc3Var;
                    } catch (Throwable th) {
                        th = th;
                        v4aVar2 = v4aVar3;
                    }
                } else {
                    if (i2 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    v4aVar2 = v4dVar.v;
                    try {
                        d26.N(obj);
                        v4aVar2.g(null);
                        return woiVar;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                v4aVar2.g(null);
                throw th;
            }
            v4a v4aVar4 = v4dVar.v;
            d26.N(obj);
            v4aVar = v4aVar4;
            if (!zfeVar.b()) {
                Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                v4aVar.g(null);
                return woiVar;
            }
            bg2 bg2Var = l37.c;
            wd5 wd5Var = this.b;
            v4dVar.v = v4aVar;
            v4dVar.y = 2;
            Object objG = bg2Var.g(wd5Var, v4dVar);
            if (objG != jc3Var) {
                v4aVar3 = v4aVar;
                obj = objG;
                str = ((l37) obj).a;
                if (str.equals("")) {
                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                    v4aVar3.g(null);
                    return woiVar;
                }
                k3b k3bVar5 = new k3b("X-Crashlytics-Installation-ID", str);
                String str5 = Build.MANUFACTURER + Build.MODEL;
                z1d z1dVar2 = h;
                k3b k3bVar6 = new k3b("X-Crashlytics-Device-Model", z1dVar2.g(str5, ""));
                String str6 = Build.VERSION.INCREMENTAL;
                str6.getClass();
                k3b k3bVar7 = new k3b("X-Crashlytics-OS-Build-Version", z1dVar2.g(str6, ""));
                String str7 = Build.VERSION.RELEASE;
                str7.getClass();
                k3b k3bVar8 = new k3b("X-Crashlytics-OS-Display-Version", z1dVar2.g(str7, ""));
                this.c.getClass();
                Map mapS2 = jk8.S(k3bVar5, k3bVar6, k3bVar7, k3bVar8, new k3b("X-Crashlytics-API-Client-Version", "4.0.2"));
                Log.d("FirebaseSessions", "Fetching settings from server.");
                x4d x4dVar2 = this.d;
                lbc lbcVar2 = new lbc(this, ja3Var2, (byte) 7);
                fv9 fv9Var2 = new fv9((byte) 14);
                v4dVar.v = v4aVar3;
                v4dVar.y = 3;
                objT = i53.T(x4dVar2.b, new ii(x4dVar2, mapS2, lbcVar2, fv9Var2, null, (byte) 23), v4dVar);
                if (objT != jc3Var) {
                    objT = woiVar;
                }
                if (objT != jc3Var) {
                    v4aVar2 = v4aVar3;
                    v4aVar2.g(null);
                    return woiVar;
                }
            }
            return jc3Var;
        } catch (Throwable th3) {
            th = th3;
            v4aVar2 = v4aVar;
        }
    }

    @Override // defpackage.rge
    public final uk4 c() {
        Integer num = this.e.a().c;
        if (num == null) {
            return null;
        }
        xw2 xw2Var = uk4.t;
        return new uk4(bki.d0(num.intValue(), yk4.SECONDS));
    }

    @Override // defpackage.rge
    public final Double d() {
        return this.e.a().b;
    }
}
