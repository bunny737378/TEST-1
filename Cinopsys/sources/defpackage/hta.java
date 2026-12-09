package defpackage;

import android.os.Trace;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class hta {
    public Object a;
    public Object b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;
    public final Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public hta() {
        h4a h4aVar = new h4a(0, new x2d[16]);
        this.c = h4aVar;
        z3a z3aVar = eod.a;
        this.d = new z3a();
        this.e = h4aVar;
        this.f = new h4a(0, new Object[16]);
        this.g = new h4a(0, new et5[16]);
    }

    public static final boolean g(x2d x2dVar, h4a h4aVar) {
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            w2d w2dVarA = ((x2d) objArr[i2]).a();
            if (w2dVarA instanceof s7b) {
                h4a h4aVarB = ((s7b) w2dVarA).b();
                if (h4aVarB.l(x2dVar) || g(x2dVar, h4aVarB)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a() {
        this.a = null;
        this.b = null;
        h4a h4aVar = (h4a) this.c;
        h4aVar.i();
        ((z3a) this.d).b();
        this.e = h4aVar;
        ((h4a) this.f).i();
        ((h4a) this.g).i();
        this.h = null;
        this.i = null;
        this.j = null;
    }

    public final void b(g03 g03Var) {
        ((h4a) this.f).b(g03Var);
    }

    public final void c() {
        Set set = (Set) this.a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                w2d w2dVar = (w2d) it.next();
                it.remove();
                w2dVar.a();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00ac */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.c
            h4a r0 = (defpackage.h4a) r0
            java.lang.Object r1 = r8.f
            h4a r1 = (defpackage.h4a) r1
            java.lang.Object r2 = r8.a
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto Lb1
            r3 = 0
            r8.k = r3
            int r3 = r1.u
            r4 = 8
            if (r3 == 0) goto L71
            java.lang.String r3 = "Compose:onForgotten"
            android.os.Trace.beginSection(r3)
            java.lang.Object r3 = r8.h     // Catch: java.lang.Throwable -> L6c
            z3a r3 = (defpackage.z3a) r3     // Catch: java.lang.Throwable -> L6c
            int r5 = r1.u     // Catch: java.lang.Throwable -> L6c
            int r5 = r5 + (-1)
        L24:
            r6 = -1
            if (r6 >= r5) goto L68
            java.lang.Object[] r6 = r1.q     // Catch: java.lang.Throwable -> L6c
            r6 = r6[r5]     // Catch: java.lang.Throwable -> L6c
            boolean r7 = r6 instanceof defpackage.x2d     // Catch: java.lang.Throwable -> L58
            if (r7 == 0) goto L3c
            r7 = r6
            x2d r7 = (defpackage.x2d) r7     // Catch: java.lang.Throwable -> L58
            w2d r7 = r7.a()     // Catch: java.lang.Throwable -> L58
            r2.remove(r7)     // Catch: java.lang.Throwable -> L58
            r7.d()     // Catch: java.lang.Throwable -> L58
        L3c:
            boolean r7 = r6 instanceof defpackage.g03     // Catch: java.lang.Throwable -> L58
            if (r7 == 0) goto L55
            if (r3 == 0) goto L4f
            boolean r7 = r3.c(r6)     // Catch: java.lang.Throwable -> L58
            if (r7 == 0) goto L4f
            r7 = r6
            g03 r7 = (defpackage.g03) r7     // Catch: java.lang.Throwable -> L58
            r7.b()     // Catch: java.lang.Throwable -> L58
            goto L55
        L4f:
            r7 = r6
            g03 r7 = (defpackage.g03) r7     // Catch: java.lang.Throwable -> L58
            r7.c()     // Catch: java.lang.Throwable -> L58
        L55:
            int r5 = r5 + (-1)
            goto L24
        L58:
            r0 = move-exception
            java.lang.Object r8 = r8.b     // Catch: java.lang.Throwable -> L6c
            o13 r8 = (defpackage.o13) r8     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L67
            m12 r1 = new m12     // Catch: java.lang.Throwable -> L6c
            r1.<init>(r8, r6, r4)     // Catch: java.lang.Throwable -> L6c
            defpackage.yy1.L0(r0, r1)     // Catch: java.lang.Throwable -> L6c
        L67:
            throw r0     // Catch: java.lang.Throwable -> L6c
        L68:
            android.os.Trace.endSection()
            goto L71
        L6c:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
        L71:
            int r1 = r0.u
            if (r1 == 0) goto Lb1
            java.lang.String r1 = "Compose:onRemembered"
            android.os.Trace.beginSection(r1)
            java.lang.Object r1 = r8.a     // Catch: java.lang.Throwable -> Lac
            java.util.Set r1 = (java.util.Set) r1     // Catch: java.lang.Throwable -> Lac
            if (r1 == 0) goto La8
            java.lang.Object[] r2 = r0.q     // Catch: java.lang.Throwable -> Lac
            int r0 = r0.u     // Catch: java.lang.Throwable -> Lac
            r3 = 0
        L85:
            if (r3 >= r0) goto La8
            r5 = r2[r3]     // Catch: java.lang.Throwable -> Lac
            x2d r5 = (defpackage.x2d) r5     // Catch: java.lang.Throwable -> Lac
            w2d r6 = r5.a()     // Catch: java.lang.Throwable -> Lac
            r1.remove(r6)     // Catch: java.lang.Throwable -> Lac
            r6.e()     // Catch: java.lang.Throwable -> L98
            int r3 = r3 + 1
            goto L85
        L98:
            r0 = move-exception
            java.lang.Object r8 = r8.b     // Catch: java.lang.Throwable -> Lac
            o13 r8 = (defpackage.o13) r8     // Catch: java.lang.Throwable -> Lac
            if (r8 == 0) goto La7
            m12 r1 = new m12     // Catch: java.lang.Throwable -> Lac
            r1.<init>(r8, r5, r4)     // Catch: java.lang.Throwable -> Lac
            defpackage.yy1.L0(r0, r1)     // Catch: java.lang.Throwable -> Lac
        La7:
            throw r0     // Catch: java.lang.Throwable -> Lac
        La8:
            android.os.Trace.endSection()
            return
        Lac:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hta.d():void");
    }

    public final void e() {
        h4a h4aVar = (h4a) this.g;
        if (h4aVar.u != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = h4aVar.q;
                int i = h4aVar.u;
                for (int i2 = 0; i2 < i; i2++) {
                    ((et5) objArr[i2]).b();
                }
                h4aVar.i();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void f(x2d x2dVar) {
        h4a h4aVar = (h4a) this.c;
        if (!((z3a) this.d).c(x2dVar)) {
            z3a z3aVar = (z3a) this.k;
            if (z3aVar == null || !z3aVar.c(x2dVar)) {
                ((h4a) this.f).b(x2dVar);
                return;
            }
            return;
        }
        ((z3a) this.d).l(x2dVar);
        if (!((h4a) this.e).l(x2dVar) && !h4aVar.l(x2dVar)) {
            g(x2dVar, h4aVar);
        }
        Set set = (Set) this.a;
        if (set != null) {
            set.add(x2dVar.a());
        }
    }

    public final void h(Set set, o13 o13Var) {
        a();
        this.a = set;
        this.b = o13Var;
    }

    public final void i(g03 g03Var) {
        z3a z3aVar = (z3a) this.h;
        if (z3aVar == null) {
            z3a z3aVar2 = eod.a;
            z3aVar = new z3a();
            this.h = z3aVar;
        }
        z3aVar.k(g03Var);
        ((h4a) this.f).b(g03Var);
    }

    public final void j(x2d x2dVar) {
        ((h4a) this.e).b(x2dVar);
        ((z3a) this.d).a(x2dVar);
    }

    public hta(n37 n37Var, ne4 ne4Var, hj8 hj8Var, ne4 ne4Var2, ne4 ne4Var3, ne4 ne4Var4, ne4 ne4Var5, ne4 ne4Var6, ne4 ne4Var7, ne4 ne4Var8, ne4 ne4Var9) {
        this.a = n37Var;
        this.b = ne4Var;
        this.k = hj8Var;
        this.c = ne4Var2;
        this.d = ne4Var3;
        this.e = ne4Var4;
        this.f = ne4Var5;
        this.g = ne4Var6;
        this.h = ne4Var7;
        this.i = ne4Var8;
        this.j = ne4Var9;
    }

    public hta(n37 n37Var, ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3, a87 a87Var, wm5 wm5Var, ne4 ne4Var4, ne4 ne4Var5, ne4 ne4Var6, ne4 ne4Var7, ne4 ne4Var8) {
        this.a = n37Var;
        this.b = ne4Var;
        this.c = ne4Var2;
        this.d = ne4Var3;
        this.j = a87Var;
        this.k = wm5Var;
        this.e = ne4Var4;
        this.f = ne4Var5;
        this.g = ne4Var6;
        this.h = ne4Var7;
        this.i = ne4Var8;
    }
}
