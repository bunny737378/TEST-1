package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.MenuItem;
import com.cinopsys.movieshows.CinopsysApp;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p4 {
    public Object a;
    public Object b;

    public p4(byte b) {
        switch (b) {
            case 3:
                this.a = o5g.a(0);
                this.b = vtf.a;
                break;
            default:
                this.b = new int[2];
                break;
        }
    }

    public abstract void c(Object obj, uu5 uu5Var);

    public final void d() {
        q70 q70Var = (q70) this.a;
        if (q70Var != null) {
            try {
                ((t70) this.b).C.unregisterReceiver(q70Var);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter e();

    /* JADX WARN: Code duplicated, block: B:27:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:46:0x0108  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        if (r13.a(r11, r0, r12, r1) != r6) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0174, code lost:
    
        if (r13.a(r11, r0, r12, r1) == r6) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(android.content.Context r11, int r12, defpackage.la3 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p4.f(android.content.Context, int, la3):java.lang.Object");
    }

    public abstract int[] g(int i);

    public final MenuItem h(MenuItem menuItem) {
        if (!(menuItem instanceof hgg)) {
            return menuItem;
        }
        hgg hggVar = (hgg) menuItem;
        rrf rrfVar = (rrf) this.b;
        if (rrfVar == null) {
            rrfVar = new rrf(0);
            this.b = rrfVar;
        }
        MenuItem menuItem2 = (MenuItem) rrfVar.get(hggVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        dk9 dk9Var = new dk9((Context) this.a, hggVar);
        ((rrf) this.b).put(hggVar, dk9Var);
        return dk9Var;
    }

    public final Object i(Context context, hc0 hc0Var, Bundle bundle, wt5 wt5Var, la3 la3Var) {
        cbe cbeVar = dbe.a;
        jx5 jx5Var = new jx5(context, hc0Var, this, bundle, wt5Var, null);
        cbeVar.getClass();
        return cbe.a(cbeVar, jx5Var, la3Var);
    }

    public final int[] j(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public wtf k() {
        return (vtf) this.b;
    }

    public final String l() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        e77.X("text");
        throw null;
    }

    public void m(String str) {
        this.a = str;
    }

    public abstract int n();

    public abstract Object o(Context context, int i, la3 la3Var);

    public abstract void p();

    public final Object q(Context context, hc0 hc0Var, ix5 ix5Var) {
        new px5(context);
        if (hc0Var == null) {
            ds.i("This method only accepts App Widget Glance Id");
            return null;
        }
        int i = hc0Var.a;
        context.getClass();
        Object applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        Object objD = ((u7k) ((CinopsysApp) ((ga0) applicationContext)).d().a.c0.getValue()).d(i, ix5Var);
        return objD == jc3.q ? objD : woi.a;
    }

    public abstract int[] r(int i);

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final void s(Context context, hc0 hc0Var, la3 la3Var) {
        rf2 rf2Var;
        m1d m1dVar;
        Context context2;
        int i;
        Object obj;
        if (la3Var instanceof rf2) {
            rf2Var = (rf2) la3Var;
            int i2 = rf2Var.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rf2Var.A = i2 - Integer.MIN_VALUE;
            } else {
                rf2Var = new rf2(this, la3Var);
            }
        } else {
            rf2Var = new rf2(this, la3Var);
        }
        rf2 rf2Var2 = rf2Var;
        Object obj2 = rf2Var2.y;
        int i3 = rf2Var2.A;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj2);
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            new px5(applicationContext);
            if (hc0Var == null) {
                ds.i("This method only accepts App Widget Glance Id");
                return;
            }
            int i4 = hc0Var.a;
            m1d m1dVar2 = new m1d();
            m1dVar2.q = ((Number) ((n5g) this.a).getValue()).intValue();
            ay3 ay3Var = xc4.a;
            gx3 gx3Var = gx3.u;
            sf2 sf2Var = new sf2(this, applicationContext, i4, ja3Var, (byte) 1);
            rf2Var2.v = applicationContext;
            rf2Var2.w = m1dVar2;
            rf2Var2.x = i4;
            rf2Var2.A = 1;
            Object objT = i53.T(gx3Var, sf2Var, rf2Var2);
            if (objT == jc3.q) {
                return;
            }
            m1dVar = m1dVar2;
            context2 = applicationContext;
            i = i4;
            obj = objT;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    throw lra.f(obj2);
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            int i5 = rf2Var2.x;
            m1d m1dVar3 = rf2Var2.w;
            Context context3 = rf2Var2.v;
            d26.N(obj2);
            context2 = context3;
            m1dVar = m1dVar3;
            obj = obj2;
            i = i5;
        }
        cz2 cz2Var = new cz2(1644049117, true, new lm((byte) 3, i, obj, (Object) this, (Object) m1dVar, (Object) context2));
        rf2Var2.v = ja3Var;
        rf2Var2.w = 0;
        rf2Var2.x = i;
        rf2Var2.A = 2;
        zr4.O(cz2Var, rf2Var2);
    }

    public final void t() {
        d();
        IntentFilter intentFilterE = e();
        if (intentFilterE.countActions() == 0) {
            return;
        }
        q70 q70Var = (q70) this.a;
        if (q70Var == null) {
            q70Var = new q70(this, (byte) 0);
            this.a = q70Var;
        }
        ((t70) this.b).C.registerReceiver(q70Var, intentFilterE);
    }

    public abstract void u(ni1 ni1Var);

    public p4(Context context) {
        this.a = context;
    }

    public p4(jlc jlcVar, String str) {
        str.getClass();
        this.b = jlcVar;
        this.a = str;
    }

    public p4(t70 t70Var) {
        this.b = t70Var;
    }
}
