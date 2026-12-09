package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Trace;
import android.renderscript.RenderScript;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public final class y5d implements rk1 {
    public static boolean t = !e77.i(Build.FINGERPRINT, "robolectric");
    public final sk1 a;
    public final f56 b;
    public final Context c;
    public final Object d;
    public RenderScript e;
    public volatile a6d f;
    public final oy1 g;
    public final t6 h;
    public p4g i;
    public boolean j;
    public v5d k;
    public ynd l;
    public final ok1 m;
    public volatile int n;
    public j56 o;
    public final x85 p;
    public final x85 q;
    public final x85 r;
    public final nca s;

    public y5d(sk1 sk1Var, f56 f56Var, Context context) {
        RenderScript renderScriptCreate;
        f56Var.getClass();
        context.getClass();
        this.a = sk1Var;
        this.b = f56Var;
        this.c = context;
        this.d = new Object();
        synchronized (rpe.a) {
            renderScriptCreate = rpe.b;
            if (renderScriptCreate == null) {
                renderScriptCreate = RenderScript.create(context.getApplicationContext());
                rpe.b = renderScriptCreate;
            }
            rpe.c++;
        }
        renderScriptCreate.getClass();
        this.e = renderScriptCreate;
        this.g = new oy1();
        this.h = new t6((Object) this, (byte) 29);
        this.m = new ok1();
        this.p = new x85();
        this.q = new x85();
        this.r = new x85();
        this.s = new nca();
    }

    public static final void a(ph4 ph4Var, List list, long j, long j2, y5d y5dVar, j56 j56Var, float f, long j3, p86 p86Var, int i) throws Throwable {
        sk1 sk1Var = y5dVar.a;
        byte b = 1;
        if (i != 0) {
            int i2 = i - 1;
            a(ph4Var, list, j, j2, y5dVar, j56Var, f, j3, p86Var, i2);
            b86 b86Var = (b86) list.get(i2);
            long j4 = j ^ (-9223372034707292160L);
            if (((((j4 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || rma.c(j4, 0L)) {
                dbg.O(ph4Var, b86Var, p86Var, j, j3, null, null, null, 112);
                return;
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
            ((p26) ph4Var.E0().t).E(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                dbg.O(ph4Var, b86Var, p86Var, j, j3, null, null, null, 112);
                return;
            } finally {
                ((p26) ph4Var.E0().t).E(-fIntBitsToFloat, -fIntBitsToFloat2);
            }
        }
        long j5 = j ^ (-9223372034707292160L);
        Context context = y5dVar.c;
        nca ncaVar = y5dVar.s;
        rn3.y(ph4Var, j5, j2, sk1Var.k(), new p5d(j56Var, b));
        float f2 = sk1Var.l.c;
        if (f2 <= 0.0f) {
            return;
        }
        if (((((j5 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || rma.c(j5, 0L)) {
            je0 je0Var = g3b.a;
            xv xvVarC = (xv) (je0Var.isEmpty() ? null : je0Var.removeLast());
            if (xvVarC == null) {
                xvVarC = d26.c();
            }
            try {
                xvVarC.a.setAntiAlias(true);
                xvVarC.d(zsk.t(f2, 0.0f, 1.0f));
                xvVarC.j(ncaVar.a(context, f));
                xvVarC.e(9);
                my1 my1VarH = ph4Var.E0().H();
                b1d b1dVarG = qgl.g(0L, j3);
                xv xvVar = xvVarC;
                try {
                    my1VarH.m(b1dVarG.a, b1dVarG.b, b1dVarG.c, b1dVarG.d, xvVar);
                    wj7.e0(xvVar);
                    if (je0Var.u < 3) {
                        je0Var.addLast(xvVar);
                    }
                } catch (Throwable th) {
                    th = th;
                    xvVarC = xvVar;
                    wj7.e0(xvVarC);
                    if (je0Var.u < 3) {
                        je0Var.addLast(xvVarC);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j5 >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j5 & 4294967295L));
            ((p26) ph4Var.E0().t).E(fIntBitsToFloat3, fIntBitsToFloat4);
            try {
                je0 je0Var2 = g3b.a;
                xv xvVarC2 = (xv) (je0Var2.isEmpty() ? null : je0Var2.removeLast());
                if (xvVarC2 == null) {
                    xvVarC2 = d26.c();
                }
                try {
                    xvVarC2.a.setAntiAlias(true);
                    xvVarC2.d(zsk.t(f2, 0.0f, 1.0f));
                    xvVarC2.j(ncaVar.a(context, f));
                    xvVarC2.e(9);
                    my1 my1VarH2 = ph4Var.E0().H();
                    b1d b1dVarG2 = qgl.g(0L, j3);
                    xv xvVar2 = xvVarC2;
                    try {
                        my1VarH2.m(b1dVarG2.a, b1dVarG2.b, b1dVarG2.c, b1dVarG2.d, xvVar2);
                        wj7.e0(xvVar2);
                        if (je0Var2.u < 3) {
                            je0Var2.addLast(xvVar2);
                        }
                        ((p26) ph4Var.E0().t).E(-fIntBitsToFloat3, -fIntBitsToFloat4);
                    } catch (Throwable th3) {
                        th = th3;
                        xvVarC2 = xvVar2;
                        wj7.e0(xvVarC2);
                        if (je0Var2.u < 3) {
                            je0Var2.addLast(xvVarC2);
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                ((p26) ph4Var.E0().t).E(-fIntBitsToFloat3, -fIntBitsToFloat4);
                throw th5;
            }
        }
    }

    @Override // defpackage.rk1
    public final void b() {
        m();
        k();
    }

    @Override // defpackage.rk1
    public final void c() {
        m();
    }

    @Override // defpackage.rk1
    public final void d() {
        p4g p4gVar = this.i;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.i = null;
        ok1 ok1Var = this.m;
        ok1Var.a++;
        ok1Var.b = false;
        ok1Var.c = false;
        this.k = null;
        this.l = null;
        j56 j56Var = this.o;
        if (j56Var != null) {
            this.b.a(j56Var);
        }
        this.o = null;
        l();
    }

    @Override // defpackage.rk1
    public final void f(p86 p86Var, final p86 p86Var2) {
        int i;
        sk1 sk1Var;
        float f;
        f56 f56Var;
        int i2;
        p4g p4gVar;
        j56 j56Var;
        sk1 sk1Var2 = this.a;
        if (sk1Var2.l.f != 0.0f) {
            c96 c96Var = p86Var2.t;
            w04 w04VarE = p86Var2.e();
            final long j = c96Var.v0;
            float fR = sk1Var2.r();
            l1d l1dVar = new l1d();
            float f2 = sk1Var2.l.b;
            float fY0 = w04VarE.y0(Float.isNaN(f2) ? 0.0f : f2) * fR;
            l1dVar.q = fY0;
            if (fY0 > 25.0f) {
                fR *= 25.0f / fY0;
                l1dVar.q = 25.0f;
            }
            float f3 = fR;
            long jU = rn3.U(f3, c96Var.u0);
            boolean zF1 = c96Var.F1();
            v5d v5dVar = new v5d(p86Var2.d(), f3, c96Var.u0, j, l1dVar.q, sk1Var2.l.d);
            x85 x85Var = this.p;
            f56 f56Var2 = this.b;
            ok1 ok1Var = this.m;
            if (!zF1 || (((p4gVar = this.i) != null && p4gVar.c()) || !((j56Var = this.o) == null || j56Var.s || a57.b(j56Var.u, 0L) || !e77.i(this.k, v5dVar)))) {
                p86Var = p86Var;
                i = 0;
                sk1Var = sk1Var2;
                f = f3;
                f56Var = f56Var2;
                i2 = 1;
                if (zF1) {
                    this.j = true;
                } else if (!g()) {
                    if (ok1Var.c) {
                        this.j = true;
                    }
                    x85Var.c();
                    return;
                }
            } else {
                this.j = false;
                long j2 = c96Var.u0;
                sk1Var = sk1Var2;
                long j3 = sk1Var2.l.d;
                x85 x85Var2 = this.q;
                i = 0;
                f56Var = f56Var2;
                j56 j56VarW = rn3.w(p86Var, p86Var2, j3, f3, j2, x85Var2.a(f56Var2, 0L), 32);
                f = f3;
                if (j56VarW != null) {
                    j56VarW.i(sk1Var.k());
                    j56 j56Var2 = this.o;
                    if (j56Var2 == null || j56Var2.s) {
                        this.o = f56Var.b();
                    }
                    ok1Var.c = true;
                    int i3 = ok1Var.a;
                    hc3 hc3VarH1 = c96Var.h1();
                    ay3 ay3Var = xc4.a;
                    this.i = i53.A(hc3VarH1, ji8.a.x, null, new w5d(this, j56VarW, l1dVar, p86Var2, w04VarE, i3, v5dVar, jU, null), 2);
                } else {
                    x85Var2.c();
                    this.r.c();
                }
                i2 = 1;
            }
            ynd yndVar = this.l;
            if (yndVar != null) {
                final long j4 = yndVar.a;
                final j56 j56Var3 = this.o;
                j56 j56VarA = x85Var.a(f56Var, 0L);
                sk1 sk1Var3 = sk1Var;
                j56VarA.g(sk1Var3.l.f);
                j56VarA.i(sk1Var3.k());
                final xo1 xo1VarQ = sk1Var3.q();
                final fv7 fv7Var = sk1Var3.l.g;
                if (xo1VarQ == null && fv7Var == null) {
                    i2 = i;
                }
                j56VarA.j(i2);
                final float f4 = f;
                p86Var.q.A(d26.O(p86Var.i()), new gt5() { // from class: u5d
                    @Override // defpackage.gt5
                    public final Object j(Object obj) throws Throwable {
                        ph4 ph4Var = (ph4) obj;
                        ph4Var.getClass();
                        long jI = ph4Var.i();
                        long j5 = j;
                        float fMax = Math.max(Float.intBitsToFloat((int) (j5 >> 32)), 0.0f) * 2.0f;
                        float fMax2 = Math.max(Float.intBitsToFloat((int) (j5 & 4294967295L)), 0.0f) * 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32)) + fMax;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & 4294967295L)) + fMax2;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                        y5d y5dVar = this;
                        List list = y5dVar.a.l.e;
                        y5d.a(ph4Var, list, j5, j4, y5dVar, j56Var3, f4, jFloatToRawIntBits, p86Var2, list.size());
                        xo1 xo1Var = xo1VarQ;
                        if (xo1Var != null) {
                            ph4.U0(ph4Var, xo1Var, 0L, ph4Var.i(), 0.0f, null, 6, 58);
                        }
                        fv7 fv7Var2 = fv7Var;
                        if (fv7Var2 != null) {
                            ph4.U0(ph4Var, fv7Var2, 0L, ph4Var.i(), 0.0f, null, 6, 58);
                        }
                        return woi.a;
                    }
                }, j56VarA);
                qt.t(p86Var, j56VarA);
            }
        }
    }

    @Override // defpackage.rk1
    public final boolean g() {
        j56 j56Var;
        return (!this.m.b || (j56Var = this.o) == null || j56Var.s || a57.b(j56Var.u, 0L)) ? false : true;
    }

    @Override // defpackage.rk1
    public final void h(w86 w86Var, gji gjiVar) {
        w86Var.getClass();
        if (gjiVar.q >= 40) {
            p4g p4gVar = this.i;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            l();
            k();
            try {
                n();
            } catch (Throwable unused) {
            }
            this.n++;
            m();
            this.j = true;
            w86Var.b();
        }
    }

    @Override // defpackage.rk1
    public final boolean i() {
        return g() || this.m.c;
    }

    public final boolean j(int i, int i2) {
        return this.n == i && this.m.a == i2;
    }

    public final void k() {
        synchronized (this.d) {
            if (this.e != null) {
                this.e = null;
                synchronized (rpe.a) {
                    int i = rpe.c;
                    if (i <= 0) {
                        throw new IllegalStateException("No RenderScript reference to release");
                    }
                    int i2 = i - 1;
                    rpe.c = i2;
                    if (i2 == 0) {
                        RenderScript renderScript = rpe.b;
                        rpe.b = null;
                        if (renderScript != null) {
                            try {
                                renderScript.destroy();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
        }
    }

    public final void l() {
        a6d a6dVar = this.f;
        if (a6dVar != null) {
            ReentrantLock reentrantLock = a6dVar.b;
            reentrantLock.lock();
            try {
                a6dVar.h = true;
                a6dVar.c.destroy();
                a6dVar.d.destroy();
                a6dVar.e.destroy();
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        this.f = null;
    }

    public final void m() {
        d();
        this.q.c();
        this.r.c();
        this.p.c();
        nca ncaVar = this.s;
        ncaVar.t = null;
        ncaVar.u = null;
    }

    public final RenderScript n() {
        RenderScript renderScriptCreate;
        synchronized (this.d) {
            renderScriptCreate = this.e;
            if (renderScriptCreate == null) {
                Context context = this.c;
                context.getClass();
                synchronized (rpe.a) {
                    RenderScript renderScript = rpe.b;
                    if (renderScript == null) {
                        renderScriptCreate = RenderScript.create(context.getApplicationContext());
                        rpe.b = renderScriptCreate;
                    } else {
                        renderScriptCreate = renderScript;
                    }
                    rpe.c++;
                }
                renderScriptCreate.getClass();
                this.e = renderScriptCreate;
            }
        }
        return renderScriptCreate;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01ba A[Catch: all -> 0x01fb, TryCatch #6 {all -> 0x01fb, blocks: (B:64:0x01b4, B:66:0x01ba, B:68:0x01c0, B:72:0x01f3, B:71:0x01ed), top: B:114:0x01b4, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c0 A[Catch: all -> 0x01fb, TryCatch #6 {all -> 0x01fb, blocks: (B:64:0x01b4, B:66:0x01ba, B:68:0x01c0, B:72:0x01f3, B:71:0x01ed), top: B:114:0x01b4, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ed A[Catch: all -> 0x01fb, TryCatch #6 {all -> 0x01fb, blocks: (B:64:0x01b4, B:66:0x01ba, B:68:0x01c0, B:72:0x01f3, B:71:0x01ed), top: B:114:0x01b4, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v7, types: [j56, ja3] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    /* JADX WARN: Type inference failed for: r9v9, types: [int] */
    public final Object o(j56 j56Var, float f, p86 p86Var, w04 w04Var, int i, la3 la3Var) throws Throwable {
        x5d x5dVar;
        ?? r9;
        long j;
        int i2;
        j1d j1dVar;
        j56 j56VarA;
        int i3;
        boolean z;
        w04 w04Var2;
        String str;
        a6d a6dVar;
        String str2;
        float f2;
        p86 p86Var2;
        String str3;
        int i4;
        j56 j56Var2;
        w04 w04Var3;
        j1d j1dVar2;
        a6d a6dVar2;
        String str4;
        boolean z2;
        j1d j1dVar3;
        int i5;
        int i6;
        w04 w04Var4;
        ?? r14;
        ?? r10;
        j56 j56Var3;
        boolean z3;
        String str5;
        int i7;
        p86 p86Var3;
        w04 w04Var5;
        j1d j1dVar4;
        int i8;
        String str6;
        boolean z4;
        int i9;
        ?? r11;
        ?? r12;
        ?? r13;
        Bitmap bitmap;
        j56 j56Var4;
        ok1 ok1Var;
        boolean z5;
        if (la3Var instanceof x5d) {
            x5dVar = (x5d) la3Var;
            int i10 = x5dVar.H;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                x5dVar.H = i10 - Integer.MIN_VALUE;
            } else {
                x5dVar = new x5d(this, la3Var);
            }
        } else {
            x5dVar = new x5d(this, la3Var);
        }
        x5d x5dVar2 = x5dVar;
        Object obj = x5dVar2.F;
        jc3 jc3Var = jc3.q;
        int i11 = x5dVar2.H;
        char c = ' ';
        ?? r5 = 1;
        try {
            try {
                try {
                    if (i11 == 0) {
                        j = 4294967295L;
                        d26.N(obj);
                        i2 = this.n;
                        j1dVar = new j1d();
                        x85 x85Var = this.r;
                        long j2 = j56Var.u;
                        int i12 = (int) (j2 >> 32);
                        int i13 = ((i12 + 3) / 4) << 2;
                        int i14 = (int) (j2 & 4294967295L);
                        int i15 = ((i14 + 3) / 4) << 2;
                        if (i13 == i12 && i15 == i14) {
                            x85Var.c();
                            w04Var2 = w04Var;
                            j56VarA = j56Var;
                            i3 = 0;
                            z = false;
                        } else {
                            long j3 = ((long) i13) << 32;
                            long j4 = i15;
                            j56VarA = x85Var.a(this.b, j3 | j4);
                            i3 = 0;
                            z = false;
                            w04Var2 = w04Var;
                            j56VarA.f(w04Var2, (eh7) p86Var.a(x13.j), j3 | (j4 & 4294967295L), new em7(this.a.l.d, (Object) j56Var, (byte) 4));
                        }
                        str = "Haze-RenderScriptBlurEffect-updateSurface";
                        d26.h(i3 == true ? 1 : 0, "Haze-RenderScriptBlurEffect-updateSurface");
                        r12 = i3;
                        if (j(i2, i)) {
                            long j5 = j56VarA.u;
                            a6dVar = this.f;
                            if (a6dVar == null || !a57.b(a6dVar.a, j5)) {
                                l();
                                a6d a6dVar3 = new a6d(n(), j5);
                                this.f = a6dVar3;
                                a6dVar = a6dVar3;
                            }
                            if (j(i2, i)) {
                                str2 = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                                d26.h(i3 == true ? 1 : 0, "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface");
                                try {
                                    try {
                                        this.h.g(a6dVar, j56VarA, w04Var2);
                                        x5dVar2.v = p86Var;
                                        x5dVar2.w = w04Var2;
                                        x5dVar2.x = j1dVar;
                                        x5dVar2.y = j56VarA;
                                        x5dVar2.z = "Haze-RenderScriptBlurEffect-updateSurface";
                                        x5dVar2.A = a6dVar;
                                        x5dVar2.B = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                                        f2 = f;
                                        x5dVar2.C = f2;
                                        x5dVar2.D = i;
                                        x5dVar2.E = i2;
                                        x5dVar2.H = 1;
                                        Object objT = a6dVar.g.t(x5dVar2);
                                        if (objT != jc3Var) {
                                            objT = woi.a;
                                        }
                                        if (objT != jc3Var) {
                                            j1dVar3 = j1dVar;
                                            p86Var2 = p86Var;
                                            i5 = i;
                                            j56Var2 = j56VarA;
                                            i6 = i2;
                                            w04Var4 = w04Var2;
                                            i9 = i3;
                                            z4 = z;
                                            String str7 = str2;
                                            i4 = i5;
                                            str3 = str7;
                                            w04 w04Var6 = w04Var4;
                                            i2 = i6;
                                            w04Var3 = w04Var6;
                                            j1dVar2 = j1dVar3;
                                            a6dVar2 = a6dVar;
                                            str4 = str;
                                            z2 = true;
                                            r10 = i9;
                                            r14 = z4;
                                        }
                                    } catch (IllegalStateException unused) {
                                        f2 = f;
                                        l();
                                        p86Var2 = p86Var;
                                        str3 = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                                        i4 = i;
                                        j56Var2 = j56VarA;
                                        w04Var3 = w04Var2;
                                        j1dVar2 = j1dVar;
                                        a6dVar2 = a6dVar;
                                        str4 = "Haze-RenderScriptBlurEffect-updateSurface";
                                        z2 = i3 == true ? 1 : 0;
                                        r10 = i3;
                                        r14 = z;
                                    }
                                    return jc3Var;
                                } catch (Throwable th) {
                                    th = th;
                                    d26.t(i3, str2);
                                    throw th;
                                }
                            }
                            l();
                            r12 = i3;
                        }
                        d26.t(r12, str);
                        return Boolean.valueOf(j1dVar.q);
                    }
                    if (i11 != 1) {
                        if (i11 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i7 = x5dVar2.E;
                        i8 = x5dVar2.D;
                        str5 = x5dVar2.B;
                        a6dVar2 = x5dVar2.A;
                        str6 = x5dVar2.z;
                        j1d j1dVar5 = x5dVar2.x;
                        w04 w04Var7 = x5dVar2.w;
                        p86Var3 = x5dVar2.v;
                        try {
                            d26.N(obj);
                            j1dVar4 = j1dVar5;
                            w04Var5 = w04Var7;
                            c = ' ';
                            r13 = 0;
                            j = 4294967295L;
                            d26.t(r13 == true ? 1 : 0, str5);
                            Trace.beginSection("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer");
                            try {
                                if (j(i7, i8)) {
                                    bitmap = a6dVar2.f;
                                    j56Var4 = this.o;
                                    if (j56Var4 != null) {
                                        j56Var4.f(w04Var5, (eh7) p86Var3.a(x13.j), (((long) bitmap.getWidth()) << c) | (((long) bitmap.getHeight()) & j), new uw(bitmap, (byte) 9));
                                        ok1Var = this.m;
                                        if (ok1Var.a != i8) {
                                            z5 = r13 == true ? 1 : 0;
                                        } else {
                                            ok1Var.c = r13;
                                            ok1Var.b = true;
                                            z5 = true;
                                        }
                                        j1dVar4.q = z5;
                                    }
                                }
                                Trace.endSection();
                                j1dVar = j1dVar4;
                                str = str6;
                                r12 = r13;
                                d26.t(r12, str);
                                return Boolean.valueOf(j1dVar.q);
                            } catch (Throwable th2) {
                                Trace.endSection();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r11 = 0;
                            d26.t(r11, str5);
                            throw th;
                        }
                    }
                    int i16 = x5dVar2.E;
                    i5 = x5dVar2.D;
                    float f3 = x5dVar2.C;
                    str2 = x5dVar2.B;
                    a6d a6dVar4 = x5dVar2.A;
                    str = x5dVar2.z;
                    j56Var2 = x5dVar2.y;
                    j1dVar3 = x5dVar2.x;
                    j = 4294967295L;
                    w04Var4 = x5dVar2.w;
                    p86Var2 = x5dVar2.v;
                    try {
                        d26.N(obj);
                        i6 = i16;
                        f2 = f3;
                        a6dVar = a6dVar4;
                        c = ' ';
                        i9 = 0;
                        z4 = false;
                        String str8 = str2;
                        i4 = i5;
                        str3 = str8;
                        w04 w04Var8 = w04Var4;
                        i2 = i6;
                        w04Var3 = w04Var8;
                        j1dVar2 = j1dVar3;
                        a6dVar2 = a6dVar;
                        str4 = str;
                        z2 = true;
                        r10 = i9;
                        r14 = z4;
                    } catch (Throwable th4) {
                        th = th4;
                        i3 = 0;
                        d26.t(i3, str2);
                        throw th;
                    }
                    d26.t(r10 == true ? 1 : 0, str3);
                    if (!z2 || !j(i2, i4)) {
                        j1dVar = j1dVar2;
                    } else {
                        if (f2 > 0.0f) {
                            d26.h(r10 == true ? 1 : 0, "Haze-RenderScriptBlurEffect-updateSurface-applyBlur");
                            try {
                                ay3 ay3Var = xc4.a;
                                kbc kbcVar = new kbc(a6dVar2, f2, r14);
                                x5dVar2.v = p86Var2;
                                x5dVar2.w = w04Var3;
                                x5dVar2.x = j1dVar2;
                                x5dVar2.y = r14;
                                x5dVar2.z = str4;
                                x5dVar2.A = a6dVar2;
                                x5dVar2.B = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                x5dVar2.C = f2;
                                x5dVar2.D = i4;
                                x5dVar2.E = i2;
                                x5dVar2.H = 2;
                                if (i53.T(ay3Var, kbcVar, x5dVar2) != jc3Var) {
                                    i7 = i2;
                                    p86Var3 = p86Var2;
                                    w04Var5 = w04Var3;
                                    j1dVar4 = j1dVar2;
                                    str5 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                    i8 = i4;
                                    str6 = str4;
                                    r13 = r10;
                                    d26.t(r13 == true ? 1 : 0, str5);
                                    Trace.beginSection("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer");
                                    if (j(i7, i8)) {
                                        bitmap = a6dVar2.f;
                                        j56Var4 = this.o;
                                        if (j56Var4 != null) {
                                            j56Var4.f(w04Var5, (eh7) p86Var3.a(x13.j), (((long) bitmap.getWidth()) << c) | (((long) bitmap.getHeight()) & j), new uw(bitmap, (byte) 9));
                                            ok1Var = this.m;
                                            if (ok1Var.a != i8) {
                                                z5 = r13 == true ? 1 : 0;
                                            } else {
                                                ok1Var.c = r13;
                                                ok1Var.b = true;
                                                z5 = true;
                                            }
                                            j1dVar4.q = z5;
                                        }
                                    }
                                    Trace.endSection();
                                    j1dVar = j1dVar4;
                                    str = str6;
                                    r12 = r13;
                                    d26.t(r12, str);
                                    return Boolean.valueOf(j1dVar.q);
                                }
                                return jc3Var;
                            } catch (Throwable th5) {
                                th = th5;
                                str5 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                r11 = r10;
                                d26.t(r11, str5);
                                throw th;
                            }
                        }
                        if (!j(i2, i4) || (j56Var3 = this.o) == null) {
                            j1dVar = j1dVar2;
                        } else {
                            j1dVar = j1dVar2;
                            j56Var3.f(w04Var3, (eh7) p86Var2.a(x13.j), j56Var2.u, new uw(j56Var2, (byte) 10));
                            ok1 ok1Var2 = this.m;
                            if (ok1Var2.a != i4) {
                                z3 = r10 == true ? 1 : 0;
                            } else {
                                ok1Var2.c = r10;
                                ok1Var2.b = true;
                                z3 = true;
                            }
                            j1dVar.q = z3;
                        }
                    }
                    str = str4;
                    r12 = r10;
                    d26.t(r12, str);
                    return Boolean.valueOf(j1dVar.q);
                } catch (Throwable th6) {
                    th = th6;
                    r5 = str4;
                    r9 = r10;
                    d26.t(r9, r5);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            r5 = str6;
            r9 = r13;
        }
    }
}
