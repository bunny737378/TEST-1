package defpackage;

import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class q1l extends uxk {
    public final void a0() {
        P();
        f4l f4lVar = (f4l) this.q;
        h3l h3lVar = f4lVar.w;
        f4l.k(h3lVar);
        f4lVar.C.getClass();
        if (h3lVar.i0(System.currentTimeMillis())) {
            h3l h3lVar2 = f4lVar.w;
            f4l.k(h3lVar2);
            h3lVar2.D.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.F.a("Detected application was in foreground");
                c0(System.currentTimeMillis(), SystemClock.elapsedRealtime());
            }
        }
    }

    public final void b0(long j, long j2) {
        P();
        f4l f4lVar = (f4l) this.q;
        o1l o1lVar = f4lVar.z;
        f4l.l(o1lVar);
        o1lVar.d0();
        h3l h3lVar = f4lVar.w;
        f4l.k(h3lVar);
        if (h3lVar.i0(j)) {
            f4l.k(h3lVar);
            h3lVar.D.a(true);
            f4lVar.q().e0();
        }
        f4l.k(h3lVar);
        h3lVar.G.b(j);
        b3l b3lVar = h3lVar.D;
        if (!b3lVar.c) {
            b3lVar.c = true;
            h3l h3lVar2 = b3lVar.e;
            b3lVar.d = h3lVar2.e0().getBoolean(b3lVar.a, b3lVar.b);
        }
        if (b3lVar.d) {
            c0(j, j2);
        }
    }

    public final void c0(long j, long j2) {
        P();
        f4l f4lVar = (f4l) this.q;
        if (f4lVar.b()) {
            h3l h3lVar = f4lVar.w;
            f4l.k(h3lVar);
            h3lVar.G.b(j);
            f4lVar.C.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.F.b("Session started, time", Long.valueOf(jElapsedRealtime));
            long j3 = j / 1000;
            Long lValueOf = Long.valueOf(j3);
            u8l u8lVar = f4lVar.E;
            f4l.l(u8lVar);
            u8lVar.o0(j, lValueOf, "auto", "_sid");
            f4l.k(h3lVar);
            h3lVar.H.b(j3);
            h3lVar.D.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j3);
            f4l.l(u8lVar);
            u8lVar.l0(j, j2, bundle, "auto", "_s");
            String strH = h3lVar.L.h();
            if (TextUtils.isEmpty(strH)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strH);
            f4l.l(u8lVar);
            u8lVar.l0(j, j2, bundle2, "auto", "_ssr");
        }
    }
}
