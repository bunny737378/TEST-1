package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class eal extends bzk {
    public final ArrayList A;
    public final s9l B;
    public final aal u;
    public f1l v;
    public volatile Boolean w;
    public final s9l x;
    public ScheduledExecutorService y;
    public final yw z;

    public eal(f4l f4lVar) {
        super(f4lVar);
        this.A = new ArrayList();
        this.z = new yw(f4lVar.C);
        this.u = new aal(this);
        this.x = new s9l(this, f4lVar, (byte) 0);
        this.B = new s9l(this, f4lVar, (byte) 1);
    }

    @Override // defpackage.bzk
    public final boolean c0() {
        return false;
    }

    public final void d0(AtomicReference atomicReference) {
        P();
        a0();
        o0(new u7h(this, atomicReference, q0(false)));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    public final void e0(Bundle bundle) {
        boolean z;
        boolean zG0;
        P();
        a0();
        wsk wskVar = new wsk(bundle);
        m0();
        f4l f4lVar = (f4l) this.q;
        if (f4lVar.v.j0(null, z0l.N0)) {
            zzk zzkVarN = f4lVar.n();
            f4l f4lVar2 = (f4l) zzkVarN.q;
            gcl gclVar = f4lVar2.A;
            k2l k2lVar = f4lVar2.x;
            f4l.k(gclVar);
            byte[] bArrL0 = gcl.L0(wskVar);
            if (bArrL0 == null) {
                f4l.m(k2lVar);
                k2lVar.y.a("Null default event parameters; not writing to database");
            } else {
                if (bArrL0.length > 131072) {
                    f4l.m(k2lVar);
                    k2lVar.y.a("Default event parameters too long for local database. Sending directly to service");
                } else {
                    zG0 = zzkVarN.g0(4, bArrL0);
                }
                if (zG0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            zG0 = false;
            if (zG0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        o0(new u9l(this, q0(false), z, wskVar, bundle));
    }

    public final void f0() {
        P();
        a0();
        if (r0()) {
            return;
        }
        if (g0()) {
            aal aalVar = this.u;
            eal ealVar = aalVar.u;
            ealVar.P();
            Context context = ((f4l) ealVar.q).q;
            synchronized (aalVar) {
                if (aalVar.q) {
                    k2l k2lVar = ((f4l) aalVar.u.q).x;
                    f4l.m(k2lVar);
                    k2lVar.F.a("Connection attempt already in progress");
                    return;
                } else {
                    if (aalVar.t != null && (aalVar.t.d() || aalVar.t.g())) {
                        k2l k2lVar2 = ((f4l) aalVar.u.q).x;
                        f4l.m(k2lVar2);
                        k2lVar2.F.a("Already awaiting connection attempt");
                        return;
                    }
                    aalVar.t = new t1l(context, Looper.getMainLooper(), bdl.a(context), e36.b, 93, aalVar, aalVar, null);
                    k2l k2lVar3 = ((f4l) aalVar.u.q).x;
                    f4l.m(k2lVar3);
                    k2lVar3.F.a("Connecting to remote service");
                    aalVar.q = true;
                    ual.p(aalVar.t);
                    aalVar.t.n();
                    return;
                }
            }
        }
        f4l f4lVar = (f4l) this.q;
        if (f4lVar.v.b0()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = f4lVar.q.getPackageManager().queryIntentServices(new Intent().setClassName(f4lVar.q, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            k2l k2lVar4 = f4lVar.x;
            f4l.m(k2lVar4);
            k2lVar4.x.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(f4lVar.q, "com.google.android.gms.measurement.AppMeasurementService"));
        aal aalVar2 = this.u;
        eal ealVar2 = aalVar2.u;
        ealVar2.P();
        Context context2 = ((f4l) ealVar2.q).q;
        d53 d53VarA = d53.a();
        synchronized (aalVar2) {
            boolean z = aalVar2.q;
            eal ealVar3 = aalVar2.u;
            f4l f4lVar2 = (f4l) ealVar3.q;
            if (z) {
                k2l k2lVar5 = f4lVar2.x;
                f4l.m(k2lVar5);
                k2lVar5.F.a("Connection attempt already in progress");
            } else {
                k2l k2lVar6 = f4lVar2.x;
                f4l.m(k2lVar6);
                k2lVar6.F.a("Using local app measurement service");
                aalVar2.q = true;
                d53VarA.c(context2, context2.getClass().getName(), intent, ealVar3.u, 129, null);
            }
        }
    }

    public final boolean g0() {
        P();
        a0();
        if (this.w == null) {
            P();
            a0();
            f4l f4lVar = (f4l) this.q;
            h3l h3lVar = f4lVar.w;
            f4l.k(h3lVar);
            h3lVar.P();
            boolean z = false;
            Boolean boolValueOf = !h3lVar.e0().contains("use_service") ? null : Boolean.valueOf(h3lVar.e0().getBoolean("use_service", false));
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                p1l p1lVarQ = ((f4l) this.q).q();
                p1lVarQ.a0();
                if (p1lVarQ.F == 1) {
                    z = true;
                } else {
                    k2l k2lVar = f4lVar.x;
                    f4l.m(k2lVar);
                    k2lVar.F.a("Checking service availability");
                    gcl gclVar = f4lVar.A;
                    f4l.k(gclVar);
                    int iB = e36.b.b(((f4l) gclVar.q).q, 12451000);
                    if (iB == 0) {
                        k2l k2lVar2 = f4lVar.x;
                        f4l.m(k2lVar2);
                        k2lVar2.F.a("Service available");
                    } else if (iB == 1) {
                        k2l k2lVar3 = f4lVar.x;
                        f4l.m(k2lVar3);
                        k2lVar3.F.a("Service missing");
                    } else if (iB != 2) {
                        if (iB != 3) {
                            k2l k2lVar4 = f4lVar.x;
                            if (iB == 9) {
                                f4l.m(k2lVar4);
                                k2lVar4.A.a("Service invalid");
                            } else if (iB != 18) {
                                f4l.m(k2lVar4);
                                k2lVar4.A.b("Unexpected service status", Integer.valueOf(iB));
                            } else {
                                f4l.m(k2lVar4);
                                k2lVar4.A.a("Service updating");
                            }
                        } else {
                            k2l k2lVar5 = f4lVar.x;
                            f4l.m(k2lVar5);
                            k2lVar5.A.a("Service disabled");
                        }
                        z2 = false;
                    } else {
                        k2l k2lVar6 = f4lVar.x;
                        f4l.m(k2lVar6);
                        k2lVar6.E.a("Service container out of date");
                        gcl gclVar2 = f4lVar.A;
                        f4l.k(gclVar2);
                        if (gclVar2.N0() >= 17443) {
                            z = boolValueOf == null;
                            z2 = false;
                        }
                    }
                    z = true;
                }
                if (!z && f4lVar.v.b0()) {
                    k2l k2lVar7 = f4lVar.x;
                    f4l.m(k2lVar7);
                    k2lVar7.x.a("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    h3l h3lVar2 = f4lVar.w;
                    f4l.k(h3lVar2);
                    h3lVar2.P();
                    SharedPreferences.Editor editorEdit = h3lVar2.e0().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.w = Boolean.valueOf(z2);
        }
        return this.w.booleanValue();
    }

    public final void h0() {
        P();
        a0();
        aal aalVar = this.u;
        if (aalVar.t != null && (aalVar.t.g() || aalVar.t.d())) {
            aalVar.t.p();
        }
        aalVar.t = null;
        try {
            d53.a().b(((f4l) this.q).q, aalVar);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.v = null;
    }

    public final boolean i0() {
        P();
        a0();
        if (!g0()) {
            return true;
        }
        gcl gclVar = ((f4l) this.q).A;
        f4l.k(gclVar);
        return gclVar.N0() >= ((Integer) z0l.I0.a(null)).intValue();
    }

    public final boolean j0() {
        P();
        a0();
        if (!g0()) {
            return true;
        }
        gcl gclVar = ((f4l) this.q).A;
        f4l.k(gclVar);
        return gclVar.N0() >= 234200;
    }

    public final boolean k0() {
        P();
        a0();
        if (!g0()) {
            return true;
        }
        gcl gclVar = ((f4l) this.q).A;
        f4l.k(gclVar);
        return gclVar.N0() >= 241200;
    }

    public final void l0(ComponentName componentName) {
        P();
        if (this.v != null) {
            this.v = null;
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.F.b("Disconnected from device MeasurementService", componentName);
            P();
            f0();
        }
    }

    public final void m0() {
        ((f4l) this.q).getClass();
    }

    public final void n0() {
        P();
        yw ywVar = this.z;
        ywVar.getClass();
        ywVar.a = SystemClock.elapsedRealtime();
        zrk zrkVar = ((f4l) this.q).v;
        this.x.b(((Long) z0l.i0.a(null)).longValue());
    }

    public final void o0(Runnable runnable) {
        P();
        if (r0()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.A;
        long size = arrayList.size();
        f4l f4lVar = (f4l) this.q;
        zrk zrkVar = f4lVar.v;
        if (size >= 1000) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.a("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.B.b(60000L);
            f0();
        }
    }

    public final void p0() {
        P();
        f4l f4lVar = (f4l) this.q;
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        h2l h2lVar = k2lVar.F;
        ArrayList arrayList = this.A;
        h2lVar.b("Processing queued up service tasks", Integer.valueOf(arrayList.size()));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                ((Runnable) obj).run();
            } catch (RuntimeException e) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                k2lVar2.x.b("Task exception while flushing queue", e);
            }
        }
        arrayList.clear();
        this.B.d();
    }

    public final vel q0(boolean z) {
        long jAbs;
        Pair pair;
        f4l f4lVar = (f4l) this.q;
        f4lVar.getClass();
        p1l p1lVarQ = f4lVar.q();
        String string = null;
        if (z) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            f4l f4lVar2 = (f4l) k2lVar.q;
            h3l h3lVar = f4lVar2.w;
            f4l.k(h3lVar);
            if (h3lVar.w != null) {
                h3l h3lVar2 = f4lVar2.w;
                f4l.k(h3lVar2);
                a2l a2lVar = h3lVar2.w;
                h3l h3lVar3 = (h3l) a2lVar.t;
                h3lVar3.P();
                h3lVar3.P();
                long j = ((h3l) a2lVar.t).e0().getLong("health_monitor:start", 0L);
                if (j == 0) {
                    a2lVar.a();
                    jAbs = 0;
                } else {
                    ((f4l) h3lVar3.q).C.getClass();
                    jAbs = Math.abs(j - System.currentTimeMillis());
                }
                long j2 = a2lVar.q;
                if (jAbs < j2) {
                    pair = null;
                } else if (jAbs > (j2 << 1)) {
                    a2lVar.a();
                    pair = null;
                } else {
                    String string2 = h3lVar3.e0().getString("health_monitor:value", null);
                    long j3 = h3lVar3.e0().getLong("health_monitor:count", 0L);
                    a2lVar.a();
                    pair = (string2 == null || j3 <= 0) ? h3l.P : new Pair(string2, Long.valueOf(j3));
                }
                if (pair != null && pair != h3l.P) {
                    String strValueOf = String.valueOf(pair.second);
                    String str = (String) pair.first;
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length());
                    sb.append(strValueOf);
                    sb.append(':');
                    sb.append(str);
                    string = sb.toString();
                }
            }
        }
        return p1lVarQ.d0(string);
    }

    public final boolean r0() {
        P();
        a0();
        return this.v != null;
    }

    public final void s0(List list) {
        P();
        a0();
        if (((f4l) this.q).v.j0(null, z0l.Q0)) {
            o0(new y9d(this, q0(true), list, false, (byte) 14));
        }
    }

    /* JADX WARN: Code duplicated, block: B:200:0x0398 A[Catch: all -> 0x03d0, TRY_ENTER, TryCatch #23 {all -> 0x03d0, blocks: (B:210:0x03c3, B:200:0x0398, B:202:0x039e, B:203:0x03a1, B:220:0x03e1, B:139:0x02d5, B:141:0x02df, B:142:0x02eb), top: B:324:0x03c3 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:213:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:222:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:224:0x03f5 A[PHI: r3 r8 r24 r26 r29 r36 r37
      0x03f5: PHI (r3v7 int) = (r3v4 int), (r3v4 int), (r3v8 int) binds: [B:206:0x03b3, B:223:0x03f3, B:214:0x03cd] A[DONT_GENERATE, DONT_INLINE]
      0x03f5: PHI (r8v15 android.database.sqlite.SQLiteDatabase) = 
      (r8v10 android.database.sqlite.SQLiteDatabase)
      (r8v11 android.database.sqlite.SQLiteDatabase)
      (r8v16 android.database.sqlite.SQLiteDatabase)
     binds: [B:206:0x03b3, B:223:0x03f3, B:214:0x03cd] A[DONT_GENERATE, DONT_INLINE]
      0x03f5: PHI (r24v9 java.lang.String) = (r24v6 java.lang.String), (r24v7 java.lang.String), (r24v10 java.lang.String) binds: [B:206:0x03b3, B:223:0x03f3, B:214:0x03cd] A[DONT_GENERATE, DONT_INLINE]
      0x03f5: PHI (r26v9 java.lang.String) = (r26v6 java.lang.String), (r26v7 java.lang.String), (r26v10 java.lang.String) binds: [B:206:0x03b3, B:223:0x03f3, B:214:0x03cd] A[DONT_GENERATE, DONT_INLINE]
      0x03f5: PHI (r29v11 h3l) = (r29v8 h3l), (r29v9 h3l), (r29v12 h3l) binds: [B:206:0x03b3, B:223:0x03f3, B:214:0x03cd] A[DONT_GENERATE, DONT_INLINE]
      0x03f5: PHI (r36v9 int) = (r36v6 int), (r36v7 int), (r36v10 int) binds: [B:206:0x03b3, B:223:0x03f3, B:214:0x03cd] A[DONT_GENERATE, DONT_INLINE]
      0x03f5: PHI (r37v9 java.lang.String) = (r37v6 java.lang.String), (r37v7 java.lang.String), (r37v10 java.lang.String) binds: [B:206:0x03b3, B:223:0x03f3, B:214:0x03cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:227:0x0408  */
    /* JADX WARN: Code duplicated, block: B:229:0x040d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0429  */
    /* JADX WARN: Code duplicated, block: B:235:0x0432  */
    /* JADX WARN: Code duplicated, block: B:242:0x044c  */
    /* JADX WARN: Code duplicated, block: B:244:0x045d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0465  */
    /* JADX WARN: Code duplicated, block: B:247:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:250:0x0504  */
    /* JADX WARN: Code duplicated, block: B:251:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:260:0x05d6 A[Catch: RemoteException -> 0x0600, TRY_LEAVE, TryCatch #45 {RemoteException -> 0x0600, blocks: (B:258:0x05cb, B:260:0x05d6), top: B:337:0x05cb }] */
    /* JADX WARN: Code duplicated, block: B:264:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:283:0x064e  */
    /* JADX WARN: Code duplicated, block: B:289:0x066a  */
    /* JADX WARN: Code duplicated, block: B:295:0x0680  */
    /* JADX WARN: Code duplicated, block: B:303:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:328:0x0658 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x066e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x05b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x03f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x03f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x03f8 A[SYNTHETIC] */
    public final void t0(f1l f1lVar, k3 k3Var, vel velVar) throws Throwable {
        ArrayList arrayList;
        k2l k2lVar;
        f4l f4lVar;
        int i;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabaseF0;
        int i2;
        Cursor cursorQuery;
        Cursor cursorQuery2;
        long j;
        String str;
        String[] strArr;
        long j2;
        String string;
        int i3;
        wsk wskVarCreateFromParcel;
        dpk dpkVarCreateFromParcel;
        acl aclVarCreateFromParcel;
        int size;
        int size2;
        int i4;
        yzk yzkVar;
        k3 k3Var2;
        x0l x0lVar;
        f4l f4lVar2;
        Context context;
        k2l k2lVar2;
        long jElapsedRealtime;
        long jCurrentTimeMillis;
        fsc fscVar;
        String str2;
        P();
        a0();
        m0();
        f4l f4lVar3 = (f4l) this.q;
        zrk zrkVar = f4lVar3.v;
        Context context2 = f4lVar3.q;
        k2l k2lVar3 = f4lVar3.x;
        xe8 xe8Var = f4lVar3.C;
        h3l h3lVar = f4lVar3.w;
        int i5 = 100;
        vel velVar2 = velVar;
        int i6 = 100;
        int i7 = 0;
        while (i7 < 1001 && i6 == i5) {
            ArrayList arrayList2 = new ArrayList();
            zzk zzkVarN = f4lVar3.n();
            String str3 = "entry";
            String str4 = "type";
            xe8 xe8Var2 = xe8Var;
            String str5 = "rowid";
            int i8 = i7;
            f4l f4lVar4 = (f4l) zzkVarN.q;
            zzkVarN.P();
            Context context3 = context2;
            if (zzkVarN.v) {
                f4lVar = f4lVar3;
                k2lVar = k2lVar3;
            } else {
                arrayList = new ArrayList();
                k2lVar = k2lVar3;
                if (((f4l) zzkVarN.q).q.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i9 = 5;
                    f4lVar = f4lVar3;
                    int i10 = 5;
                    int i11 = 0;
                    while (true) {
                        if (i11 < i9) {
                            try {
                                sQLiteDatabaseF0 = zzkVarN.f0();
                                if (sQLiteDatabaseF0 == null) {
                                    try {
                                        try {
                                            zzkVarN.v = true;
                                        } catch (SQLiteDatabaseLockedException unused) {
                                            i2 = i11;
                                            str5 = str5;
                                            h3lVar = h3lVar;
                                            str3 = str3;
                                            sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                            str4 = str4;
                                            cursorQuery = null;
                                            try {
                                                SystemClock.sleep(i10);
                                                i10 += 20;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                if (sQLiteDatabaseF0 != null) {
                                                    sQLiteDatabaseF0.close();
                                                }
                                                i11 = i2 + 1;
                                                str4 = str4;
                                                str3 = str3;
                                                h3lVar = h3lVar;
                                                str5 = str5;
                                                i9 = 5;
                                            } catch (Throwable th) {
                                                th = th;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabaseF0 != null) {
                                                    sQLiteDatabaseF0.close();
                                                }
                                                throw th;
                                            }
                                        } catch (SQLiteFullException e) {
                                            e = e;
                                            i2 = i11;
                                            str5 = str5;
                                            h3lVar = h3lVar;
                                            str3 = str3;
                                            sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                            str4 = str4;
                                            cursorQuery = null;
                                            k2l k2lVar4 = f4lVar4.x;
                                            f4l.m(k2lVar4);
                                            k2lVar4.x.b("Error reading entries from local database", e);
                                            zzkVarN.v = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseF0 != null) {
                                                sQLiteDatabaseF0.close();
                                            }
                                            i11 = i2 + 1;
                                            str4 = str4;
                                            str3 = str3;
                                            h3lVar = h3lVar;
                                            str5 = str5;
                                            i9 = 5;
                                        } catch (SQLiteException e2) {
                                            e = e2;
                                            i2 = i11;
                                            str5 = str5;
                                            h3lVar = h3lVar;
                                            str3 = str3;
                                            sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                            str4 = str4;
                                            cursorQuery = null;
                                            if (sQLiteDatabaseF0 != null) {
                                                sQLiteDatabaseF0.endTransaction();
                                            }
                                            k2l k2lVar5 = f4lVar4.x;
                                            f4l.m(k2lVar5);
                                            k2lVar5.x.b("Error reading entries from local database", e);
                                            zzkVarN.v = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseF0 != null) {
                                                sQLiteDatabaseF0.close();
                                            }
                                            i11 = i2 + 1;
                                            str4 = str4;
                                            str3 = str3;
                                            h3lVar = h3lVar;
                                            str5 = str5;
                                            i9 = 5;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                        cursor = null;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseF0 != null) {
                                            sQLiteDatabaseF0.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    sQLiteDatabaseF0.beginTransaction();
                                    try {
                                        cursorQuery2 = sQLiteDatabaseF0.query("messages", new String[]{str5}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                                        try {
                                            long j3 = -1;
                                            if (cursorQuery2.moveToFirst()) {
                                                i2 = i11;
                                                try {
                                                    j = cursorQuery2.getLong(0);
                                                    try {
                                                        cursorQuery2.close();
                                                    } catch (SQLiteDatabaseLockedException unused2) {
                                                        str5 = str5;
                                                        h3lVar = h3lVar;
                                                        str3 = str3;
                                                        sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                        str4 = str4;
                                                        cursorQuery = null;
                                                        SystemClock.sleep(i10);
                                                        i10 += 20;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseF0 != null) {
                                                            sQLiteDatabaseF0.close();
                                                        }
                                                        i11 = i2 + 1;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        h3lVar = h3lVar;
                                                        str5 = str5;
                                                        i9 = 5;
                                                    } catch (SQLiteFullException e3) {
                                                        e = e3;
                                                        str5 = str5;
                                                        h3lVar = h3lVar;
                                                        str3 = str3;
                                                        sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                        str4 = str4;
                                                        cursorQuery = null;
                                                        k2l k2lVar6 = f4lVar4.x;
                                                        f4l.m(k2lVar6);
                                                        k2lVar6.x.b("Error reading entries from local database", e);
                                                        zzkVarN.v = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseF0 != null) {
                                                            sQLiteDatabaseF0.close();
                                                        }
                                                        i11 = i2 + 1;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        h3lVar = h3lVar;
                                                        str5 = str5;
                                                        i9 = 5;
                                                    } catch (SQLiteException e4) {
                                                        e = e4;
                                                        str5 = str5;
                                                        h3lVar = h3lVar;
                                                        str3 = str3;
                                                        sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                        str4 = str4;
                                                        cursorQuery = null;
                                                        if (sQLiteDatabaseF0 != null) {
                                                            sQLiteDatabaseF0.endTransaction();
                                                        }
                                                        k2l k2lVar7 = f4lVar4.x;
                                                        f4l.m(k2lVar7);
                                                        k2lVar7.x.b("Error reading entries from local database", e);
                                                        zzkVarN.v = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseF0 != null) {
                                                            sQLiteDatabaseF0.close();
                                                        }
                                                        i11 = i2 + 1;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        h3lVar = h3lVar;
                                                        str5 = str5;
                                                        i9 = 5;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    if (cursorQuery2 != null) {
                                                        try {
                                                            cursorQuery2.close();
                                                        } catch (SQLiteDatabaseLockedException unused3) {
                                                            cursorQuery = null;
                                                            SystemClock.sleep(i10);
                                                            i10 += 20;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseF0 != null) {
                                                                sQLiteDatabaseF0.close();
                                                            }
                                                            i11 = i2 + 1;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            h3lVar = h3lVar;
                                                            str5 = str5;
                                                            i9 = 5;
                                                        } catch (SQLiteFullException e5) {
                                                            e = e5;
                                                            cursorQuery = null;
                                                            k2l k2lVar8 = f4lVar4.x;
                                                            f4l.m(k2lVar8);
                                                            k2lVar8.x.b("Error reading entries from local database", e);
                                                            zzkVarN.v = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseF0 != null) {
                                                                sQLiteDatabaseF0.close();
                                                            }
                                                            i11 = i2 + 1;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            h3lVar = h3lVar;
                                                            str5 = str5;
                                                            i9 = 5;
                                                        } catch (SQLiteException e6) {
                                                            e = e6;
                                                            cursorQuery = null;
                                                            if (sQLiteDatabaseF0 != null) {
                                                                sQLiteDatabaseF0.endTransaction();
                                                            }
                                                            k2l k2lVar9 = f4lVar4.x;
                                                            f4l.m(k2lVar9);
                                                            k2lVar9.x.b("Error reading entries from local database", e);
                                                            zzkVarN.v = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseF0 != null) {
                                                                sQLiteDatabaseF0.close();
                                                            }
                                                            i11 = i2 + 1;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            h3lVar = h3lVar;
                                                            str5 = str5;
                                                            i9 = 5;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            cursor = null;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                            }
                                                            if (sQLiteDatabaseF0 != null) {
                                                                sQLiteDatabaseF0.close();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                i2 = i11;
                                                cursorQuery2.close();
                                                j = -1;
                                            }
                                            if (j != -1) {
                                                str = "rowid<?";
                                                strArr = new String[]{String.valueOf(j)};
                                            } else {
                                                str = null;
                                                strArr = null;
                                            }
                                            String[] strArr2 = {str5, str4, str3};
                                            zrk zrkVar2 = f4lVar4.v;
                                            x0l x0lVar2 = z0l.N0;
                                            str5 = str5;
                                            try {
                                                int i12 = 4;
                                                int i13 = 3;
                                                if (zrkVar2.j0(null, x0lVar2)) {
                                                    strArr2 = new String[]{str5, str4, str3, "app_version", "app_version_int"};
                                                }
                                                cursorQuery = sQLiteDatabaseF0.query("messages", strArr2, str, strArr, null, null, "rowid asc", "100");
                                                while (cursorQuery.moveToNext()) {
                                                    try {
                                                        try {
                                                            j3 = cursorQuery.getLong(0);
                                                            int i14 = cursorQuery.getInt(1);
                                                            str4 = str4;
                                                            try {
                                                                byte[] blob = cursorQuery.getBlob(2);
                                                                str3 = str3;
                                                                try {
                                                                    if (f4lVar4.v.j0(null, x0lVar2)) {
                                                                        string = cursorQuery.getString(i13);
                                                                        j2 = cursorQuery.getLong(i12);
                                                                    } else {
                                                                        j2 = 0;
                                                                        string = null;
                                                                    }
                                                                    if (i14 == 0) {
                                                                        cursorQuery = cursorQuery;
                                                                        try {
                                                                            try {
                                                                                Parcel parcelObtain = Parcel.obtain();
                                                                                try {
                                                                                    h3lVar = h3lVar;
                                                                                    try {
                                                                                        try {
                                                                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                                                                            parcelObtain.setDataPosition(0);
                                                                                            itk itkVarCreateFromParcel = itk.CREATOR.createFromParcel(parcelObtain);
                                                                                            try {
                                                                                                parcelObtain.recycle();
                                                                                                if (itkVarCreateFromParcel != null) {
                                                                                                    arrayList.add(new yzk(itkVarCreateFromParcel, string, j2));
                                                                                                }
                                                                                            } catch (SQLiteDatabaseLockedException unused4) {
                                                                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                                                SystemClock.sleep(i10);
                                                                                                i10 += 20;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseF0 != null) {
                                                                                                    sQLiteDatabaseF0.close();
                                                                                                }
                                                                                                i11 = i2 + 1;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                h3lVar = h3lVar;
                                                                                                str5 = str5;
                                                                                                i9 = 5;
                                                                                            } catch (SQLiteFullException e7) {
                                                                                                e = e7;
                                                                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                                                k2l k2lVar10 = f4lVar4.x;
                                                                                                f4l.m(k2lVar10);
                                                                                                k2lVar10.x.b("Error reading entries from local database", e);
                                                                                                zzkVarN.v = true;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseF0 != null) {
                                                                                                    sQLiteDatabaseF0.close();
                                                                                                }
                                                                                                i11 = i2 + 1;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                h3lVar = h3lVar;
                                                                                                str5 = str5;
                                                                                                i9 = 5;
                                                                                            } catch (SQLiteException e8) {
                                                                                                e = e8;
                                                                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                                                if (sQLiteDatabaseF0 != null && sQLiteDatabaseF0.inTransaction()) {
                                                                                                    sQLiteDatabaseF0.endTransaction();
                                                                                                }
                                                                                                k2l k2lVar11 = f4lVar4.x;
                                                                                                f4l.m(k2lVar11);
                                                                                                k2lVar11.x.b("Error reading entries from local database", e);
                                                                                                zzkVarN.v = true;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseF0 != null) {
                                                                                                    sQLiteDatabaseF0.close();
                                                                                                }
                                                                                                i11 = i2 + 1;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                h3lVar = h3lVar;
                                                                                                str5 = str5;
                                                                                                i9 = 5;
                                                                                            }
                                                                                        } catch (Throwable th5) {
                                                                                            th = th5;
                                                                                            parcelObtain.recycle();
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (wjd unused5) {
                                                                                        k2l k2lVar12 = f4lVar4.x;
                                                                                        f4l.m(k2lVar12);
                                                                                        k2lVar12.x.a("Failed to load event from local database");
                                                                                        parcelObtain.recycle();
                                                                                    }
                                                                                } catch (wjd unused6) {
                                                                                    h3lVar = h3lVar;
                                                                                } catch (Throwable th6) {
                                                                                    th = th6;
                                                                                }
                                                                            } catch (SQLiteDatabaseLockedException unused7) {
                                                                                h3lVar = h3lVar;
                                                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                                SystemClock.sleep(i10);
                                                                                i10 += 20;
                                                                                if (cursorQuery != null) {
                                                                                    cursorQuery.close();
                                                                                }
                                                                                if (sQLiteDatabaseF0 != null) {
                                                                                    sQLiteDatabaseF0.close();
                                                                                }
                                                                                i11 = i2 + 1;
                                                                                str4 = str4;
                                                                                str3 = str3;
                                                                                h3lVar = h3lVar;
                                                                                str5 = str5;
                                                                                i9 = 5;
                                                                            } catch (SQLiteFullException e9) {
                                                                                e = e9;
                                                                                h3lVar = h3lVar;
                                                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                                k2l k2lVar13 = f4lVar4.x;
                                                                                f4l.m(k2lVar13);
                                                                                k2lVar13.x.b("Error reading entries from local database", e);
                                                                                zzkVarN.v = true;
                                                                                if (cursorQuery != null) {
                                                                                    cursorQuery.close();
                                                                                }
                                                                                if (sQLiteDatabaseF0 != null) {
                                                                                    sQLiteDatabaseF0.close();
                                                                                }
                                                                                i11 = i2 + 1;
                                                                                str4 = str4;
                                                                                str3 = str3;
                                                                                h3lVar = h3lVar;
                                                                                str5 = str5;
                                                                                i9 = 5;
                                                                            } catch (SQLiteException e10) {
                                                                                e = e10;
                                                                                h3lVar = h3lVar;
                                                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                                if (sQLiteDatabaseF0 != null) {
                                                                                    sQLiteDatabaseF0.endTransaction();
                                                                                }
                                                                                k2l k2lVar14 = f4lVar4.x;
                                                                                f4l.m(k2lVar14);
                                                                                k2lVar14.x.b("Error reading entries from local database", e);
                                                                                zzkVarN.v = true;
                                                                                if (cursorQuery != null) {
                                                                                    cursorQuery.close();
                                                                                }
                                                                                if (sQLiteDatabaseF0 != null) {
                                                                                    sQLiteDatabaseF0.close();
                                                                                }
                                                                                i11 = i2 + 1;
                                                                                str4 = str4;
                                                                                str3 = str3;
                                                                                h3lVar = h3lVar;
                                                                                str5 = str5;
                                                                                i9 = 5;
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                            cursor = cursorQuery;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                            }
                                                                            if (sQLiteDatabaseF0 != null) {
                                                                                sQLiteDatabaseF0.close();
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } else {
                                                                        cursorQuery = cursorQuery;
                                                                        h3lVar = h3lVar;
                                                                        if (i14 == 1) {
                                                                            Parcel parcelObtain2 = Parcel.obtain();
                                                                            try {
                                                                                try {
                                                                                    parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                                    parcelObtain2.setDataPosition(0);
                                                                                    aclVarCreateFromParcel = acl.CREATOR.createFromParcel(parcelObtain2);
                                                                                    parcelObtain2.recycle();
                                                                                } catch (wjd unused8) {
                                                                                    k2l k2lVar15 = f4lVar4.x;
                                                                                    f4l.m(k2lVar15);
                                                                                    k2lVar15.x.a("Failed to load user property from local database");
                                                                                    parcelObtain2.recycle();
                                                                                    aclVarCreateFromParcel = null;
                                                                                }
                                                                                if (aclVarCreateFromParcel != null) {
                                                                                    arrayList.add(new yzk(aclVarCreateFromParcel, string, j2));
                                                                                }
                                                                            } catch (Throwable th8) {
                                                                                parcelObtain2.recycle();
                                                                                throw th8;
                                                                            }
                                                                        } else if (i14 == 2) {
                                                                            Parcel parcelObtain3 = Parcel.obtain();
                                                                            try {
                                                                                try {
                                                                                    parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                    parcelObtain3.setDataPosition(0);
                                                                                    dpkVarCreateFromParcel = dpk.CREATOR.createFromParcel(parcelObtain3);
                                                                                    parcelObtain3.recycle();
                                                                                } catch (wjd unused9) {
                                                                                    k2l k2lVar16 = f4lVar4.x;
                                                                                    f4l.m(k2lVar16);
                                                                                    k2lVar16.x.a("Failed to load conditional user property from local database");
                                                                                    parcelObtain3.recycle();
                                                                                    dpkVarCreateFromParcel = null;
                                                                                }
                                                                                if (dpkVarCreateFromParcel != null) {
                                                                                    arrayList.add(new yzk(dpkVarCreateFromParcel, string, j2));
                                                                                }
                                                                            } catch (Throwable th9) {
                                                                                parcelObtain3.recycle();
                                                                                throw th9;
                                                                            }
                                                                        } else {
                                                                            if (i14 == 4) {
                                                                                Parcel parcelObtain4 = Parcel.obtain();
                                                                                try {
                                                                                    try {
                                                                                        parcelObtain4.unmarshall(blob, 0, blob.length);
                                                                                        parcelObtain4.setDataPosition(0);
                                                                                        wskVarCreateFromParcel = wsk.CREATOR.createFromParcel(parcelObtain4);
                                                                                        parcelObtain4.recycle();
                                                                                    } catch (wjd unused10) {
                                                                                        k2l k2lVar17 = f4lVar4.x;
                                                                                        f4l.m(k2lVar17);
                                                                                        k2lVar17.x.a("Failed to load default event parameters from local database");
                                                                                        parcelObtain4.recycle();
                                                                                        wskVarCreateFromParcel = null;
                                                                                    }
                                                                                    if (wskVarCreateFromParcel != null) {
                                                                                        arrayList.add(new yzk(wskVarCreateFromParcel, string, j2));
                                                                                    }
                                                                                } catch (Throwable th10) {
                                                                                    parcelObtain4.recycle();
                                                                                    throw th10;
                                                                                }
                                                                            } else {
                                                                                i3 = 3;
                                                                                if (i14 == 3) {
                                                                                    k2l k2lVar18 = f4lVar4.x;
                                                                                    f4l.m(k2lVar18);
                                                                                    k2lVar18.F.a("Skipping app launch break");
                                                                                } else {
                                                                                    k2l k2lVar19 = f4lVar4.x;
                                                                                    f4l.m(k2lVar19);
                                                                                    k2lVar19.x.a("Unknown record type in local database");
                                                                                }
                                                                            }
                                                                            i13 = i3;
                                                                            str4 = str4;
                                                                            str3 = str3;
                                                                            x0lVar2 = x0lVar2;
                                                                            cursorQuery = cursorQuery;
                                                                            h3lVar = h3lVar;
                                                                            i12 = 4;
                                                                        }
                                                                    }
                                                                    i3 = 3;
                                                                    i13 = i3;
                                                                    str4 = str4;
                                                                    str3 = str3;
                                                                    x0lVar2 = x0lVar2;
                                                                    cursorQuery = cursorQuery;
                                                                    h3lVar = h3lVar;
                                                                    i12 = 4;
                                                                } catch (SQLiteDatabaseLockedException unused11) {
                                                                    cursorQuery = cursorQuery;
                                                                } catch (SQLiteFullException e11) {
                                                                    e = e11;
                                                                    cursorQuery = cursorQuery;
                                                                } catch (SQLiteException e12) {
                                                                    e = e12;
                                                                    cursorQuery = cursorQuery;
                                                                }
                                                            } catch (SQLiteDatabaseLockedException unused12) {
                                                                str3 = str3;
                                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                SystemClock.sleep(i10);
                                                                i10 += 20;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseF0 != null) {
                                                                    sQLiteDatabaseF0.close();
                                                                }
                                                                i11 = i2 + 1;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                h3lVar = h3lVar;
                                                                str5 = str5;
                                                                i9 = 5;
                                                            } catch (SQLiteFullException e13) {
                                                                e = e13;
                                                                str3 = str3;
                                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                k2l k2lVar110 = f4lVar4.x;
                                                                f4l.m(k2lVar110);
                                                                k2lVar110.x.b("Error reading entries from local database", e);
                                                                zzkVarN.v = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseF0 != null) {
                                                                    sQLiteDatabaseF0.close();
                                                                }
                                                                i11 = i2 + 1;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                h3lVar = h3lVar;
                                                                str5 = str5;
                                                                i9 = 5;
                                                            } catch (SQLiteException e14) {
                                                                e = e14;
                                                                str3 = str3;
                                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                                if (sQLiteDatabaseF0 != null) {
                                                                    sQLiteDatabaseF0.endTransaction();
                                                                }
                                                                k2l k2lVar111 = f4lVar4.x;
                                                                f4l.m(k2lVar111);
                                                                k2lVar111.x.b("Error reading entries from local database", e);
                                                                zzkVarN.v = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseF0 != null) {
                                                                    sQLiteDatabaseF0.close();
                                                                }
                                                                i11 = i2 + 1;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                h3lVar = h3lVar;
                                                                str5 = str5;
                                                                i9 = 5;
                                                            }
                                                        } catch (SQLiteDatabaseLockedException unused13) {
                                                            str4 = str4;
                                                        } catch (SQLiteFullException e15) {
                                                            e = e15;
                                                            str4 = str4;
                                                        } catch (SQLiteException e16) {
                                                            e = e16;
                                                            str4 = str4;
                                                        }
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        cursorQuery = cursorQuery;
                                                    }
                                                }
                                                cursorQuery = cursorQuery;
                                                h3lVar = h3lVar;
                                                str4 = str4;
                                                str3 = str3;
                                                i = 0;
                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                try {
                                                    if (sQLiteDatabaseF0.delete("messages", "rowid <= ?", new String[]{Long.toString(j3)}) < arrayList.size()) {
                                                        k2l k2lVar20 = f4lVar4.x;
                                                        f4l.m(k2lVar20);
                                                        k2lVar20.x.a("Fewer entries removed from local database than expected");
                                                    }
                                                    sQLiteDatabaseF0.setTransactionSuccessful();
                                                    sQLiteDatabaseF0.endTransaction();
                                                    cursorQuery.close();
                                                    sQLiteDatabaseF0.close();
                                                } catch (SQLiteDatabaseLockedException unused14) {
                                                    SystemClock.sleep(i10);
                                                    i10 += 20;
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    if (sQLiteDatabaseF0 != null) {
                                                        sQLiteDatabaseF0.close();
                                                    }
                                                    i11 = i2 + 1;
                                                    str4 = str4;
                                                    str3 = str3;
                                                    h3lVar = h3lVar;
                                                    str5 = str5;
                                                    i9 = 5;
                                                } catch (SQLiteFullException e17) {
                                                    e = e17;
                                                    k2l k2lVar112 = f4lVar4.x;
                                                    f4l.m(k2lVar112);
                                                    k2lVar112.x.b("Error reading entries from local database", e);
                                                    zzkVarN.v = true;
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    if (sQLiteDatabaseF0 != null) {
                                                        sQLiteDatabaseF0.close();
                                                    }
                                                    i11 = i2 + 1;
                                                    str4 = str4;
                                                    str3 = str3;
                                                    h3lVar = h3lVar;
                                                    str5 = str5;
                                                    i9 = 5;
                                                } catch (SQLiteException e18) {
                                                    e = e18;
                                                    if (sQLiteDatabaseF0 != null) {
                                                        sQLiteDatabaseF0.endTransaction();
                                                    }
                                                    k2l k2lVar113 = f4lVar4.x;
                                                    f4l.m(k2lVar113);
                                                    k2lVar113.x.b("Error reading entries from local database", e);
                                                    zzkVarN.v = true;
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    if (sQLiteDatabaseF0 != null) {
                                                        sQLiteDatabaseF0.close();
                                                    }
                                                    i11 = i2 + 1;
                                                    str4 = str4;
                                                    str3 = str3;
                                                    h3lVar = h3lVar;
                                                    str5 = str5;
                                                    i9 = 5;
                                                }
                                            } catch (SQLiteDatabaseLockedException unused15) {
                                                h3lVar = h3lVar;
                                                str3 = str3;
                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                str4 = str4;
                                                cursorQuery = null;
                                                SystemClock.sleep(i10);
                                                i10 += 20;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                if (sQLiteDatabaseF0 != null) {
                                                    sQLiteDatabaseF0.close();
                                                }
                                                i11 = i2 + 1;
                                                str4 = str4;
                                                str3 = str3;
                                                h3lVar = h3lVar;
                                                str5 = str5;
                                                i9 = 5;
                                            } catch (SQLiteFullException e19) {
                                                e = e19;
                                                h3lVar = h3lVar;
                                                str3 = str3;
                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                str4 = str4;
                                                cursorQuery = null;
                                                k2l k2lVar114 = f4lVar4.x;
                                                f4l.m(k2lVar114);
                                                k2lVar114.x.b("Error reading entries from local database", e);
                                                zzkVarN.v = true;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                if (sQLiteDatabaseF0 != null) {
                                                    sQLiteDatabaseF0.close();
                                                }
                                                i11 = i2 + 1;
                                                str4 = str4;
                                                str3 = str3;
                                                h3lVar = h3lVar;
                                                str5 = str5;
                                                i9 = 5;
                                            } catch (SQLiteException e20) {
                                                e = e20;
                                                h3lVar = h3lVar;
                                                str3 = str3;
                                                sQLiteDatabaseF0 = sQLiteDatabaseF0;
                                                str4 = str4;
                                                cursorQuery = null;
                                                if (sQLiteDatabaseF0 != null) {
                                                    sQLiteDatabaseF0.endTransaction();
                                                }
                                                k2l k2lVar115 = f4lVar4.x;
                                                f4l.m(k2lVar115);
                                                k2lVar115.x.b("Error reading entries from local database", e);
                                                zzkVarN.v = true;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                if (sQLiteDatabaseF0 != null) {
                                                    sQLiteDatabaseF0.close();
                                                }
                                                i11 = i2 + 1;
                                                str4 = str4;
                                                str3 = str3;
                                                h3lVar = h3lVar;
                                                str5 = str5;
                                                i9 = 5;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            i2 = i11;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        i2 = i11;
                                        cursorQuery2 = null;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused16) {
                                i2 = i11;
                                str5 = str5;
                                h3lVar = h3lVar;
                                str4 = str4;
                                str3 = str3;
                                sQLiteDatabaseF0 = null;
                            } catch (SQLiteFullException e21) {
                                e = e21;
                                i2 = i11;
                                str5 = str5;
                                h3lVar = h3lVar;
                                str4 = str4;
                                str3 = str3;
                                sQLiteDatabaseF0 = null;
                            } catch (SQLiteException e22) {
                                e = e22;
                                i2 = i11;
                                str5 = str5;
                                h3lVar = h3lVar;
                                str4 = str4;
                                str3 = str3;
                                sQLiteDatabaseF0 = null;
                            } catch (Throwable th14) {
                                th = th14;
                                cursor = null;
                                sQLiteDatabaseF0 = null;
                            }
                        } else {
                            h3lVar = h3lVar;
                            i = 0;
                            k2l k2lVar21 = f4lVar4.x;
                            f4l.m(k2lVar21);
                            k2lVar21.A.a("Failed to read events from database in reasonable time");
                            arrayList = null;
                        }
                        i11 = i2 + 1;
                        str4 = str4;
                        str3 = str3;
                        h3lVar = h3lVar;
                        str5 = str5;
                        i9 = 5;
                    }
                } else {
                    f4lVar = f4lVar3;
                    h3lVar = h3lVar;
                    i = 0;
                }
                if (arrayList != null) {
                    arrayList2.addAll(arrayList);
                    size = arrayList.size();
                } else {
                    size = i;
                }
                if (k3Var != null && size < 100) {
                    arrayList2.add(new yzk(k3Var, velVar2.u, velVar2.B));
                }
                i4 = i;
                for (size2 = arrayList2.size(); i4 < size2; size2 = size2) {
                    yzkVar = (yzk) arrayList2.get(i4);
                    k3Var2 = yzkVar.a;
                    x0lVar = z0l.N0;
                    if (zrkVar.j0(null, x0lVar)) {
                        str2 = yzkVar.b;
                        if (!TextUtils.isEmpty(str2)) {
                            velVar2 = new vel(velVar2.q, velVar2.t, str2, yzkVar.c, velVar2.v, velVar2.w, velVar2.x, velVar2.y, velVar2.z, velVar2.A, velVar2.C, velVar2.D, velVar2.E, velVar2.F, velVar2.G, velVar2.H, velVar2.I, velVar2.J, velVar2.K, velVar2.L, velVar2.M, velVar2.N, velVar2.O, velVar2.P, velVar2.Q, velVar2.R, velVar2.S, velVar2.T, velVar2.U, velVar2.V, velVar2.W, velVar2.X, velVar2.Y, velVar2.Z, velVar2.a0);
                        }
                    }
                    if (zrkVar.j0(null, z0l.f1)) {
                        String str6 = velVar2.q;
                        String str7 = velVar2.t;
                        String str8 = velVar2.u;
                        long j4 = velVar2.B;
                        String str9 = velVar2.v;
                        long j5 = velVar2.w;
                        long j6 = velVar2.x;
                        String str10 = velVar2.y;
                        boolean z = velVar2.z;
                        boolean z2 = velVar2.A;
                        String str11 = velVar2.C;
                        long j7 = velVar2.D;
                        int i15 = velVar2.E;
                        boolean z3 = velVar2.F;
                        boolean z4 = velVar2.G;
                        Boolean bool = velVar2.H;
                        long j8 = velVar2.I;
                        List list = velVar2.J;
                        String str12 = velVar2.K;
                        String str13 = velVar2.L;
                        String str14 = velVar2.M;
                        boolean z5 = velVar2.N;
                        long j9 = velVar2.O;
                        int i16 = velVar2.P;
                        String str15 = velVar2.Q;
                        int i17 = velVar2.R;
                        long j10 = velVar2.S;
                        String str16 = velVar2.T;
                        String str17 = velVar2.U;
                        long j11 = velVar2.V;
                        int i18 = velVar2.W;
                        long j12 = velVar2.X;
                        f4l.k(h3lVar);
                        h3l h3lVar2 = h3lVar;
                        long jA = h3lVar2.G.a();
                        f4lVar2 = f4lVar;
                        o1l o1lVar = f4lVar2.z;
                        f4l.l(o1lVar);
                        o1lVar.P();
                        velVar2 = new vel(str6, str7, str8, j4, str9, j5, j6, str10, z, z2, str11, j7, i15, z3, z4, bool, j8, list, str12, str13, str14, z5, j9, i16, str15, i17, j10, str16, str17, j11, i18, j12, jA, o1lVar.v, h3lVar2.C.a());
                    } else {
                        f4lVar2 = f4lVar;
                    }
                    if (k3Var2 instanceof itk) {
                        try {
                            xe8Var2.getClass();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                xe8Var2.getClass();
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                try {
                                    f1lVar.t((itk) k3Var2, velVar2);
                                    f4l.m(k2lVar);
                                    k2lVar2 = k2lVar;
                                    try {
                                        k2lVar2.F.a("Logging telemetry for logEvent from database");
                                        fscVar = fsc.w;
                                        if (fscVar == null) {
                                            context = context3;
                                            try {
                                                fscVar = new fsc(context, f4lVar2);
                                                fsc.w = fscVar;
                                            } catch (RemoteException e23) {
                                                e = e23;
                                                f4l.m(k2lVar2);
                                                k2lVar2.x.b("Failed to send event to the service", e);
                                                if (jCurrentTimeMillis != 0) {
                                                    fsc fscVar2 = fsc.w;
                                                    if (fscVar2 == null) {
                                                        fscVar2 = new fsc(context, f4lVar2);
                                                        fsc.w = fscVar2;
                                                    }
                                                    xe8Var2.getClass();
                                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                    xe8Var2.getClass();
                                                    fscVar2.y(13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, jCurrentTimeMillis2);
                                                }
                                            }
                                        } else {
                                            context = context3;
                                        }
                                        fsc fscVar3 = fscVar;
                                        xe8Var2.getClass();
                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        xe8Var2.getClass();
                                        fscVar3.y(0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, jCurrentTimeMillis3);
                                    } catch (RemoteException e24) {
                                        e = e24;
                                        context = context3;
                                    }
                                } catch (RemoteException e25) {
                                    e = e25;
                                    context = context3;
                                    k2lVar2 = k2lVar;
                                }
                            } catch (RemoteException e26) {
                                e = e26;
                                context = context3;
                                k2lVar2 = k2lVar;
                                jElapsedRealtime = 0;
                            }
                        } catch (RemoteException e27) {
                            e = e27;
                            context = context3;
                            k2lVar2 = k2lVar;
                            jElapsedRealtime = 0;
                            jCurrentTimeMillis = 0;
                        }
                    } else {
                        context = context3;
                        k2lVar2 = k2lVar;
                        if (k3Var2 instanceof acl) {
                            try {
                                f1lVar.k((acl) k3Var2, velVar2);
                            } catch (RemoteException e28) {
                                f4l.m(k2lVar2);
                                k2lVar2.x.b("Failed to send user property to the service", e28);
                            }
                        } else if (k3Var2 instanceof dpk) {
                            try {
                                f1lVar.l((dpk) k3Var2, velVar2);
                            } catch (RemoteException e29) {
                                f4l.m(k2lVar2);
                                k2lVar2.x.b("Failed to send conditional user property to the service", e29);
                            }
                        } else if (f4lVar2.v.j0(null, x0lVar) || !(k3Var2 instanceof wsk)) {
                            f4l.m(k2lVar2);
                            k2lVar2.x.a("Discarding data. Unrecognized parcel type.");
                        } else {
                            try {
                                f1lVar.h(((wsk) k3Var2).i(), velVar2);
                            } catch (RemoteException e30) {
                                f4l.m(k2lVar2);
                                k2lVar2.x.b("Failed to send default event parameters to the service", e30);
                            }
                        }
                    }
                    i4++;
                    f4lVar = f4lVar2;
                    k2lVar = k2lVar2;
                    context3 = context;
                }
                k2lVar3 = k2lVar;
                context2 = context3;
                xe8Var = xe8Var2;
                h3lVar = h3lVar;
                i5 = 100;
                i7 = i8 + 1;
                i6 = size;
                f4lVar3 = f4lVar;
            }
            h3lVar = h3lVar;
            i = 0;
            arrayList = null;
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = i;
            }
            if (k3Var != null) {
                arrayList2.add(new yzk(k3Var, velVar2.u, velVar2.B));
            }
            i4 = i;
            while (i4 < size2) {
                yzkVar = (yzk) arrayList2.get(i4);
                k3Var2 = yzkVar.a;
                x0lVar = z0l.N0;
                if (zrkVar.j0(null, x0lVar)) {
                    str2 = yzkVar.b;
                    if (!TextUtils.isEmpty(str2)) {
                        velVar2 = new vel(velVar2.q, velVar2.t, str2, yzkVar.c, velVar2.v, velVar2.w, velVar2.x, velVar2.y, velVar2.z, velVar2.A, velVar2.C, velVar2.D, velVar2.E, velVar2.F, velVar2.G, velVar2.H, velVar2.I, velVar2.J, velVar2.K, velVar2.L, velVar2.M, velVar2.N, velVar2.O, velVar2.P, velVar2.Q, velVar2.R, velVar2.S, velVar2.T, velVar2.U, velVar2.V, velVar2.W, velVar2.X, velVar2.Y, velVar2.Z, velVar2.a0);
                    }
                }
                if (zrkVar.j0(null, z0l.f1)) {
                    String str18 = velVar2.q;
                    String str19 = velVar2.t;
                    String str20 = velVar2.u;
                    long j13 = velVar2.B;
                    String str21 = velVar2.v;
                    long j14 = velVar2.w;
                    long j15 = velVar2.x;
                    String str110 = velVar2.y;
                    boolean z6 = velVar2.z;
                    boolean z7 = velVar2.A;
                    String str111 = velVar2.C;
                    long j16 = velVar2.D;
                    int i19 = velVar2.E;
                    boolean z8 = velVar2.F;
                    boolean z9 = velVar2.G;
                    Boolean bool2 = velVar2.H;
                    long j17 = velVar2.I;
                    List list2 = velVar2.J;
                    String str112 = velVar2.K;
                    String str113 = velVar2.L;
                    String str114 = velVar2.M;
                    boolean z10 = velVar2.N;
                    long j18 = velVar2.O;
                    int i110 = velVar2.P;
                    String str115 = velVar2.Q;
                    int i111 = velVar2.R;
                    long j19 = velVar2.S;
                    String str116 = velVar2.T;
                    String str117 = velVar2.U;
                    long j110 = velVar2.V;
                    int i112 = velVar2.W;
                    long j111 = velVar2.X;
                    f4l.k(h3lVar);
                    h3l h3lVar3 = h3lVar;
                    long jA2 = h3lVar3.G.a();
                    f4lVar2 = f4lVar;
                    o1l o1lVar2 = f4lVar2.z;
                    f4l.l(o1lVar2);
                    o1lVar2.P();
                    velVar2 = new vel(str18, str19, str20, j13, str21, j14, j15, str110, z6, z7, str111, j16, i19, z8, z9, bool2, j17, list2, str112, str113, str114, z10, j18, i110, str115, i111, j19, str116, str117, j110, i112, j111, jA2, o1lVar2.v, h3lVar3.C.a());
                } else {
                    f4lVar2 = f4lVar;
                }
                if (k3Var2 instanceof itk) {
                    xe8Var2.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    xe8Var2.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    f1lVar.t((itk) k3Var2, velVar2);
                    f4l.m(k2lVar);
                    k2lVar2 = k2lVar;
                    k2lVar2.F.a("Logging telemetry for logEvent from database");
                    fscVar = fsc.w;
                    if (fscVar == null) {
                        context = context3;
                        fscVar = new fsc(context, f4lVar2);
                        fsc.w = fscVar;
                    } else {
                        context = context3;
                    }
                    fsc fscVar4 = fscVar;
                    xe8Var2.getClass();
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    xe8Var2.getClass();
                    fscVar4.y(0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, jCurrentTimeMillis4);
                } else {
                    context = context3;
                    k2lVar2 = k2lVar;
                    if (k3Var2 instanceof acl) {
                        f1lVar.k((acl) k3Var2, velVar2);
                    } else if (k3Var2 instanceof dpk) {
                        f1lVar.l((dpk) k3Var2, velVar2);
                    } else if (f4lVar2.v.j0(null, x0lVar)) {
                        f4l.m(k2lVar2);
                        k2lVar2.x.a("Discarding data. Unrecognized parcel type.");
                    } else {
                        f4l.m(k2lVar2);
                        k2lVar2.x.a("Discarding data. Unrecognized parcel type.");
                    }
                }
                i4++;
                f4lVar = f4lVar2;
                k2lVar = k2lVar2;
                context3 = context;
            }
            k2lVar3 = k2lVar;
            context2 = context3;
            xe8Var = xe8Var2;
            h3lVar = h3lVar;
            i5 = 100;
            i7 = i8 + 1;
            i6 = size;
            f4lVar3 = f4lVar;
        }
    }

    public final void u0(dpk dpkVar) {
        boolean zG0;
        P();
        a0();
        f4l f4lVar = (f4l) this.q;
        f4lVar.getClass();
        zzk zzkVarN = f4lVar.n();
        f4l f4lVar2 = (f4l) zzkVarN.q;
        f4l.k(f4lVar2.A);
        byte[] bArrL0 = gcl.L0(dpkVar);
        if (bArrL0.length > 131072) {
            k2l k2lVar = f4lVar2.x;
            f4l.m(k2lVar);
            k2lVar.y.a("Conditional user property too long for local database. Sending directly to service");
            zG0 = false;
        } else {
            zG0 = zzkVarN.g0(2, bArrL0);
        }
        o0(new v9l(this, q0(true), zG0, new dpk(dpkVar)));
    }
}
