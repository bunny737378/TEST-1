package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mo2 extends i0 {
    public String c0;
    public et5 d0;
    public boolean e0;
    public final f3a f0;
    public final f3a g0;
    public jmb h0;
    public p4g i0;
    public p4g j0;
    public boolean k0;
    public boolean l0;
    public long m0;
    public boolean n0;
    public vz6 o0;
    public p4g p0;
    public p4g q0;
    public boolean r0;
    public boolean s0;
    public long t0;
    public boolean u0;

    public mo2(et5 et5Var, et5 et5Var2, tz6 tz6Var, c3a c3aVar, hgd hgdVar, String str, String str2, boolean z, boolean z2) {
        super(c3aVar, tz6Var, z, z2, str2, hgdVar, et5Var);
        this.c0 = str;
        this.d0 = et5Var2;
        this.e0 = true;
        int i = vf8.a;
        this.f0 = new f3a(6);
        this.g0 = new f3a(6);
        this.m0 = -1L;
        this.t0 = -1L;
    }

    @Override // defpackage.d07
    public final void B0() {
        J1(true);
    }

    @Override // defpackage.i0
    public final void E1() {
        M1();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // defpackage.i0
    public final boolean F1(KeyEvent keyEvent) {
        boolean z;
        long jW = gq4.W(keyEvent);
        ja3 ja3Var = null;
        if (this.d0 != null) {
            f3a f3aVar = this.f0;
            if (f3aVar.d(jW) == null) {
                f3aVar.g(jW, i53.A(h1(), null, null, new lo2(this, ja3Var, (byte) 2), 3));
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z;
    }

    @Override // defpackage.i0
    public final void G1(KeyEvent keyEvent) {
        long jW = gq4.W(keyEvent);
        f3a f3aVar = this.f0;
        boolean z = false;
        if (f3aVar.d(jW) != null) {
            u97 u97Var = (u97) f3aVar.d(jW);
            if (u97Var != null) {
                if (u97Var.c()) {
                    u97Var.l(null);
                } else {
                    z = true;
                }
            }
            f3aVar.f(jW);
        }
        if (z) {
            return;
        }
        H1();
    }

    @Override // defpackage.d07
    public final void I(iv ivVar, cmb cmbVar) {
        D1();
        if (this.N && this.R == null) {
            jw5 jw5VarD = cs4.D(this);
            t1(jw5VarD);
            this.R = jw5VarD;
        }
        byte b = 1;
        int i = 0;
        if (cmbVar != cmb.t) {
            if (cmbVar != cmb.u || this.o0 == null || this.s0) {
                return;
            }
            ArrayList arrayList = (ArrayList) ivVar.g();
            int size = arrayList.size();
            while (i < size) {
                vz6 vz6Var = (vz6) arrayList.get(i);
                if (vz6Var.f() && vz6Var != this.o0) {
                    J1(true);
                    return;
                }
                i++;
            }
            return;
        }
        if (this.o0 == null) {
            ArrayList arrayList2 = (ArrayList) ivVar.g();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (zr4.y((vz6) arrayList2.get(i2))) {
                    vz6 vz6Var2 = (vz6) ((ArrayList) ivVar.g()).get(0);
                    vz6Var2.a();
                    this.o0 = vz6Var2;
                    if (this.N) {
                        p4g p4gVar = this.q0;
                        ja3 ja3Var = null;
                        if (p4gVar != null && p4gVar.c()) {
                            if (vz6Var2.e() - this.t0 < ((fzi) bki.p(this, x13.p)).b()) {
                                this.u0 = true;
                                return;
                            }
                            this.r0 = true;
                            p4g p4gVar2 = this.q0;
                            if (p4gVar2 != null) {
                                p4gVar2.l(null);
                            }
                            this.q0 = null;
                        }
                        this.s0 = false;
                        B1(vz6Var2);
                        if (this.d0 != null) {
                            this.p0 = i53.A(h1(), null, null, new lo2(this, ja3Var, b), 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.s0) {
            ArrayList arrayList3 = (ArrayList) ivVar.g();
            int size3 = arrayList3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                vz6 vz6Var3 = (vz6) arrayList3.get(i3);
                if (!vz6Var3.d() || vz6Var3.c()) {
                    ArrayList arrayList4 = (ArrayList) ivVar.g();
                    int size4 = arrayList4.size();
                    while (i < size4) {
                        ((vz6) arrayList4.get(i)).a();
                        i++;
                    }
                    return;
                }
            }
            vz6 vz6Var4 = (vz6) ((ArrayList) ivVar.g()).get(0);
            vz6Var4.a();
            long jE = vz6Var4.e();
            vz6 vz6Var5 = this.o0;
            vz6Var5.getClass();
            K1(jE, vz6Var5);
            return;
        }
        ArrayList arrayList5 = (ArrayList) ivVar.g();
        int size5 = arrayList5.size();
        for (int i4 = 0; i4 < size5; i4++) {
            vz6 vz6Var6 = (vz6) arrayList5.get(i4);
            if (vz6Var6.f() || !vz6Var6.d() || vz6Var6.c()) {
                float fG = ((fzi) bki.p(this, x13.p)).g();
                ArrayList arrayList6 = (ArrayList) ivVar.g();
                int size6 = arrayList6.size();
                for (int i5 = 0; i5 < size6; i5++) {
                    vz6 vz6Var7 = (vz6) arrayList6.get(i5);
                    long jB = vz6Var7.b();
                    vz6 vz6Var8 = this.o0;
                    vz6Var8.getClass();
                    boolean z = Math.abs(rma.d(rma.h(jB, vz6Var8.b()))) > fG;
                    if (vz6Var7.f() || z) {
                        J1(true);
                        return;
                    }
                }
                return;
            }
        }
        vz6 vz6Var9 = (vz6) ((ArrayList) ivVar.g()).get(0);
        vz6Var9.a();
        long jE2 = vz6Var9.e();
        vz6 vz6Var10 = this.o0;
        vz6Var10.getClass();
        K1(jE2, vz6Var10);
    }

    public final void J1(boolean z) {
        if (z) {
            this.o0 = null;
            p4g p4gVar = this.p0;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.p0 = null;
            p4g p4gVar2 = this.q0;
            if (p4gVar2 != null) {
                p4gVar2.l(null);
            }
            this.q0 = null;
            this.r0 = false;
            this.s0 = false;
            this.t0 = -1L;
            this.u0 = false;
        } else {
            this.h0 = null;
            p4g p4gVar3 = this.i0;
            if (p4gVar3 != null) {
                p4gVar3.l(null);
            }
            this.i0 = null;
            p4g p4gVar4 = this.j0;
            if (p4gVar4 != null) {
                p4gVar4.l(null);
            }
            this.j0 = null;
            this.k0 = false;
            this.l0 = false;
            this.m0 = -1L;
            this.n0 = false;
        }
        z1(z);
    }

    public final void K1(long j, vz6 vz6Var) {
        if (this.N && !this.u0) {
            A1(vz6Var.b(), true);
            this.t0 = j;
            if (!this.s0 && !this.r0) {
                H1();
            }
        }
        this.o0 = null;
        this.u0 = false;
        this.r0 = false;
        p4g p4gVar = this.p0;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.p0 = null;
        this.s0 = false;
    }

    public final void L1(long j, jmb jmbVar) {
        if (this.N && !this.n0) {
            A1(jmbVar.g(), false);
            this.m0 = j;
            if (!this.l0 && !this.k0) {
                H1();
            }
        }
        this.h0 = null;
        this.n0 = false;
        this.k0 = false;
        p4g p4gVar = this.i0;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.i0 = null;
        this.l0 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.i0, defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        super.M(bmbVar, cmbVar, j);
        Object[] objArr = 0;
        if (cmbVar != cmb.t) {
            if (cmbVar != cmb.u || this.h0 == null || this.l0) {
                return;
            }
            List list = bmbVar.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                jmb jmbVar = (jmb) list.get(i);
                if (jmbVar.q() && jmbVar != this.h0) {
                    J1(false);
                    return;
                }
            }
            return;
        }
        ja3 ja3Var = null;
        if (this.h0 == null) {
            if (ayg.f(bmbVar)) {
                jmb jmbVar2 = (jmb) bmbVar.a.get(0);
                jmbVar2.a();
                this.h0 = jmbVar2;
                if (this.N) {
                    p4g p4gVar = this.j0;
                    if (p4gVar != null && p4gVar.c()) {
                        if (jmbVar2.p() - this.m0 < ((fzi) bki.p(this, x13.p)).b()) {
                            this.n0 = true;
                            return;
                        }
                        this.k0 = true;
                        p4g p4gVar2 = this.j0;
                        if (p4gVar2 != null) {
                            p4gVar2.l(null);
                        }
                        this.j0 = null;
                    }
                    this.l0 = false;
                    C1(jmbVar2);
                    if (this.d0 != null) {
                        this.i0 = i53.A(h1(), null, null, new lo2(this, ja3Var, objArr == true ? 1 : 0), 3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean zY = h7e.Y(bmbVar);
        List list2 = bmbVar.a;
        if (zY && !this.l0 && this.N && this.d0 != null) {
            p4g p4gVar3 = this.i0;
            if (p4gVar3 != null) {
                p4gVar3.l(null);
            }
            this.i0 = null;
            et5 et5Var = this.d0;
            if (et5Var != null) {
                et5Var.b();
            }
            if (this.e0) {
                ((l76) bki.p(this, x13.h)).a(0);
            }
            this.l0 = true;
        }
        if (this.l0) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!q7b.E((jmb) list2.get(i2))) {
                    int size3 = list2.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        ((jmb) list2.get(i3)).a();
                    }
                    return;
                }
            }
            jmb jmbVar3 = (jmb) list2.get(0);
            jmbVar3.a();
            long jP = jmbVar3.p();
            jmb jmbVar4 = this.h0;
            jmbVar4.getClass();
            L1(jP, jmbVar4);
            return;
        }
        int size4 = list2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            if (!q7b.D((jmb) list2.get(i4))) {
                long jY1 = y1(j);
                int size5 = list2.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    jmb jmbVar5 = (jmb) list2.get(i5);
                    if (jmbVar5.q() || q7b.U(jmbVar5, j, jY1)) {
                        J1(false);
                        return;
                    }
                }
                return;
            }
        }
        jmb jmbVar6 = (jmb) list2.get(0);
        jmbVar6.a();
        long jP2 = jmbVar6.p();
        jmb jmbVar7 = this.h0;
        jmbVar7.getClass();
        L1(jP2, jmbVar7);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4 A[LOOP:2: B:24:0x0071->B:34:0x00a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7 A[EDGE_INSN: B:43:0x00a7->B:35:0x00a7 BREAK  A[LOOP:2: B:24:0x0071->B:34:0x00a4], SYNTHETIC] */
    public final void M1() {
        char c;
        long j;
        long j2;
        f3a f3aVar = this.f0;
        Object[] objArr = f3aVar.c;
        long[] jArr = f3aVar.a;
        int length = jArr.length - 2;
        char c2 = 7;
        if (length >= 0) {
            int i = 0;
            j = 128;
            while (true) {
                long j3 = jArr[i];
                j2 = 255;
                if ((((~j3) << c2) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j3 & 255) < 128) {
                            ((u97) objArr[(i << 3) + i3]).l(null);
                        }
                        j3 >>= 8;
                        i3++;
                        c2 = c2;
                    }
                    c = c2;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    c = c2;
                }
                if (i == length) {
                    break;
                }
                i++;
                c2 = c;
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
        }
        f3aVar.a();
        f3a f3aVar2 = this.g0;
        Object[] objArr2 = f3aVar2.c;
        long[] jArr2 = f3aVar2.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr2[i4];
                if ((((~j4) << c) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length2) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length2)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j4 & j2) < j) {
                            ((da7) ((ko2) objArr2[(i4 << 3) + i6]).b()).l(null);
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length2) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        f3aVar2.a();
    }

    @Override // defpackage.nmb
    public final void W() {
        jl6 jl6Var;
        c3a c3aVar = this.I;
        if (c3aVar != null && (jl6Var = this.V) != null) {
            c3aVar.c(new kl6(jl6Var));
        }
        this.V = null;
        J1(false);
    }

    @Override // defpackage.rr9
    public final void n1() {
        M1();
    }

    @Override // defpackage.i0
    public final void w1(l8e l8eVar) {
        if (this.d0 != null) {
            String str = this.c0;
            bf0 bf0Var = new bf0(this, (byte) 5);
            hd7[] hd7VarArr = j8e.a;
            l8eVar.b(u7e.c, new k4(str, bf0Var));
        }
    }
}
