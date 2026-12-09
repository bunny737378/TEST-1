package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class su5 extends l13 {
    public long a;
    public final boolean b;
    public final boolean c;
    public HashSet d;
    public final z3a e;
    public final f4b f;
    public final /* synthetic */ uu5 g;

    public su5(uu5 uu5Var, long j, boolean z, boolean z2, hi2 hi2Var) {
        this.g = uu5Var;
        this.a = j;
        this.b = z;
        this.c = z2;
        z3a z3aVar = eod.a;
        this.e = new z3a();
        this.f = new f4b(scb.v, xe8.W);
    }

    @Override // defpackage.l13
    public final void a(r13 r13Var, ut5 ut5Var) {
        this.g.b.a(r13Var, ut5Var);
    }

    @Override // defpackage.l13
    public final z3a b(r13 r13Var, nre nreVar, ut5 ut5Var) {
        return this.g.b.b(r13Var, nreVar, ut5Var);
    }

    @Override // defpackage.l13
    public final void c(ut9 ut9Var) {
        this.g.b.c(ut9Var);
    }

    @Override // defpackage.l13
    public final void d() {
        this.g.A--;
    }

    @Override // defpackage.l13
    public final boolean e() {
        return this.g.b.e();
    }

    @Override // defpackage.l13
    public final boolean f() {
        return this.b;
    }

    @Override // defpackage.l13
    public final boolean g() {
        return this.c;
    }

    @Override // defpackage.l13
    public final long h() {
        return this.a;
    }

    @Override // defpackage.l13
    public final k13 i() {
        return this.g.h;
    }

    @Override // defpackage.l13
    public final scb j() {
        return (scb) this.f.getValue();
    }

    @Override // defpackage.l13
    public final yb3 k() {
        return this.g.b.k();
    }

    @Override // defpackage.l13
    public final boolean l() {
        return this.g.b.l();
    }

    @Override // defpackage.l13
    public final void m(ut9 ut9Var) {
        this.g.b.m(ut9Var);
    }

    @Override // defpackage.l13
    public final void n(r13 r13Var) {
        uu5 uu5Var = this.g;
        l13 l13Var = uu5Var.b;
        l13Var.n(uu5Var.h);
        l13Var.n(r13Var);
    }

    @Override // defpackage.l13
    public final void o(ut9 ut9Var, tt9 tt9Var, dd0 dd0Var) {
        this.g.b.o(ut9Var, tt9Var, dd0Var);
    }

    @Override // defpackage.l13
    public final tt9 p(ut9 ut9Var) {
        return this.g.b.p(ut9Var);
    }

    @Override // defpackage.l13
    public final z3a q(r13 r13Var, nre nreVar, z3a z3aVar) {
        return this.g.b.q(r13Var, nreVar, z3aVar);
    }

    @Override // defpackage.l13
    public final void r(Set set) {
        HashSet hashSet = this.d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // defpackage.l13
    public final void s(uu5 uu5Var) {
        this.e.a(uu5Var);
    }

    @Override // defpackage.l13
    public final void t(f0d f0dVar) {
        this.g.b.t(f0dVar);
    }

    @Override // defpackage.l13
    public final void u(r13 r13Var) {
        this.g.b.u(r13Var);
    }

    @Override // defpackage.l13
    public final hy1 v(qs7 qs7Var) {
        return this.g.b.v(qs7Var);
    }

    @Override // defpackage.l13
    public final void w() {
        this.g.A++;
    }

    @Override // defpackage.l13
    public final void x(uu5 uu5Var) {
        HashSet<Set> hashSet = this.d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                uu5Var.getClass();
                set.remove(uu5Var.A());
            }
        }
        if (uu5Var != null) {
            this.e.l(uu5Var);
        }
    }

    @Override // defpackage.l13
    public final void y(r13 r13Var) {
        this.g.b.y(r13Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void z() {
        z3a z3aVar = this.e;
        if (z3aVar.h()) {
            HashSet hashSet = this.d;
            if (hashSet != null) {
                Object[] objArr = z3aVar.b;
                long[] jArr = z3aVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    uu5 uu5Var = (uu5) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(uu5Var.A());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            z3aVar.b();
        }
    }
}
