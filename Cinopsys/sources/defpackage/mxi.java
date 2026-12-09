package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: loaded from: classes.dex */
public final class mxi implements hxi, kd1, c3d, wnk, ecl, koa, vfg {
    public final /* synthetic */ byte q;
    public final Object t;

    public mxi(float f, float f2, j30 j30Var) {
        this.q = (byte) 0;
        int[] iArr = fxi.a;
        this.t = new gy0((j30Var == null && f == 1.0f && f2 == 1500.0f) ? ky3.q : j30Var != null ? new vmb(f, f2, j30Var) : new exi(f, f2));
    }

    @Override // defpackage.wnk
    public final Object a() {
        Context context = ((lo4) ((b0l) this.t).t).q;
        if (context != null) {
            return new euk(new mu5("AppUpdateListenerRegistry"), new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), context);
        }
        vbd.s("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    @Override // defpackage.c3d
    public final void accept(Object obj, Object obj2) {
        ((tik) ((zik) obj).u()).J((syg) this.t);
        ((jyg) obj2).a.l(null);
    }

    @Override // defpackage.hxi, defpackage.dxi
    public final boolean b() {
        return false;
    }

    @Override // defpackage.ecl
    public final void c(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        u8l u8lVar = (u8l) this.t;
        if (!zIsEmpty) {
            ds.r("Unexpected call on client side");
            return;
        }
        f4l f4lVar = (f4l) u8lVar.q;
        f4lVar.C.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        f4lVar.C.getClass();
        u8lVar.i0("auto", "_err", bundle, true, true, jCurrentTimeMillis, SystemClock.elapsedRealtime());
    }

    @Override // defpackage.dxi
    public final long d(j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return ((gy0) this.t).d(j30Var, j30Var2, j30Var3);
    }

    @Override // defpackage.koa
    public final void e(nfl nflVar) {
        pal palVar = (pal) this.t;
        if (nflVar.d) {
            palVar.cancel(false);
            return;
        }
        if (nflVar.j()) {
            palVar.n(nflVar.h());
            return;
        }
        Exception excG = nflVar.g();
        if (excG != null) {
            palVar.o(excG);
        } else {
            w46.q();
        }
    }

    @Override // defpackage.kd1
    public final void f(int i) {
        ((f36) this.t).f(i);
    }

    @Override // defpackage.kd1
    public final void g() {
        ((f36) this.t).g();
    }

    @Override // defpackage.vfg
    public final Object get() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 7:
                Object obj2 = zal.i;
                return (lel) ((tra) ((b0l) obj).get()).c();
            default:
                afl aflVar = (afl) obj;
                ts9 ts9Var = (ts9) aflVar.c.get();
                ts9Var.getClass();
                hcl hclVar = (hcl) aflVar.b.get();
                hclVar.getClass();
                y9l y9lVar = hclVar.a;
                iyg iygVarB = iyg.b();
                iygVarB.d = new z8a(y9lVar, (byte) 20);
                iygVarB.a = new a85[]{v76.f};
                iygVarB.b = false;
                v vVarB = hcl.b(y9lVar.b(0, iygVarB.a()));
                w wVar = new w(vVarB, dcl.class, nel.c);
                vVarB.a(wVar, bv3.I(ts9Var, wVar));
                u3 u3VarR = v3.r(wVar, new rdl(aflVar, (byte) 1), ts9Var);
                u3VarR.a(new m70((Object) u3VarR, (byte) 28), ts9Var);
                return u3VarR;
        }
    }

    @Override // defpackage.dxi
    public final j30 h(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return ((gy0) this.t).h(j, j30Var, j30Var2, j30Var3);
    }

    @Override // defpackage.dxi
    public final j30 k(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return ((gy0) this.t).k(j, j30Var, j30Var2, j30Var3);
    }

    @Override // defpackage.dxi
    public final j30 l(j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return ((gy0) this.t).l(j30Var, j30Var2, j30Var3);
    }

    public /* synthetic */ mxi(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    public mxi(AppMeasurementSdk appMeasurementSdk, pe8 pe8Var) {
        this.q = (byte) 4;
        this.t = pe8Var;
        appMeasurementSdk.a(new xyk(this));
    }
}
