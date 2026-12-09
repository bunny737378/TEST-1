package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class opa {
    public static final Logger a = Logger.getLogger(opa.class.getName());
    public static final String b = "Sent." + hp6.class.getName() + ".execute";
    public static final bgd c;
    public static final AtomicLong d;
    public static volatile wi2 e;
    public static volatile er4 f;

    static {
        drh.a.getClass();
        c = bgd.M;
        d = new AtomicLong();
        e = null;
        f = null;
        try {
            e = new wi2();
            f = new er4((byte) 27);
        } catch (Exception e2) {
            a.log(Level.WARNING, "Cannot initialize default OpenCensus HTTP propagation text format.", (Throwable) e2);
        }
        try {
            zjd zjdVar = (zjd) drh.a.a.t;
            String str = b;
            fx6 fx6Var = nx6.t;
            Object[] objArr = {str};
            zsk.p(1, objArr);
            d2d d2dVarM = nx6.m(1, objArr);
            xuh.q("spanNames", d2dVarM);
            synchronized (zjdVar.a) {
                try {
                    zjdVar.a.addAll(d2dVarM);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e3) {
            a.log(Level.WARNING, "Cannot register default OpenCensus span names for collection.", (Throwable) e3);
        }
    }

    public static fq0 a(Integer num) {
        l9g l9gVar;
        if (num == null) {
            l9gVar = l9g.d;
        } else if (dr4.N(num.intValue())) {
            l9gVar = l9g.c;
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 400) {
                l9gVar = l9g.e;
            } else if (iIntValue == 401) {
                l9gVar = l9g.h;
            } else if (iIntValue == 403) {
                l9gVar = l9g.g;
            } else if (iIntValue == 404) {
                l9gVar = l9g.f;
            } else if (iIntValue != 412) {
                l9gVar = iIntValue != 500 ? l9g.d : l9g.j;
            } else {
                l9gVar = l9g.i;
            }
        }
        return new fq0(false, l9gVar);
    }

    public static void b(c2g c2gVar, int i) {
        d.getAndIncrement();
        bvc.q(i, "type");
    }
}
