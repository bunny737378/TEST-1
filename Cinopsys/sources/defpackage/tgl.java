package defpackage;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class tgl implements sgl, qkk {
    public static final String i = new String();
    public final Level a;
    public final long b;
    public ygl c;
    public okk d;
    public wkk e;
    public zlk f;
    public Object[] g;
    public final /* synthetic */ vgl h;

    public tgl(vgl vglVar, Level level) {
        this.h = vglVar;
        wlk.a.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        jn4.j0("level", level);
        this.a = level;
        this.b = nanos;
    }

    @Override // defpackage.qkk
    public final qkk a() {
        nkk nkkVar = new nkk();
        nkkVar.b = 0;
        if (this.d == null) {
            this.d = nkkVar;
        }
        return this;
    }

    @Override // defpackage.qkk
    public final void b(String str, Object[] objArr) {
        boolean z;
        ygl yglVar;
        pkk pkkVarA = this.d;
        mkk mkkVar = okk.a;
        if (pkkVarA == null) {
            ((amk) wlk.a).getClass();
            amk.b.getClass();
            this.d = mkkVar;
            pkkVarA = mkkVar;
        }
        if (pkkVarA != mkkVar) {
            ygl yglVar2 = this.c;
            if (yglVar2 != null && yglVar2.j0() > 0) {
                int iJ0 = yglVar2.j0();
                for (int i2 = 0; i2 < iJ0; i2++) {
                    if (xgl.f.equals(yglVar2.l0(i2))) {
                        pkkVarA = ykk.a(pkkVarA, yglVar2.n0(i2));
                    }
                }
            }
        } else {
            pkkVarA = null;
        }
        rn3 rn3VarD = d();
        int iJ1 = rn3VarD.j0();
        for (int i3 = 0; i3 < iJ1; i3++) {
            if (rn3VarD.l0(i3).a == "eye3tag") {
                if (rn3VarD.p0(xgl.a) != null) {
                    break;
                }
                rkk rkkVar = xgl.i;
                if (rn3VarD.p0(rkkVar) != null) {
                    break;
                }
                e(rkkVar, zkk.t);
                break;
            }
        }
        ygl yglVar3 = this.c;
        if (yglVar3 != null) {
            if (pkkVarA != null) {
                rgl.c(yglVar3);
                wkk wkkVarB = wkk.b(wkk.b(null, pgl.c(this.c, pkkVarA)), xkk.c(this.c, pkkVarA));
                this.e = wkkVarB;
                z = wkkVarB != wkk.a;
            }
            ygl yglVar4 = this.c;
            rkk rkkVar2 = xgl.i;
            zkk zkkVar = (zkk) yglVar4.p0(rkkVar2);
            if (zkkVar != null) {
                ygl yglVar5 = this.c;
                if (yglVar5 != null) {
                    yglVar5.N0(rkkVar2);
                }
                rn3 rn3VarD2 = d();
                rkk rkkVar3 = xgl.a;
                e(rkkVar3, new o71((Throwable) rn3VarD2.p0(rkkVar3), zkkVar, ymk.a(zkkVar.q)));
            }
        }
        wkk wkkVar = this.e;
        if (wkkVar != null) {
            int iA = vkk.a(wkkVar, pkkVarA, this.c);
            if (z && iA > 0 && (yglVar = this.c) != null) {
                yglVar.M0(xgl.e, Integer.valueOf(iA));
            }
            z &= iA >= 0;
        }
        if (z) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            this.g = objArrCopyOf;
            for (Object obj : objArrCopyOf) {
            }
            if (str != i) {
                wmk wmkVar = wmk.b;
                this.f = new zlk(str);
            }
            ((amk) wlk.a).getClass();
            qmk qmkVarB = fmk.b.b();
            if (!qmkVarB.a.isEmpty()) {
                rn3 rn3VarD3 = d();
                rkk rkkVar4 = xgl.h;
                qmk qmkVar = (qmk) rn3VarD3.p0(rkkVar4);
                if (qmkVar != null) {
                    pmk pmkVar = qmkVar.a;
                    if (!pmkVar.isEmpty()) {
                        pmk pmkVar2 = qmkVarB.a;
                        if (!pmkVar2.isEmpty()) {
                            qmkVar = new qmk(new pmk(pmkVar2, pmkVar));
                        }
                        qmkVarB = qmkVar;
                    }
                }
                e(rkkVar4, qmkVarB);
            }
            znk znkVar = (znk) this.h.t;
            try {
                zmk zmkVar = (zmk) zmk.t.get();
                int i4 = zmkVar.q + 1;
                zmkVar.q = i4;
                if (i4 == 0) {
                    throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
                }
                try {
                    if (i4 <= 100) {
                        znkVar.G(this);
                    } else {
                        vgl.w("unbounded recursion in log statement", this);
                    }
                    zmkVar.close();
                } catch (Throwable th) {
                    try {
                        zmkVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (RuntimeException e) {
                try {
                    znkVar.I(e, this);
                } catch (RuntimeException e2) {
                    String name = e2.getClass().getName();
                    String message = e2.getMessage();
                    StringBuilder sb = new StringBuilder(name.length() + 2 + String.valueOf(message).length());
                    sb.append(name);
                    sb.append(": ");
                    sb.append(message);
                    vgl.w(sb.toString(), this);
                    try {
                        e2.printStackTrace(System.err);
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
    }

    @Override // defpackage.qkk
    public final qkk c(Exception exc) {
        rkk rkkVar = xgl.a;
        jn4.j0("metadata key", rkkVar);
        if (exc != null) {
            e(rkkVar, exc);
        }
        return this;
    }

    public final rn3 d() {
        ygl yglVar = this.c;
        return yglVar != null ? yglVar : jlk.b;
    }

    public final void e(rkk rkkVar, Object obj) {
        ygl yglVar = this.c;
        if (yglVar == null) {
            yglVar = new ygl();
            this.c = yglVar;
        }
        yglVar.M0(rkkVar, obj);
    }
}
