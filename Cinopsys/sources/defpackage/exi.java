package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class exi implements k30, ld1, zoa, noa, joa, vfg {
    public final /* synthetic */ byte q;
    public final Object t;

    public exi(ns7 ns7Var) {
        this.q = (byte) 1;
        ns7Var.getClass();
        this.t = new WeakReference(ns7Var);
    }

    public static exi b(String str) {
        return new exi((Object) ((TextUtils.isEmpty(str) || str.length() > 1) ? izk.t : lzk.e(str.charAt(0))), (byte) 4);
    }

    @Override // defpackage.ld1
    public final void a(x43 x43Var) {
        ((g36) this.t).a(x43Var);
    }

    @Override // defpackage.zoa
    public final void d(Object obj) {
        ((CountDownLatch) this.t).countDown();
    }

    @Override // defpackage.vfg
    public final Object get() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 5:
                Context context = (Context) ((v70) obj).q;
                Object obj2 = zal.i;
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                    applicationInfo.getClass();
                    return new fqb(applicationInfo);
                } catch (PackageManager.NameNotFoundException unused) {
                    return r.q;
                }
            default:
                ts9 ts9Var = (ts9) ((vfg) obj).get();
                ts9Var.getClass();
                nji njiVarT = nji.t(sxk.c);
                return new ps9(njiVarT, ts9Var.t.schedule(njiVarT, 10000L, TimeUnit.MILLISECONDS));
        }
    }

    @Override // defpackage.joa
    public final void l() {
        ((CountDownLatch) this.t).countDown();
    }

    @Override // defpackage.noa
    public final void p(Exception exc) {
        ((CountDownLatch) this.t).countDown();
    }

    public /* synthetic */ exi() {
        this.q = (byte) 3;
        this.t = new CountDownLatch(1);
    }

    public /* synthetic */ exi(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    public exi(float f, float f2) {
        this.q = (byte) 0;
        this.t = new og5(f, f2);
    }

    @Override // defpackage.k30
    public final fg5 get(int i) {
        return (og5) this.t;
    }
}
