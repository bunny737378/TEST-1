package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bqb implements xm7 {
    public final int a;
    public final ai2 b;
    public final gt5 c;
    public final g63 d;
    public vdg e;
    public udg f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Object j;
    public boolean k;
    public aqb l;
    public boolean m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public final /* synthetic */ bc4 r;

    public bqb(bc4 bc4Var, int i, ai2 ai2Var, gt5 gt5Var) {
        this.r = bc4Var;
        this.a = i;
        this.b = ai2Var;
        this.c = gt5Var;
        this.p = yr9.a();
    }

    @Override // defpackage.xm7
    public final void a() {
        this.m = true;
    }

    public final void b() {
        udg udgVar = this.f;
        if (udgVar != null) {
            udgVar.cancel();
        }
        this.f = null;
        vdg vdgVar = this.e;
        if (vdgVar != null) {
            vdgVar.a();
        }
        this.e = null;
        this.l = null;
    }

    public final boolean c(yw ywVar) {
        boolean zD;
        if (!this.r.a) {
            return false;
        }
        if (this.m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(ywVar);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zD = d(ywVar);
        }
        ry.w("compose:lazy:prefetch:execute:item", -1L);
        return zD;
    }

    @Override // defpackage.xm7
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01d1  */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final boolean d(yw ywVar) {
        g63 g63Var;
        ?? r12;
        List list;
        int i = this.a;
        long j = i;
        ry.w("compose:lazy:prefetch:execute:item", j);
        lm7 lm7Var = (lm7) ((km7) this.r.c).b.b();
        if (!this.h) {
            int iB = lm7Var.b();
            if (i >= 0 && i < iB) {
                Object objA = lm7Var.a(i);
                Object obj = this.j;
                if (obj != null && !objA.equals(obj)) {
                    b();
                    return false;
                }
                Object objC = lm7Var.c(i);
                ai2 ai2Var = this.b;
                fu0 fu0Var = (fu0) ai2Var.v;
                if (ai2Var.u != objC || fu0Var == null) {
                    y3a y3aVar = (y3a) ai2Var.t;
                    Object objG = y3aVar.g(objC);
                    Object obj2 = objG;
                    if (objG == null) {
                        fu0 fu0Var2 = new fu0();
                        fu0Var2.e = -1;
                        y3aVar.m(objC, fu0Var2);
                        obj2 = fu0Var2;
                    }
                    fu0Var = (fu0) obj2;
                    ai2Var.u = objC;
                    ai2Var.v = fu0Var;
                }
                f();
                long jA = ywVar.a();
                this.n = jA;
                this.p = yr9.a();
                this.o = 0L;
                ry.w("compose:lazy:prefetch:available_time_nanos", jA);
                if (!f()) {
                    if (h(this.n, fu0Var.a + fu0Var.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            g(objA, objC, fu0Var);
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (!f()) {
                        return true;
                    }
                }
                if (this.f != null) {
                    if (!h(this.n, fu0Var.c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        udg udgVar = this.f;
                        if (udgVar == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        this.e = udgVar.apply();
                        this.f = null;
                        this.i = true;
                        Trace.endSection();
                        i();
                        fu0Var.c = fu0.a(this.o, fu0Var.c);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (!this.k) {
                    if (this.n <= r13) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        vdg vdgVar = this.e;
                        if (vdgVar == null) {
                            throw cg5.c("Should precompose before resolving nested prefetch states");
                        }
                        o1d o1dVar = new o1d();
                        vdgVar.d(new os(o1dVar, (byte) 6));
                        List list2 = (List) o1dVar.q;
                        this.l = list2 != null ? new aqb(this, list2) : null;
                        this.k = true;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                aqb aqbVar = this.l;
                if (aqbVar != null) {
                    int i2 = fu0Var.e;
                    boolean z = this.m;
                    List[] listArr = aqbVar.b;
                    int i3 = aqbVar.c;
                    List list3 = aqbVar.a;
                    if (i3 < list3.size()) {
                        if (aqbVar.f.h) {
                            m17.c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list3.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ((ym7) list3.get(i4)).d = i2;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (aqbVar.c < list3.size()) {
                                try {
                                    if (listArr[aqbVar.c] == null) {
                                        if (ywVar.a() <= r13) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i5 = aqbVar.c;
                                        ym7 ym7Var = (ym7) list3.get(i5);
                                        gt5 gt5Var = ym7Var.a;
                                        if (gt5Var == null) {
                                            list = mp4.q;
                                        } else {
                                            wm7 wm7Var = new wm7(ym7Var, ym7Var.d);
                                            gt5Var.j(wm7Var);
                                            ArrayList arrayList = wm7Var.b;
                                            ym7Var.f = arrayList.size();
                                            list = arrayList;
                                        }
                                        listArr[i5] = list;
                                    }
                                    List list4 = listArr[aqbVar.c];
                                    list4.getClass();
                                    while (aqbVar.d < list4.size()) {
                                        bqb bqbVar = (bqb) list4.get(aqbVar.d);
                                        if (z) {
                                            bqb bqbVar2 = bqbVar != null ? bqbVar : null;
                                            if (bqbVar2 != null) {
                                                r12 = 1;
                                                bqbVar2.m = true;
                                            } else {
                                                r12 = 1;
                                            }
                                        } else {
                                            r12 = 1;
                                        }
                                        aqbVar.e = r12;
                                        if (bqbVar.c(ywVar)) {
                                            Trace.endSection();
                                            return r12;
                                        }
                                        aqbVar.d += r12;
                                    }
                                    aqbVar.d = 0;
                                    aqbVar.c++;
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                            Trace.endSection();
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
                aqb aqbVar2 = this.l;
                if (aqbVar2 != null && aqbVar2.e) {
                    i();
                    ry.w("compose:lazy:prefetch:execute:item", j);
                    aqb aqbVar3 = this.l;
                    if (aqbVar3 != null) {
                        aqbVar3.e = false;
                    }
                }
                if (!this.g && (g63Var = this.d) != null) {
                    if (!h(this.n, fu0Var.d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j2 = g63Var.a;
                        if (this.h) {
                            m17.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.g) {
                            m17.a("Request was already measured!");
                        }
                        this.g = true;
                        vdg vdgVar2 = this.e;
                        if (vdgVar2 == null) {
                            throw cg5.c("performComposition() must be called before performMeasure()");
                        }
                        int iC = vdgVar2.c();
                        for (int i6 = 0; i6 < iC; i6++) {
                            vdgVar2.e(i6, j2);
                        }
                        Trace.endSection();
                        i();
                        fu0Var.d = fu0.a(this.o, fu0Var.d);
                        gt5 gt5Var2 = this.c;
                        if (gt5Var2 != null) {
                            gt5Var2.j(this);
                        }
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                }
                aqb aqbVar4 = this.l;
                if (this.g && this.k && aqbVar4 != null) {
                    List list5 = aqbVar4.a;
                    int size2 = list5.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i7 = 0; i7 < size2; i7++) {
                        iMin = Math.min(iMin, ((ym7) list5.get(i7)).e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i8 = fu0Var.e;
                    fu0Var.e = i8 == -1 ? iMin : ((i8 * 3) + iMin) / 4;
                    int size3 = list5.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size3; i9++) {
                        iMin2 = Math.min(iMin2, ((ym7) list5.get(i9)).f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        fu0Var.d = 0L;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final long e(int i) {
        vdg vdgVar = this.e;
        if (vdgVar != null) {
            return vdgVar.b(i);
        }
        return 0L;
    }

    public final boolean f() {
        udg udgVar;
        return this.i || ((udgVar = this.f) != null && udgVar.a0());
    }

    public final void g(Object obj, Object obj2, fu0 fu0Var) {
        udg oj8Var;
        udg udgVar = this.f;
        if (udgVar == null) {
            bc4 bc4Var = this.r;
            ut5 ut5VarA = ((km7) bc4Var.c).a(this.a, obj, obj2);
            pi7 pi7VarA = ((wdg) bc4Var.b).a();
            byte b = 16;
            if (pi7VarA.q.J()) {
                pi7VarA.l(obj, ut5VarA, true);
                oj8Var = new oj8(pi7VarA, obj, b);
            } else {
                oj8Var = new j27(pi7VarA, obj, b);
            }
            udgVar = oj8Var;
            this.f = udgVar;
            this.j = obj;
        }
        this.q = false;
        while (!udgVar.a0() && !this.q) {
            udgVar.M(new x23(this, fu0Var));
        }
        i();
        boolean z = this.q;
        long j = this.o;
        if (z) {
            fu0Var.b = fu0.a(j, fu0Var.b);
        } else {
            fu0Var.a = fu0.a(j, fu0Var.a);
        }
    }

    public final boolean h(long j, long j2) {
        if (this.m) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void i() {
        long jA = yr9.a();
        long jE = uk4.e(tah.b(jA, this.p));
        this.o = jE;
        long j = this.n - jE;
        this.n = j;
        this.p = jA;
        ry.w("compose:lazy:prefetch:available_time_nanos", j);
    }

    public final String toString() {
        boolean zF = f();
        boolean z = this.g;
        boolean z2 = this.h;
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append(this.d);
        sb.append(", isComposed = ");
        ee6.t(sb, zF, ", isMeasured = ", z, ", isCanceled = ");
        return lra.r(sb, z2, " }");
    }

    public bqb(bc4 bc4Var, int i, long j, ai2 ai2Var, gt5 gt5Var) {
        this(bc4Var, i, ai2Var, gt5Var);
        this.d = new g63(j);
    }
}
