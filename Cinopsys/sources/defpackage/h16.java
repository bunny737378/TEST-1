package defpackage;

import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h16 implements e96, g96, f96, h96 {
    public boolean A;
    public m06 B;
    public vz5 C;
    public vx D;
    public vz5 E;
    public j06 F;
    public m06 G;
    public float H;
    public p96 I;
    public uz5 J;
    public int K;
    public final c4b L;
    public boolean M;
    public int N;
    public int O;
    public uad P;
    public long Q;
    public w04 R;
    public eh7 S;
    public boolean T;
    public long U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public pzf Z;
    public b0 a;
    public int a0;
    public long b;
    public p4g b0;
    public ez5 c;
    public final Object c0;
    public ez5 d;
    public final Object d0;
    public ez5 e;
    public final d2 e0;
    public fz5 f;
    public jy5 f0;
    public iz5 g;
    public long g0;
    public o26 h;
    public long h0;
    public n26 i;
    public long i0;
    public h06 j;
    public float j0;
    public o16 k;
    public az5 k0;
    public float l;
    public float l0;
    public c26 m;
    public sad m0;
    public o16 n;
    public long n0;
    public ey5 o;
    public az5 o0;
    public r16 p;
    public boolean p0;
    public int q;
    public boolean q0;
    public boolean r;
    public final pe8 r0;
    public boolean s;
    public j35 s0;
    public final f16 t;
    public boolean t0;
    public w86 u;
    public e16 u0;
    public lz5 v;
    public qy5 w;
    public iz5 x;
    public boolean y;
    public Boolean z;

    public h16() {
        fz5 fz5Var = new fz5(null, null, null);
        this.f = fz5Var;
        this.g = zsk.V(fz5Var);
        this.h = o26.q;
        this.i = n26.q;
        this.j = h06.q;
        n16 n16Var = o16.f;
        this.k = n16Var;
        this.l = 1.0f;
        c26 c26Var = c26.q;
        this.m = c26Var;
        this.n = n16Var;
        this.o = new ey5(15, false);
        this.p = p16.b(n16Var, n16Var, c26Var);
        this.a = new b0(1, this, h16.class, "onRuntimeConfigurationChanged", "onRuntimeConfigurationChanged(I)V", 0, (byte) 4);
        this.t = f16.z;
        this.y = true;
        n06 n06Var = n06.q;
        this.B = new k06(n06Var);
        this.H = 1.0f;
        p96.a.getClass();
        this.I = n96.b;
        this.L = new c4b(0);
        this.N = 0;
        this.O = 0;
        this.Q = 9205357640488583168L;
        this.U = 9205357640488583168L;
        this.c0 = new Object();
        this.d0 = new Object();
        this.e0 = new d2(this, (byte) 20);
        this.g0 = 9205357640488583168L;
        this.h0 = 9205357640488583168L;
        this.i0 = 9205357640488583168L;
        this.j0 = Float.NaN;
        this.l0 = Float.NaN;
        this.n0 = 9205357640488583168L;
        this.o0 = bki.b;
        k06 k06Var = new k06(n06Var);
        pe8 pe8Var = new pe8();
        pe8Var.q = k06Var;
        pe8Var.t = null;
        this.r0 = pe8Var;
        this.u0 = new j35(this);
    }

    public final void A(Float f) {
        fz5 fz5Var = new fz5(this.d, this.c, this.e);
        if (!fz5Var.equals(this.f)) {
            this.f = fz5Var;
            this.g = zsk.V(fz5Var);
        }
        z(2097152);
        if (f == null || e77.h(f, this.g.c)) {
            return;
        }
        z(1048576);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:129:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:132:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:134:0x0316  */
    /* JADX WARN: Code duplicated, block: B:142:0x0334  */
    /* JADX WARN: Code duplicated, block: B:144:0x0337  */
    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    /* JADX WARN: Code duplicated, block: B:163:0x038b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x038d  */
    /* JADX WARN: Code duplicated, block: B:165:0x039a  */
    /* JADX WARN: Code duplicated, block: B:168:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:170:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x0447  */
    /* JADX WARN: Code duplicated, block: B:215:0x0451 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:220:0x045c  */
    /* JADX WARN: Code duplicated, block: B:223:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:224:0x050b  */
    /* JADX WARN: Code duplicated, block: B:227:0x0525  */
    /* JADX WARN: Code duplicated, block: B:229:0x052a  */
    /* JADX WARN: Code duplicated, block: B:232:0x0534  */
    /* JADX WARN: Code duplicated, block: B:234:0x053f  */
    /* JADX WARN: Code duplicated, block: B:235:0x0541  */
    /* JADX WARN: Code duplicated, block: B:239:0x054e  */
    /* JADX WARN: Code duplicated, block: B:242:0x0553  */
    /* JADX WARN: Code duplicated, block: B:256:0x0586  */
    /* JADX WARN: Code duplicated, block: B:258:0x058d  */
    /* JADX WARN: Code duplicated, block: B:260:0x0592  */
    /* JADX WARN: Code duplicated, block: B:262:0x059c  */
    /* JADX WARN: Code duplicated, block: B:300:0x062a  */
    /* JADX WARN: Code duplicated, block: B:304:0x0681  */
    /* JADX WARN: Code duplicated, block: B:306:0x068b  */
    /* JADX WARN: Code duplicated, block: B:328:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:330:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:332:0x06df  */
    /* JADX WARN: Code duplicated, block: B:347:0x0720  */
    /* JADX WARN: Code duplicated, block: B:350:0x074b  */
    /* JADX WARN: Code duplicated, block: B:351:0x0750  */
    /* JADX WARN: Code duplicated, block: B:353:0x0756  */
    /* JADX WARN: Code duplicated, block: B:355:0x0766 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:356:0x0768  */
    /* JADX WARN: Code duplicated, block: B:357:0x0771  */
    /* JADX WARN: Code duplicated, block: B:359:0x0774  */
    /* JADX WARN: Code duplicated, block: B:360:0x077d  */
    /* JADX WARN: Code duplicated, block: B:363:0x0784  */
    /* JADX WARN: Code duplicated, block: B:365:0x0788  */
    /* JADX WARN: Code duplicated, block: B:368:0x0790  */
    /* JADX WARN: Code duplicated, block: B:370:0x0793  */
    /* JADX WARN: Code duplicated, block: B:373:0x0799  */
    /* JADX WARN: Code duplicated, block: B:375:0x079c  */
    /* JADX WARN: Code duplicated, block: B:377:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:378:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:380:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:381:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:383:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:385:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:386:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:388:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:389:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:391:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:399:0x07db  */
    /* JADX WARN: Code duplicated, block: B:403:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:404:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:406:0x07ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:409:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:413:0x0812  */
    /* JADX WARN: Code duplicated, block: B:415:0x0818  */
    /* JADX WARN: Code duplicated, block: B:416:0x081b  */
    /* JADX WARN: Code duplicated, block: B:420:0x0835  */
    /* JADX WARN: Code duplicated, block: B:421:0x0847  */
    /* JADX WARN: Code duplicated, block: B:423:0x0851  */
    /* JADX WARN: Code duplicated, block: B:426:0x085f  */
    public final m06 B(p86 p86Var, boolean z, Float f, boolean z2) {
        m06 m06Var;
        pe8 pe8VarJ;
        uad uadVar;
        sad sadVar;
        tad tadVar;
        n06 n06Var;
        n06 n06Var2;
        m06 k06Var;
        m06 k06Var2;
        List listO;
        Object next;
        long j;
        sad sadVar2;
        uad uadVar2;
        m06 m06Var2;
        long j2;
        long j3;
        long jI;
        l06 l06Var;
        float f2;
        jy5 jy5Var;
        n06 n06Var3;
        vx vxVar;
        uad uadVar3;
        jy5 jy5Var2;
        sad sadVar3;
        vz5 vz5Var;
        p06 p06VarO;
        mb3 mb3Var;
        jy5 jy5Var3;
        jz5 jz5VarA;
        float f3;
        long j4;
        long j5;
        uad uadVar4;
        jy5 jy5Var4;
        long j6;
        float f4;
        float f5;
        sad sadVar4;
        float f6;
        boolean z3;
        long j7;
        k3b k3bVar;
        float fFloatValue;
        long jL;
        vz5 vz5Var2;
        boolean z4;
        a57 a57Var;
        boolean z5;
        hy5 hy5VarI;
        jy5 jy5Var5;
        long j8;
        a57 a57Var2;
        sz5 sz5Var;
        jy5 jy5Var6;
        i06 i06VarE;
        i06 i06Var;
        jy5 jy5Var7;
        sz5 sz5Var2;
        z06 z06Var;
        float f7;
        z06 z06Var2;
        long j9;
        long j10;
        boolean z6;
        boolean z7;
        long j11;
        w06 w06VarN;
        vz5 vz5Var3;
        w06 w06Var;
        l06 l06Var2;
        w06 w06Var2;
        boolean z8;
        p06 p06Var;
        hy5 hy5Var;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        p06 p06Var2;
        p06 p06Var3;
        p06 p06Var4;
        m06 m06Var3 = this.B;
        c96 c96Var = p86Var.t;
        boolean Z = s06.Z(c96Var.t0);
        n06 n06Var4 = n06.q;
        boolean z15 = true;
        if (Z && s06.Z(c96Var.u0)) {
            uad uadVarE = E(p86Var);
            az5 az5VarX = x(c96Var.t0);
            sad sadVarM0 = this.m0;
            if (sadVarM0 == null) {
                sadVarM0 = s06.m0(az5VarX, this.p.u);
                this.k0 = az5VarX;
                this.l0 = this.p.u;
                this.m0 = sadVarM0;
            } else {
                if (this.k0 != az5VarX || this.l0 != this.p.u) {
                    sadVarM0 = null;
                }
                if (sadVarM0 == null) {
                    sadVarM0 = s06.m0(az5VarX, this.p.u);
                    this.k0 = az5VarX;
                    this.l0 = this.p.u;
                    this.m0 = sadVarM0;
                }
            }
            sad sadVar5 = sadVarM0;
            float f8 = sadVar5.b;
            long j12 = uadVarE.c;
            float f9 = uadVarE.b;
            float f10 = uadVarE.g;
            float f11 = uadVarE.i;
            tad tadVar2 = uadVarE.a;
            iz5 iz5VarW = w();
            boolean z16 = z2;
            vl3 vl3Var = new vl3(p86Var, uadVarE, iz5VarW, sadVar5, z16, z15);
            float fFloatValue2 = f != null ? f.floatValue() : ick.s0(this.I);
            this.H = fFloatValue2;
            if (Math.abs(fFloatValue2) > Float.MAX_VALUE || fFloatValue2 <= 0.0f) {
                m06Var = m06Var3;
                t();
                pe8VarJ = J(new k06(n06Var4), null);
            } else {
                j06 j06Var = this.F;
                n06 n06Var5 = n06.t;
                if (j06Var != null) {
                    m06Var = m06Var3;
                    uad uadVar5 = j06Var.a;
                    sadVar = sadVar5;
                    n06Var = n06Var5;
                    if (bki.W(uadVar5.l) == bki.W(uadVarE.l)) {
                        tad tadVar3 = uadVar5.a;
                        uadVar = uadVarE;
                        if (tadVar3.f == tadVar2.f && tadVar3.e == tadVar2.e && tadVar3.a == tadVar2.a && tadVar3.d == tadVar2.d && tadVar3.c == tadVar2.c && tadVar3.h == tadVar2.h && tadVar3.g == tadVar2.g && uadVar5.i == f11 && uadVar5.g == f10) {
                            tadVar = tadVar2;
                            if (s06.T(uadVar5.b, uadVar5.c) == s06.T(f9, j12) && j06Var.b == fFloatValue2 && ysf.a(j06Var.c, c96Var.u0) && ysf.a(j06Var.d, c96Var.t0) && j06Var.e == iz5VarW && j06Var.f == f8 && j06Var.g == z16) {
                                m06Var2 = this.G;
                                if (m06Var2 == null) {
                                    ds.r("Required value was null.");
                                    return null;
                                }
                                j = j12;
                                sadVar2 = sadVar;
                                uadVar2 = uadVar;
                                n06Var2 = n06Var;
                            }
                            if (!(m06Var2 instanceof l06)) {
                                t();
                                pe8VarJ = J(m06Var2, null);
                            } else if (z) {
                                j2 = c96Var.u0;
                                j3 = c96Var.v0;
                                jI = p86Var.q.q.i();
                                l06Var = (l06) m06Var2;
                                f2 = l06Var.a;
                                jy5Var = this.f0;
                                n06Var3 = n06Var2;
                                if (jy5Var == null) {
                                    jy5 jy5VarW0 = s06.w0(new jy5(f2, ysf.d(f2, j2), rma.j(f2, j3), ysf.d(f2, jI)));
                                    this.f0 = jy5VarW0;
                                    this.g0 = j2;
                                    this.h0 = j3;
                                    this.i0 = jI;
                                    this.j0 = f2;
                                    jy5Var = jy5VarW0;
                                } else {
                                    if (ysf.a(this.g0, j2) || !rma.c(this.h0, j3) || !ysf.a(this.i0, jI) || this.j0 != f2) {
                                        jy5Var = null;
                                    }
                                    if (jy5Var == null) {
                                        jy5 jy5VarW1 = s06.w0(new jy5(f2, ysf.d(f2, j2), rma.j(f2, j3), ysf.d(f2, jI)));
                                        this.f0 = jy5VarW1;
                                        this.g0 = j2;
                                        this.h0 = j3;
                                        this.i0 = jI;
                                        this.j0 = f2;
                                        jy5Var = jy5VarW1;
                                    }
                                }
                                vxVar = this.D;
                                if (vxVar == null && uadVar2 == ((uad) vxVar.b) && jy5Var == ((jy5) vxVar.c) && sadVar2 == ((sad) vxVar.d) && iz5VarW == ((iz5) vxVar.e) && vxVar.a == z16) {
                                    vz5 vz5Var4 = this.E;
                                    if (vz5Var4 == null) {
                                        ds.r("Required value was null.");
                                        return null;
                                    }
                                    pe8VarJ = J(m06Var2, vz5Var4);
                                } else {
                                    if (vxVar != null) {
                                        uadVar3 = (uad) vxVar.b;
                                        jy5Var2 = (jy5) vxVar.c;
                                        sadVar3 = (sad) vxVar.d;
                                    } else {
                                        uadVar3 = null;
                                        jy5Var2 = null;
                                        sadVar3 = null;
                                    }
                                    vz5Var = this.E;
                                    if (vxVar != null || vxVar.a != z16) {
                                        vz5Var = null;
                                    }
                                    if (uadVar3 != null || jy5Var2 == null || vz5Var == null || jy5Var != jy5Var2) {
                                        p06VarO = s06.o(uadVar2, jy5Var);
                                    } else if (!tadVar.equals(uadVar3.a) || f9 != uadVar3.b) {
                                        p06VarO = s06.o(uadVar2, jy5Var);
                                    } else if (ili.a(j, uadVar3.c) && uadVar2.d == uadVar3.d && ili.a(uadVar2.e, uadVar3.e) && ili.a(uadVar2.f, uadVar3.f) && f10 == uadVar3.g && rma.c(uadVar2.h, uadVar3.h) && f11 == uadVar3.i && uadVar2.j == uadVar3.j && uadVar2.k == uadVar3.k && uadVar2.m == uadVar3.m && uadVar2.n == uadVar3.n && uadVar2.o == uadVar3.o && uadVar2.p == uadVar3.p && uadVar2.q == uadVar3.q && uadVar2.r == uadVar3.r && uadVar2.s.equals(uadVar3.s)) {
                                        p06VarO = vz5Var.a;
                                    } else {
                                        p06VarO = s06.o(uadVar2, jy5Var);
                                    }
                                    mb3Var = p06VarO.x;
                                    jy5Var3 = p06VarO.a;
                                    if (jy5Var2 == null && sadVar3 != null && vz5Var != null && jy5Var == jy5Var2 && sadVar2 == sadVar3) {
                                        jz5VarA = vz5Var.b;
                                    } else {
                                        jz5VarA = sadVar2.a(jy5Var);
                                    }
                                    f3 = uadVar2.l;
                                    long jL2 = d26.L(c96Var.t0);
                                    j4 = jy5Var3.c;
                                    j5 = jy5Var3.a;
                                    uadVar4 = uadVar2;
                                    jy5Var4 = jy5Var;
                                    j6 = p06VarO.e;
                                    f4 = p06VarO.d;
                                    f5 = p06VarO.A;
                                    sadVar4 = sadVar2;
                                    float f12 = p06VarO.t;
                                    float f13 = p06VarO.o;
                                    float f14 = p06VarO.B;
                                    float f15 = p06VarO.m;
                                    float f16 = p06VarO.c;
                                    float f17 = p06VarO.b;
                                    float f18 = p06VarO.k;
                                    f6 = p06VarO.f;
                                    float f19 = p06VarO.z;
                                    float f20 = p06VarO.j;
                                    jz5VarA.getClass();
                                    iz5VarW.getClass();
                                    z3 = iz5VarW.b;
                                    if (iz5VarW == s06.a) {
                                        j7 = j5;
                                        k3bVar = new k3b(new jz5(Math.max(Float.intBitsToFloat((int) ((j7 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j7 & 2147483647L))), 1.0f, 1.0f, 0.0f, rma.i(jy5Var3.b, qt.w(j4))), Float.valueOf(Math.max(Float.intBitsToFloat((int) ((j7 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j7 & 2147483647L))) / ysf.b(j4)));
                                    } else {
                                        j7 = j5;
                                        k3bVar = new k3b(jz5VarA, Float.valueOf(f8));
                                    }
                                    jz5 jz5Var = (jz5) k3bVar.q;
                                    fFloatValue = ((Number) k3bVar.t).floatValue();
                                    if (z3) {
                                        jL = zsk.l(p06VarO, fFloatValue, iz5VarW);
                                    } else {
                                        jL = 0;
                                    }
                                    if (((int) (jL >> 32)) > 0) {
                                        vz5Var2 = vz5Var;
                                        z4 = ((int) (jL & 4294967295L)) > 0;
                                        a57Var = new a57(jL2);
                                        if (!bki.W(f3)) {
                                            a57Var = null;
                                        }
                                        if (f6 > 0.0f || f18 <= 0.0f) {
                                            z5 = z4;
                                            hy5VarI = null;
                                        } else if (vz5Var2 != null) {
                                            p06 p06Var5 = vz5Var2.a;
                                            if (p06Var5.a.equals(jy5Var3) && p06Var5.k == f18) {
                                                z5 = z4;
                                                if (p06Var5.l != p06VarO.l || s06.b0(p06Var5) != s06.b0(p06VarO) || (hy5VarI = vz5Var2.h) == null) {
                                                    hy5VarI = s06.i(p06VarO);
                                                }
                                            } else {
                                                z5 = z4;
                                            }
                                            hy5VarI = s06.i(p06VarO);
                                        } else {
                                            z5 = z4;
                                            hy5VarI = s06.i(p06VarO);
                                        }
                                        if (vz5Var2 != null) {
                                            p06Var4 = vz5Var2.a;
                                            if (!p06Var4.a.equals(jy5Var3) && p06Var4.b == f17 && p06Var4.c == f16) {
                                                jy5Var5 = jy5Var3;
                                                if (p06Var4.g == p06VarO.g) {
                                                    j8 = jL;
                                                    a57Var2 = a57Var;
                                                    if (ili.a(p06Var4.i, p06VarO.i) && p06Var4.j == f20 && p06Var4.m == f15 && p06Var4.B == f14 && p06Var4.n == p06VarO.n && p06Var4.o == f13 && p06Var4.p == p06VarO.p && p06Var4.q == p06VarO.q && p06Var4.r == p06VarO.r && p06Var4.s == p06VarO.s && p06Var4.t == f12 && p06Var4.u == p06VarO.u && p06Var4.w == p06VarO.w && p06Var4.x.equals(mb3Var) && p06Var4.z == f19) {
                                                        sz5Var = vz5Var2.i;
                                                    }
                                                }
                                                sz5 sz5Var3 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                                mb3Var = mb3Var;
                                                sz5Var = sz5Var3;
                                            } else {
                                                jy5Var5 = jy5Var3;
                                            }
                                            j8 = jL;
                                            a57Var2 = a57Var;
                                            sz5 sz5Var4 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                            mb3Var = mb3Var;
                                            sz5Var = sz5Var4;
                                        } else {
                                            jy5Var5 = jy5Var3;
                                            j8 = jL;
                                            a57Var2 = a57Var;
                                            sz5 sz5Var5 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                            mb3Var = mb3Var;
                                            sz5Var = sz5Var5;
                                        }
                                        jy5Var6 = jy5Var5;
                                        if (vz5Var2 != null) {
                                            p06Var3 = vz5Var2.a;
                                            if (!p06Var3.a.equals(jy5Var6) && p06Var3.z == f19 && p06Var3.b == f17 && p06Var3.c == f16 && p06Var3.m == f15 && p06Var3.B == f14 && p06Var3.t == f12 && p06Var3.o == f13 && p06Var3.j == f20 && p06Var3.x.equals(mb3Var) && p06Var3.A == f5) {
                                                i06VarE = vz5Var2.j;
                                            } else {
                                                i06VarE = s06.e(p06VarO, f5);
                                            }
                                        } else {
                                            i06VarE = s06.e(p06VarO, f5);
                                        }
                                        i06Var = i06VarE;
                                        if (vz5Var2 != null) {
                                            p06Var2 = vz5Var2.a;
                                            if (!p06Var2.a.equals(jy5Var6) && p06Var2.d == f4 && ili.a(p06Var2.e, j6) && p06Var2.v == p06VarO.v && p06Var2.j == f20 && p06Var2.x.equals(mb3Var)) {
                                                jy5Var7 = jy5Var6;
                                                sz5Var2 = sz5Var;
                                                if (rma.c(p06Var2.y, p06VarO.y) && p06Var2.z == f19) {
                                                    z06Var2 = vz5Var2.k;
                                                    f7 = f6;
                                                }
                                            } else {
                                                jy5Var7 = jy5Var6;
                                                sz5Var2 = sz5Var;
                                            }
                                            z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                            if (s06.T(f4, j6)) {
                                                f7 = f6;
                                                z06Var2 = z06Var;
                                            } else {
                                                f7 = f6;
                                                z06Var2 = null;
                                            }
                                        } else {
                                            jy5Var7 = jy5Var6;
                                            sz5Var2 = sz5Var;
                                            z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                            if (s06.T(f4, j6)) {
                                                f7 = f6;
                                                z06Var2 = z06Var;
                                            } else {
                                                f7 = f6;
                                                z06Var2 = null;
                                            }
                                        }
                                        if (vz5Var2 != null) {
                                            p06Var = vz5Var2.a;
                                            hy5Var = vz5Var2.h;
                                            j9 = j7;
                                            if (!ysf.a(p06Var.a.a, j9)) {
                                                if (hy5Var != null) {
                                                    boolValueOf = Boolean.valueOf(hy5Var.a.d);
                                                } else {
                                                    boolValueOf = null;
                                                }
                                                if (hy5VarI != null) {
                                                    boolValueOf2 = Boolean.valueOf(hy5VarI.a.d);
                                                } else {
                                                    boolValueOf2 = null;
                                                }
                                                if (!e77.i(boolValueOf, boolValueOf2)) {
                                                    if (hy5Var != null || p06Var.f >= 1.0f) {
                                                        z9 = false;
                                                    } else {
                                                        z9 = true;
                                                    }
                                                    if (hy5VarI != null || f7 >= 1.0f) {
                                                        z10 = false;
                                                    } else {
                                                        z10 = true;
                                                    }
                                                    if (z9 != z10) {
                                                        if (vz5Var2.j != null) {
                                                            z11 = true;
                                                        } else {
                                                            z11 = false;
                                                        }
                                                        if (i06Var != null) {
                                                            z12 = true;
                                                        } else {
                                                            z12 = false;
                                                        }
                                                        if (z11 != z12) {
                                                            if (vz5Var2.k != null) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if (z06Var2 != null) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            if (z13 != z14 && vz5Var2.c.equals(iz5VarW)) {
                                                                j10 = j8;
                                                                if (a57.b(vz5Var2.d, j10) && e77.i(vz5Var2.g, a57Var2)) {
                                                                    w06VarN = vz5Var2.e;
                                                                    j11 = j10;
                                                                }
                                                            }
                                                            long jL3 = d26.L(j9);
                                                            if (z06Var2 != null) {
                                                                z6 = true;
                                                            } else {
                                                                z6 = false;
                                                            }
                                                            if (z5 || !z3) {
                                                                z7 = false;
                                                            } else {
                                                                z7 = true;
                                                            }
                                                            j11 = j10;
                                                            a57 a57Var3 = a57Var2;
                                                            w06VarN = s06.n(jL3, z6, j11, z7, a57Var3);
                                                            a57Var2 = a57Var3;
                                                        }
                                                    }
                                                }
                                            }
                                            vz5Var3 = new vz5(p06VarO, jz5Var, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                                            if (z2) {
                                                long jL4 = d26.L(j9);
                                                if (z06Var2 != null) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                vz5Var3 = vz5.a(vz5Var3, s06.m(jL4, z8, j11, iz5VarW.b), 1967);
                                            }
                                            w06Var = vz5Var3.e;
                                            if (w06Var.a()) {
                                                l06Var2 = l06Var;
                                                if (!e77.i(l06Var2.b, w06Var)) {
                                                    l06 l06Var3 = new l06(l06Var2.a, w06Var);
                                                    this.G = l06Var3;
                                                    l06Var2 = l06Var3;
                                                }
                                                w06Var2 = l06Var2.b;
                                                if (w06Var != w06Var2) {
                                                    vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                                }
                                                vx vxVar2 = new vx();
                                                vxVar2.b = uadVar4;
                                                vxVar2.c = jy5Var4;
                                                vxVar2.d = sadVar4;
                                                vxVar2.e = iz5VarW;
                                                vxVar2.a = z2;
                                                this.D = vxVar2;
                                                this.E = vz5Var3;
                                                pe8VarJ = J(l06Var2, vz5Var3);
                                            } else {
                                                m06 k06Var3 = new k06(n06Var3);
                                                this.G = k06Var3;
                                                t();
                                                pe8VarJ = J(k06Var3, null);
                                            }
                                        } else {
                                            j9 = j7;
                                        }
                                        j10 = j8;
                                        long jL5 = d26.L(j9);
                                        if (z06Var2 != null) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z5) {
                                            z7 = false;
                                        } else {
                                            z7 = false;
                                        }
                                        j11 = j10;
                                        a57 a57Var4 = a57Var2;
                                        w06VarN = s06.n(jL5, z6, j11, z7, a57Var4);
                                        a57Var2 = a57Var4;
                                        vz5Var3 = new vz5(p06VarO, jz5Var, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                                        if (z2) {
                                            long jL6 = d26.L(j9);
                                            if (z06Var2 != null) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            vz5Var3 = vz5.a(vz5Var3, s06.m(jL6, z8, j11, iz5VarW.b), 1967);
                                        }
                                        w06Var = vz5Var3.e;
                                        if (w06Var.a()) {
                                            m06 k06Var4 = new k06(n06Var3);
                                            this.G = k06Var4;
                                            t();
                                            pe8VarJ = J(k06Var4, null);
                                        } else {
                                            l06Var2 = l06Var;
                                            if (!e77.i(l06Var2.b, w06Var)) {
                                                l06 l06Var4 = new l06(l06Var2.a, w06Var);
                                                this.G = l06Var4;
                                                l06Var2 = l06Var4;
                                            }
                                            w06Var2 = l06Var2.b;
                                            if (w06Var != w06Var2) {
                                                vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                            }
                                            vx vxVar3 = new vx();
                                            vxVar3.b = uadVar4;
                                            vxVar3.c = jy5Var4;
                                            vxVar3.d = sadVar4;
                                            vxVar3.e = iz5VarW;
                                            vxVar3.a = z2;
                                            this.D = vxVar3;
                                            this.E = vz5Var3;
                                            pe8VarJ = J(l06Var2, vz5Var3);
                                        }
                                    } else {
                                        vz5Var2 = vz5Var;
                                    }
                                    a57Var = new a57(jL2);
                                    if (!bki.W(f3)) {
                                        a57Var = null;
                                    }
                                    if (f6 > 0.0f) {
                                        z5 = z4;
                                        hy5VarI = null;
                                    } else {
                                        z5 = z4;
                                        hy5VarI = null;
                                    }
                                    if (vz5Var2 != null) {
                                        p06Var4 = vz5Var2.a;
                                        if (!p06Var4.a.equals(jy5Var3)) {
                                            jy5Var5 = jy5Var3;
                                            j8 = jL;
                                            a57Var2 = a57Var;
                                            sz5 sz5Var6 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                            mb3Var = mb3Var;
                                            sz5Var = sz5Var6;
                                        } else {
                                            jy5Var5 = jy5Var3;
                                            j8 = jL;
                                            a57Var2 = a57Var;
                                            sz5 sz5Var7 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                            mb3Var = mb3Var;
                                            sz5Var = sz5Var7;
                                        }
                                    } else {
                                        jy5Var5 = jy5Var3;
                                        j8 = jL;
                                        a57Var2 = a57Var;
                                        sz5 sz5Var8 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                        mb3Var = mb3Var;
                                        sz5Var = sz5Var8;
                                    }
                                    jy5Var6 = jy5Var5;
                                    if (vz5Var2 != null) {
                                        p06Var3 = vz5Var2.a;
                                        if (!p06Var3.a.equals(jy5Var6)) {
                                            i06VarE = s06.e(p06VarO, f5);
                                        } else {
                                            i06VarE = s06.e(p06VarO, f5);
                                        }
                                    } else {
                                        i06VarE = s06.e(p06VarO, f5);
                                    }
                                    i06Var = i06VarE;
                                    if (vz5Var2 != null) {
                                        p06Var2 = vz5Var2.a;
                                        if (!p06Var2.a.equals(jy5Var6)) {
                                            jy5Var7 = jy5Var6;
                                            sz5Var2 = sz5Var;
                                            z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                            if (s06.T(f4, j6)) {
                                                f7 = f6;
                                                z06Var2 = z06Var;
                                            } else {
                                                f7 = f6;
                                                z06Var2 = null;
                                            }
                                        } else {
                                            jy5Var7 = jy5Var6;
                                            sz5Var2 = sz5Var;
                                            z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                            if (s06.T(f4, j6)) {
                                                f7 = f6;
                                                z06Var2 = z06Var;
                                            } else {
                                                f7 = f6;
                                                z06Var2 = null;
                                            }
                                        }
                                    } else {
                                        jy5Var7 = jy5Var6;
                                        sz5Var2 = sz5Var;
                                        z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                        if (s06.T(f4, j6)) {
                                            f7 = f6;
                                            z06Var2 = z06Var;
                                        } else {
                                            f7 = f6;
                                            z06Var2 = null;
                                        }
                                    }
                                    if (vz5Var2 != null) {
                                        p06Var = vz5Var2.a;
                                        hy5Var = vz5Var2.h;
                                        j9 = j7;
                                        if (!ysf.a(p06Var.a.a, j9)) {
                                            if (hy5Var != null) {
                                                boolValueOf = Boolean.valueOf(hy5Var.a.d);
                                            } else {
                                                boolValueOf = null;
                                            }
                                            if (hy5VarI != null) {
                                                boolValueOf2 = Boolean.valueOf(hy5VarI.a.d);
                                            } else {
                                                boolValueOf2 = null;
                                            }
                                            if (!e77.i(boolValueOf, boolValueOf2)) {
                                                if (hy5Var != null) {
                                                    z9 = false;
                                                } else {
                                                    z9 = false;
                                                }
                                                if (hy5VarI != null) {
                                                    z10 = false;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (z9 != z10) {
                                                    if (vz5Var2.j != null) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    if (i06Var != null) {
                                                        z12 = true;
                                                    } else {
                                                        z12 = false;
                                                    }
                                                    if (z11 != z12) {
                                                        if (vz5Var2.k != null) {
                                                            z13 = true;
                                                        } else {
                                                            z13 = false;
                                                        }
                                                        if (z06Var2 != null) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = false;
                                                        }
                                                        if (z13 != z14) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        vz5Var3 = new vz5(p06VarO, jz5Var, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                                        if (z2) {
                                            long jL7 = d26.L(j9);
                                            if (z06Var2 != null) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            vz5Var3 = vz5.a(vz5Var3, s06.m(jL7, z8, j11, iz5VarW.b), 1967);
                                        }
                                        w06Var = vz5Var3.e;
                                        if (w06Var.a()) {
                                            m06 k06Var5 = new k06(n06Var3);
                                            this.G = k06Var5;
                                            t();
                                            pe8VarJ = J(k06Var5, null);
                                        } else {
                                            l06Var2 = l06Var;
                                            if (!e77.i(l06Var2.b, w06Var)) {
                                                l06 l06Var5 = new l06(l06Var2.a, w06Var);
                                                this.G = l06Var5;
                                                l06Var2 = l06Var5;
                                            }
                                            w06Var2 = l06Var2.b;
                                            if (w06Var != w06Var2) {
                                                vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                            }
                                            vx vxVar4 = new vx();
                                            vxVar4.b = uadVar4;
                                            vxVar4.c = jy5Var4;
                                            vxVar4.d = sadVar4;
                                            vxVar4.e = iz5VarW;
                                            vxVar4.a = z2;
                                            this.D = vxVar4;
                                            this.E = vz5Var3;
                                            pe8VarJ = J(l06Var2, vz5Var3);
                                        }
                                    } else {
                                        j9 = j7;
                                    }
                                    j10 = j8;
                                    long jL8 = d26.L(j9);
                                    if (z06Var2 != null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z5) {
                                        z7 = false;
                                    } else {
                                        z7 = false;
                                    }
                                    j11 = j10;
                                    a57 a57Var5 = a57Var2;
                                    w06VarN = s06.n(jL8, z6, j11, z7, a57Var5);
                                    a57Var2 = a57Var5;
                                    vz5Var3 = new vz5(p06VarO, jz5Var, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                                    if (z2) {
                                        long jL9 = d26.L(j9);
                                        if (z06Var2 != null) {
                                            z8 = true;
                                        } else {
                                            z8 = false;
                                        }
                                        vz5Var3 = vz5.a(vz5Var3, s06.m(jL9, z8, j11, iz5VarW.b), 1967);
                                    }
                                    w06Var = vz5Var3.e;
                                    if (w06Var.a()) {
                                        m06 k06Var6 = new k06(n06Var3);
                                        this.G = k06Var6;
                                        t();
                                        pe8VarJ = J(k06Var6, null);
                                    } else {
                                        l06Var2 = l06Var;
                                        if (!e77.i(l06Var2.b, w06Var)) {
                                            l06 l06Var6 = new l06(l06Var2.a, w06Var);
                                            this.G = l06Var6;
                                            l06Var2 = l06Var6;
                                        }
                                        w06Var2 = l06Var2.b;
                                        if (w06Var != w06Var2) {
                                            vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                        }
                                        vx vxVar5 = new vx();
                                        vxVar5.b = uadVar4;
                                        vxVar5.c = jy5Var4;
                                        vxVar5.d = sadVar4;
                                        vxVar5.e = iz5VarW;
                                        vxVar5.a = z2;
                                        this.D = vxVar5;
                                        this.E = vz5Var3;
                                        pe8VarJ = J(l06Var2, vz5Var3);
                                    }
                                }
                            } else {
                                pe8VarJ = J(m06Var2, null);
                            }
                        }
                    } else {
                        uadVar = uadVarE;
                    }
                    tadVar = tadVar2;
                } else {
                    uadVar = uadVarE;
                    sadVar = sadVar5;
                    m06Var = m06Var3;
                    tadVar = tadVar2;
                    n06Var = n06Var5;
                }
                if (f != null) {
                    w06 w06Var3 = (w06) vl3Var.j(Float.valueOf(fFloatValue2));
                    if (w06Var3.a()) {
                        k06Var2 = new l06(fFloatValue2, w06Var3);
                    } else if (w06Var3.a.isEmpty()) {
                        k06Var2 = new k06(n06Var4);
                    } else {
                        n06Var2 = n06Var;
                        k06Var2 = new k06(n06Var2);
                        iz5VarW = iz5VarW;
                        j12 = j12;
                    }
                    iz5VarW = iz5VarW;
                    j12 = j12;
                    n06Var2 = n06Var;
                } else {
                    n06Var2 = n06Var;
                    if (Math.abs(fFloatValue2) > Float.MAX_VALUE || fFloatValue2 <= 0.0f) {
                        iz5VarW = iz5VarW;
                        j12 = j12;
                        k06Var = new k06(n06Var4);
                    } else {
                        w06 w06Var4 = (w06) vl3Var.j(Float.valueOf(fFloatValue2));
                        if (w06Var4.a()) {
                            k06Var = new l06(fFloatValue2, w06Var4);
                        } else if ((w06Var4.b || !w06Var4.a.isEmpty()) && w06Var4.b() != null) {
                            float fMin = Math.min(fFloatValue2, 0.25f);
                            w06 w06Var5 = (w06) vl3Var.j(Float.valueOf(fMin));
                            if (dtk.f(w06Var5) == dtk.f(w06Var4)) {
                                listO = bn1.N(dtk.D(fMin, w06Var5, fFloatValue2, w06Var4, vl3Var));
                            } else {
                                int iFloatToIntBits = Float.floatToIntBits(fMin);
                                iy5 iy5VarF = dtk.f(w06Var5);
                                int iFloatToIntBits2 = Float.floatToIntBits(fFloatValue2);
                                w06 w06Var6 = w06Var4;
                                w06 w06Var7 = w06Var5;
                                while (true) {
                                    int i = iFloatToIntBits2 - iFloatToIntBits;
                                    if (i <= 1) {
                                        break;
                                    }
                                    int i2 = (i / 2) + iFloatToIntBits;
                                    w06 w06Var8 = (w06) vl3Var.j(Float.valueOf(Float.intBitsToFloat(i2)));
                                    if (dtk.f(w06Var8) != iy5VarF) {
                                        iFloatToIntBits2 = i2;
                                        w06Var6 = w06Var8;
                                    } else {
                                        iFloatToIntBits = i2;
                                        w06Var7 = w06Var8;
                                    }
                                }
                                pk1 pk1Var = new pk1(Float.intBitsToFloat(iFloatToIntBits), w06Var7, Float.intBitsToFloat(iFloatToIntBits2), w06Var6);
                                listO = bn1.O(dtk.D(fMin, w06Var5, pk1Var.d(), pk1Var.c(), vl3Var), dtk.D(pk1Var.b(), pk1Var.a(), fFloatValue2, w06Var4, vl3Var));
                            }
                            Iterator it = ((ArrayList) ql2.I0(listO)).iterator();
                            if (it.hasNext()) {
                                next = it.next();
                                if (it.hasNext()) {
                                    float f21 = ((l06) next).a;
                                    do {
                                        Object next2 = it.next();
                                        float f22 = ((l06) next2).a;
                                        if (Float.compare(f21, f22) < 0) {
                                            next = next2;
                                            f21 = f22;
                                        }
                                    } while (it.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            k06Var = (l06) next;
                            if (k06Var == null) {
                                if ((w06Var5.b || !w06Var5.a.isEmpty()) && w06Var5.b() != null) {
                                    n06Var4 = n06Var2;
                                }
                                k06Var = new k06(n06Var4);
                            }
                        } else {
                            k06Var = new k06(n06Var4);
                        }
                        iz5VarW = iz5VarW;
                        j12 = j12;
                    }
                    k06Var2 = k06Var;
                }
                long j13 = c96Var.u0;
                long j14 = c96Var.t0;
                sad sadVar6 = sadVar;
                float f23 = sadVar6.b;
                iz5 iz5Var = iz5VarW;
                j = j12;
                sadVar2 = sadVar6;
                uadVar2 = uadVar;
                j06 j06Var2 = new j06(uadVar2, fFloatValue2, j13, j14, iz5Var, f23, z2);
                iz5VarW = iz5Var;
                z16 = z2;
                this.F = j06Var2;
                this.G = k06Var2;
                m06Var2 = k06Var2;
                if (!(m06Var2 instanceof l06)) {
                    t();
                    pe8VarJ = J(m06Var2, null);
                } else if (z) {
                    pe8VarJ = J(m06Var2, null);
                } else {
                    j2 = c96Var.u0;
                    j3 = c96Var.v0;
                    jI = p86Var.q.q.i();
                    l06Var = (l06) m06Var2;
                    f2 = l06Var.a;
                    jy5Var = this.f0;
                    n06Var3 = n06Var2;
                    if (jy5Var == null) {
                        jy5 jy5VarW2 = s06.w0(new jy5(f2, ysf.d(f2, j2), rma.j(f2, j3), ysf.d(f2, jI)));
                        this.f0 = jy5VarW2;
                        this.g0 = j2;
                        this.h0 = j3;
                        this.i0 = jI;
                        this.j0 = f2;
                        jy5Var = jy5VarW2;
                    } else {
                        if (ysf.a(this.g0, j2)) {
                            jy5Var = null;
                        } else {
                            jy5Var = null;
                        }
                        if (jy5Var == null) {
                            jy5 jy5VarW3 = s06.w0(new jy5(f2, ysf.d(f2, j2), rma.j(f2, j3), ysf.d(f2, jI)));
                            this.f0 = jy5VarW3;
                            this.g0 = j2;
                            this.h0 = j3;
                            this.i0 = jI;
                            this.j0 = f2;
                            jy5Var = jy5VarW3;
                        }
                    }
                    vxVar = this.D;
                    if (vxVar == null) {
                        if (vxVar != null) {
                            uadVar3 = (uad) vxVar.b;
                            jy5Var2 = (jy5) vxVar.c;
                            sadVar3 = (sad) vxVar.d;
                        } else {
                            uadVar3 = null;
                            jy5Var2 = null;
                            sadVar3 = null;
                        }
                        vz5Var = this.E;
                        if (vxVar != null) {
                            vz5Var = null;
                        } else {
                            vz5Var = null;
                        }
                        if (uadVar3 != null) {
                            p06VarO = s06.o(uadVar2, jy5Var);
                        } else {
                            p06VarO = s06.o(uadVar2, jy5Var);
                        }
                        mb3Var = p06VarO.x;
                        jy5Var3 = p06VarO.a;
                        if (jy5Var2 == null) {
                            jz5VarA = sadVar2.a(jy5Var);
                        } else {
                            jz5VarA = sadVar2.a(jy5Var);
                        }
                        f3 = uadVar2.l;
                        long jL10 = d26.L(c96Var.t0);
                        j4 = jy5Var3.c;
                        j5 = jy5Var3.a;
                        uadVar4 = uadVar2;
                        jy5Var4 = jy5Var;
                        j6 = p06VarO.e;
                        f4 = p06VarO.d;
                        f5 = p06VarO.A;
                        sadVar4 = sadVar2;
                        float f110 = p06VarO.t;
                        float f111 = p06VarO.o;
                        float f112 = p06VarO.B;
                        float f113 = p06VarO.m;
                        float f114 = p06VarO.c;
                        float f115 = p06VarO.b;
                        float f116 = p06VarO.k;
                        f6 = p06VarO.f;
                        float f117 = p06VarO.z;
                        float f24 = p06VarO.j;
                        jz5VarA.getClass();
                        iz5VarW.getClass();
                        z3 = iz5VarW.b;
                        if (iz5VarW == s06.a) {
                            j7 = j5;
                            k3bVar = new k3b(new jz5(Math.max(Float.intBitsToFloat((int) ((j7 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j7 & 2147483647L))), 1.0f, 1.0f, 0.0f, rma.i(jy5Var3.b, qt.w(j4))), Float.valueOf(Math.max(Float.intBitsToFloat((int) ((j7 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j7 & 2147483647L))) / ysf.b(j4)));
                        } else {
                            j7 = j5;
                            k3bVar = new k3b(jz5VarA, Float.valueOf(f8));
                        }
                        jz5 jz5Var2 = (jz5) k3bVar.q;
                        fFloatValue = ((Number) k3bVar.t).floatValue();
                        if (z3) {
                            jL = 0;
                        } else {
                            jL = zsk.l(p06VarO, fFloatValue, iz5VarW);
                        }
                        if (((int) (jL >> 32)) > 0) {
                            vz5Var2 = vz5Var;
                            if (((int) (jL & 4294967295L)) > 0) {
                            }
                            a57Var = new a57(jL10);
                            if (!bki.W(f3)) {
                                a57Var = null;
                            }
                            if (f6 > 0.0f) {
                                z5 = z4;
                                hy5VarI = null;
                            } else {
                                z5 = z4;
                                hy5VarI = null;
                            }
                            if (vz5Var2 != null) {
                                p06Var4 = vz5Var2.a;
                                if (!p06Var4.a.equals(jy5Var3)) {
                                    jy5Var5 = jy5Var3;
                                    j8 = jL;
                                    a57Var2 = a57Var;
                                    sz5 sz5Var9 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                    mb3Var = mb3Var;
                                    sz5Var = sz5Var9;
                                } else {
                                    jy5Var5 = jy5Var3;
                                    j8 = jL;
                                    a57Var2 = a57Var;
                                    sz5 sz5Var10 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                    mb3Var = mb3Var;
                                    sz5Var = sz5Var10;
                                }
                            } else {
                                jy5Var5 = jy5Var3;
                                j8 = jL;
                                a57Var2 = a57Var;
                                sz5 sz5Var11 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                mb3Var = mb3Var;
                                sz5Var = sz5Var11;
                            }
                            jy5Var6 = jy5Var5;
                            if (vz5Var2 != null) {
                                p06Var3 = vz5Var2.a;
                                if (!p06Var3.a.equals(jy5Var6)) {
                                    i06VarE = s06.e(p06VarO, f5);
                                } else {
                                    i06VarE = s06.e(p06VarO, f5);
                                }
                            } else {
                                i06VarE = s06.e(p06VarO, f5);
                            }
                            i06Var = i06VarE;
                            if (vz5Var2 != null) {
                                p06Var2 = vz5Var2.a;
                                if (!p06Var2.a.equals(jy5Var6)) {
                                    jy5Var7 = jy5Var6;
                                    sz5Var2 = sz5Var;
                                    z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                    if (s06.T(f4, j6)) {
                                        f7 = f6;
                                        z06Var2 = z06Var;
                                    } else {
                                        f7 = f6;
                                        z06Var2 = null;
                                    }
                                } else {
                                    jy5Var7 = jy5Var6;
                                    sz5Var2 = sz5Var;
                                    z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                    if (s06.T(f4, j6)) {
                                        f7 = f6;
                                        z06Var2 = z06Var;
                                    } else {
                                        f7 = f6;
                                        z06Var2 = null;
                                    }
                                }
                            } else {
                                jy5Var7 = jy5Var6;
                                sz5Var2 = sz5Var;
                                z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                if (s06.T(f4, j6)) {
                                    f7 = f6;
                                    z06Var2 = z06Var;
                                } else {
                                    f7 = f6;
                                    z06Var2 = null;
                                }
                            }
                            if (vz5Var2 != null) {
                                p06Var = vz5Var2.a;
                                hy5Var = vz5Var2.h;
                                j9 = j7;
                                if (!ysf.a(p06Var.a.a, j9)) {
                                    if (hy5Var != null) {
                                        boolValueOf = Boolean.valueOf(hy5Var.a.d);
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (hy5VarI != null) {
                                        boolValueOf2 = Boolean.valueOf(hy5VarI.a.d);
                                    } else {
                                        boolValueOf2 = null;
                                    }
                                    if (!e77.i(boolValueOf, boolValueOf2)) {
                                        if (hy5Var != null) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        if (hy5VarI != null) {
                                            z10 = false;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z9 != z10) {
                                            if (vz5Var2.j != null) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            if (i06Var != null) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z11 != z12) {
                                                if (vz5Var2.k != null) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                if (z06Var2 != null) {
                                                    z14 = true;
                                                } else {
                                                    z14 = false;
                                                }
                                                if (z13 != z14) {
                                                }
                                            }
                                        }
                                    }
                                }
                                vz5Var3 = new vz5(p06VarO, jz5Var2, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                                if (z2) {
                                    long jL11 = d26.L(j9);
                                    if (z06Var2 != null) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    vz5Var3 = vz5.a(vz5Var3, s06.m(jL11, z8, j11, iz5VarW.b), 1967);
                                }
                                w06Var = vz5Var3.e;
                                if (w06Var.a()) {
                                    m06 k06Var7 = new k06(n06Var3);
                                    this.G = k06Var7;
                                    t();
                                    pe8VarJ = J(k06Var7, null);
                                } else {
                                    l06Var2 = l06Var;
                                    if (!e77.i(l06Var2.b, w06Var)) {
                                        l06 l06Var7 = new l06(l06Var2.a, w06Var);
                                        this.G = l06Var7;
                                        l06Var2 = l06Var7;
                                    }
                                    w06Var2 = l06Var2.b;
                                    if (w06Var != w06Var2) {
                                        vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                    }
                                    vx vxVar6 = new vx();
                                    vxVar6.b = uadVar4;
                                    vxVar6.c = jy5Var4;
                                    vxVar6.d = sadVar4;
                                    vxVar6.e = iz5VarW;
                                    vxVar6.a = z2;
                                    this.D = vxVar6;
                                    this.E = vz5Var3;
                                    pe8VarJ = J(l06Var2, vz5Var3);
                                }
                            } else {
                                j9 = j7;
                            }
                            j10 = j8;
                            long jL12 = d26.L(j9);
                            if (z06Var2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z5) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            j11 = j10;
                            a57 a57Var6 = a57Var2;
                            w06VarN = s06.n(jL12, z6, j11, z7, a57Var6);
                            a57Var2 = a57Var6;
                            vz5Var3 = new vz5(p06VarO, jz5Var2, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                            if (z2) {
                                long jL13 = d26.L(j9);
                                if (z06Var2 != null) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                vz5Var3 = vz5.a(vz5Var3, s06.m(jL13, z8, j11, iz5VarW.b), 1967);
                            }
                            w06Var = vz5Var3.e;
                            if (w06Var.a()) {
                                m06 k06Var8 = new k06(n06Var3);
                                this.G = k06Var8;
                                t();
                                pe8VarJ = J(k06Var8, null);
                            } else {
                                l06Var2 = l06Var;
                                if (!e77.i(l06Var2.b, w06Var)) {
                                    l06 l06Var8 = new l06(l06Var2.a, w06Var);
                                    this.G = l06Var8;
                                    l06Var2 = l06Var8;
                                }
                                w06Var2 = l06Var2.b;
                                if (w06Var != w06Var2) {
                                    vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                }
                                vx vxVar7 = new vx();
                                vxVar7.b = uadVar4;
                                vxVar7.c = jy5Var4;
                                vxVar7.d = sadVar4;
                                vxVar7.e = iz5VarW;
                                vxVar7.a = z2;
                                this.D = vxVar7;
                                this.E = vz5Var3;
                                pe8VarJ = J(l06Var2, vz5Var3);
                            }
                        } else {
                            vz5Var2 = vz5Var;
                        }
                        a57Var = new a57(jL10);
                        if (!bki.W(f3)) {
                            a57Var = null;
                        }
                        if (f6 > 0.0f) {
                            z5 = z4;
                            hy5VarI = null;
                        } else {
                            z5 = z4;
                            hy5VarI = null;
                        }
                        if (vz5Var2 != null) {
                            p06Var4 = vz5Var2.a;
                            if (!p06Var4.a.equals(jy5Var3)) {
                                jy5Var5 = jy5Var3;
                                j8 = jL;
                                a57Var2 = a57Var;
                                sz5 sz5Var12 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                mb3Var = mb3Var;
                                sz5Var = sz5Var12;
                            } else {
                                jy5Var5 = jy5Var3;
                                j8 = jL;
                                a57Var2 = a57Var;
                                sz5 sz5Var13 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                mb3Var = mb3Var;
                                sz5Var = sz5Var13;
                            }
                        } else {
                            jy5Var5 = jy5Var3;
                            j8 = jL;
                            a57Var2 = a57Var;
                            sz5 sz5Var14 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                            mb3Var = mb3Var;
                            sz5Var = sz5Var14;
                        }
                        jy5Var6 = jy5Var5;
                        if (vz5Var2 != null) {
                            p06Var3 = vz5Var2.a;
                            if (!p06Var3.a.equals(jy5Var6)) {
                                i06VarE = s06.e(p06VarO, f5);
                            } else {
                                i06VarE = s06.e(p06VarO, f5);
                            }
                        } else {
                            i06VarE = s06.e(p06VarO, f5);
                        }
                        i06Var = i06VarE;
                        if (vz5Var2 != null) {
                            p06Var2 = vz5Var2.a;
                            if (!p06Var2.a.equals(jy5Var6)) {
                                jy5Var7 = jy5Var6;
                                sz5Var2 = sz5Var;
                                z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                if (s06.T(f4, j6)) {
                                    f7 = f6;
                                    z06Var2 = z06Var;
                                } else {
                                    f7 = f6;
                                    z06Var2 = null;
                                }
                            } else {
                                jy5Var7 = jy5Var6;
                                sz5Var2 = sz5Var;
                                z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                if (s06.T(f4, j6)) {
                                    f7 = f6;
                                    z06Var2 = z06Var;
                                } else {
                                    f7 = f6;
                                    z06Var2 = null;
                                }
                            }
                        } else {
                            jy5Var7 = jy5Var6;
                            sz5Var2 = sz5Var;
                            z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                            if (s06.T(f4, j6)) {
                                f7 = f6;
                                z06Var2 = z06Var;
                            } else {
                                f7 = f6;
                                z06Var2 = null;
                            }
                        }
                        if (vz5Var2 != null) {
                            p06Var = vz5Var2.a;
                            hy5Var = vz5Var2.h;
                            j9 = j7;
                            if (!ysf.a(p06Var.a.a, j9)) {
                                if (hy5Var != null) {
                                    boolValueOf = Boolean.valueOf(hy5Var.a.d);
                                } else {
                                    boolValueOf = null;
                                }
                                if (hy5VarI != null) {
                                    boolValueOf2 = Boolean.valueOf(hy5VarI.a.d);
                                } else {
                                    boolValueOf2 = null;
                                }
                                if (!e77.i(boolValueOf, boolValueOf2)) {
                                    if (hy5Var != null) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    if (hy5VarI != null) {
                                        z10 = false;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z9 != z10) {
                                        if (vz5Var2.j != null) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        if (i06Var != null) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        if (z11 != z12) {
                                            if (vz5Var2.k != null) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (z06Var2 != null) {
                                                z14 = true;
                                            } else {
                                                z14 = false;
                                            }
                                            if (z13 != z14) {
                                            }
                                        }
                                    }
                                }
                            }
                            vz5Var3 = new vz5(p06VarO, jz5Var2, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                            if (z2) {
                                long jL14 = d26.L(j9);
                                if (z06Var2 != null) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                vz5Var3 = vz5.a(vz5Var3, s06.m(jL14, z8, j11, iz5VarW.b), 1967);
                            }
                            w06Var = vz5Var3.e;
                            if (w06Var.a()) {
                                m06 k06Var9 = new k06(n06Var3);
                                this.G = k06Var9;
                                t();
                                pe8VarJ = J(k06Var9, null);
                            } else {
                                l06Var2 = l06Var;
                                if (!e77.i(l06Var2.b, w06Var)) {
                                    l06 l06Var9 = new l06(l06Var2.a, w06Var);
                                    this.G = l06Var9;
                                    l06Var2 = l06Var9;
                                }
                                w06Var2 = l06Var2.b;
                                if (w06Var != w06Var2) {
                                    vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                }
                                vx vxVar8 = new vx();
                                vxVar8.b = uadVar4;
                                vxVar8.c = jy5Var4;
                                vxVar8.d = sadVar4;
                                vxVar8.e = iz5VarW;
                                vxVar8.a = z2;
                                this.D = vxVar8;
                                this.E = vz5Var3;
                                pe8VarJ = J(l06Var2, vz5Var3);
                            }
                        } else {
                            j9 = j7;
                        }
                        j10 = j8;
                        long jL15 = d26.L(j9);
                        if (z06Var2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z5) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        j11 = j10;
                        a57 a57Var7 = a57Var2;
                        w06VarN = s06.n(jL15, z6, j11, z7, a57Var7);
                        a57Var2 = a57Var7;
                        vz5Var3 = new vz5(p06VarO, jz5Var2, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                        if (z2) {
                            long jL16 = d26.L(j9);
                            if (z06Var2 != null) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            vz5Var3 = vz5.a(vz5Var3, s06.m(jL16, z8, j11, iz5VarW.b), 1967);
                        }
                        w06Var = vz5Var3.e;
                        if (w06Var.a()) {
                            m06 k06Var10 = new k06(n06Var3);
                            this.G = k06Var10;
                            t();
                            pe8VarJ = J(k06Var10, null);
                        } else {
                            l06Var2 = l06Var;
                            if (!e77.i(l06Var2.b, w06Var)) {
                                l06 l06Var10 = new l06(l06Var2.a, w06Var);
                                this.G = l06Var10;
                                l06Var2 = l06Var10;
                            }
                            w06Var2 = l06Var2.b;
                            if (w06Var != w06Var2) {
                                vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                            }
                            vx vxVar9 = new vx();
                            vxVar9.b = uadVar4;
                            vxVar9.c = jy5Var4;
                            vxVar9.d = sadVar4;
                            vxVar9.e = iz5VarW;
                            vxVar9.a = z2;
                            this.D = vxVar9;
                            this.E = vz5Var3;
                            pe8VarJ = J(l06Var2, vz5Var3);
                        }
                    } else {
                        if (vxVar != null) {
                            uadVar3 = (uad) vxVar.b;
                            jy5Var2 = (jy5) vxVar.c;
                            sadVar3 = (sad) vxVar.d;
                        } else {
                            uadVar3 = null;
                            jy5Var2 = null;
                            sadVar3 = null;
                        }
                        vz5Var = this.E;
                        if (vxVar != null) {
                            vz5Var = null;
                        } else {
                            vz5Var = null;
                        }
                        if (uadVar3 != null) {
                            p06VarO = s06.o(uadVar2, jy5Var);
                        } else {
                            p06VarO = s06.o(uadVar2, jy5Var);
                        }
                        mb3Var = p06VarO.x;
                        jy5Var3 = p06VarO.a;
                        if (jy5Var2 == null) {
                            jz5VarA = sadVar2.a(jy5Var);
                        } else {
                            jz5VarA = sadVar2.a(jy5Var);
                        }
                        f3 = uadVar2.l;
                        long jL17 = d26.L(c96Var.t0);
                        j4 = jy5Var3.c;
                        j5 = jy5Var3.a;
                        uadVar4 = uadVar2;
                        jy5Var4 = jy5Var;
                        j6 = p06VarO.e;
                        f4 = p06VarO.d;
                        f5 = p06VarO.A;
                        sadVar4 = sadVar2;
                        float f118 = p06VarO.t;
                        float f119 = p06VarO.o;
                        float f1110 = p06VarO.B;
                        float f1111 = p06VarO.m;
                        float f1112 = p06VarO.c;
                        float f1113 = p06VarO.b;
                        float f1114 = p06VarO.k;
                        f6 = p06VarO.f;
                        float f1115 = p06VarO.z;
                        float f25 = p06VarO.j;
                        jz5VarA.getClass();
                        iz5VarW.getClass();
                        z3 = iz5VarW.b;
                        if (iz5VarW == s06.a) {
                            j7 = j5;
                            k3bVar = new k3b(new jz5(Math.max(Float.intBitsToFloat((int) ((j7 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j7 & 2147483647L))), 1.0f, 1.0f, 0.0f, rma.i(jy5Var3.b, qt.w(j4))), Float.valueOf(Math.max(Float.intBitsToFloat((int) ((j7 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j7 & 2147483647L))) / ysf.b(j4)));
                        } else {
                            j7 = j5;
                            k3bVar = new k3b(jz5VarA, Float.valueOf(f8));
                        }
                        jz5 jz5Var3 = (jz5) k3bVar.q;
                        fFloatValue = ((Number) k3bVar.t).floatValue();
                        if (z3) {
                            jL = 0;
                        } else {
                            jL = zsk.l(p06VarO, fFloatValue, iz5VarW);
                        }
                        if (((int) (jL >> 32)) > 0) {
                            vz5Var2 = vz5Var;
                            if (((int) (jL & 4294967295L)) > 0) {
                            }
                            a57Var = new a57(jL17);
                            if (!bki.W(f3)) {
                                a57Var = null;
                            }
                            if (f6 > 0.0f) {
                                z5 = z4;
                                hy5VarI = null;
                            } else {
                                z5 = z4;
                                hy5VarI = null;
                            }
                            if (vz5Var2 != null) {
                                p06Var4 = vz5Var2.a;
                                if (!p06Var4.a.equals(jy5Var3)) {
                                    jy5Var5 = jy5Var3;
                                    j8 = jL;
                                    a57Var2 = a57Var;
                                    sz5 sz5Var15 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                    mb3Var = mb3Var;
                                    sz5Var = sz5Var15;
                                } else {
                                    jy5Var5 = jy5Var3;
                                    j8 = jL;
                                    a57Var2 = a57Var;
                                    sz5 sz5Var16 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                    mb3Var = mb3Var;
                                    sz5Var = sz5Var16;
                                }
                            } else {
                                jy5Var5 = jy5Var3;
                                j8 = jL;
                                a57Var2 = a57Var;
                                sz5 sz5Var17 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                mb3Var = mb3Var;
                                sz5Var = sz5Var17;
                            }
                            jy5Var6 = jy5Var5;
                            if (vz5Var2 != null) {
                                p06Var3 = vz5Var2.a;
                                if (!p06Var3.a.equals(jy5Var6)) {
                                    i06VarE = s06.e(p06VarO, f5);
                                } else {
                                    i06VarE = s06.e(p06VarO, f5);
                                }
                            } else {
                                i06VarE = s06.e(p06VarO, f5);
                            }
                            i06Var = i06VarE;
                            if (vz5Var2 != null) {
                                p06Var2 = vz5Var2.a;
                                if (!p06Var2.a.equals(jy5Var6)) {
                                    jy5Var7 = jy5Var6;
                                    sz5Var2 = sz5Var;
                                    z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                    if (s06.T(f4, j6)) {
                                        f7 = f6;
                                        z06Var2 = z06Var;
                                    } else {
                                        f7 = f6;
                                        z06Var2 = null;
                                    }
                                } else {
                                    jy5Var7 = jy5Var6;
                                    sz5Var2 = sz5Var;
                                    z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                    if (s06.T(f4, j6)) {
                                        f7 = f6;
                                        z06Var2 = z06Var;
                                    } else {
                                        f7 = f6;
                                        z06Var2 = null;
                                    }
                                }
                            } else {
                                jy5Var7 = jy5Var6;
                                sz5Var2 = sz5Var;
                                z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                if (s06.T(f4, j6)) {
                                    f7 = f6;
                                    z06Var2 = z06Var;
                                } else {
                                    f7 = f6;
                                    z06Var2 = null;
                                }
                            }
                            if (vz5Var2 != null) {
                                p06Var = vz5Var2.a;
                                hy5Var = vz5Var2.h;
                                j9 = j7;
                                if (!ysf.a(p06Var.a.a, j9)) {
                                    if (hy5Var != null) {
                                        boolValueOf = Boolean.valueOf(hy5Var.a.d);
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (hy5VarI != null) {
                                        boolValueOf2 = Boolean.valueOf(hy5VarI.a.d);
                                    } else {
                                        boolValueOf2 = null;
                                    }
                                    if (!e77.i(boolValueOf, boolValueOf2)) {
                                        if (hy5Var != null) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        if (hy5VarI != null) {
                                            z10 = false;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z9 != z10) {
                                            if (vz5Var2.j != null) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            if (i06Var != null) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z11 != z12) {
                                                if (vz5Var2.k != null) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                if (z06Var2 != null) {
                                                    z14 = true;
                                                } else {
                                                    z14 = false;
                                                }
                                                if (z13 != z14) {
                                                }
                                            }
                                        }
                                    }
                                }
                                vz5Var3 = new vz5(p06VarO, jz5Var3, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                                if (z2) {
                                    long jL18 = d26.L(j9);
                                    if (z06Var2 != null) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    vz5Var3 = vz5.a(vz5Var3, s06.m(jL18, z8, j11, iz5VarW.b), 1967);
                                }
                                w06Var = vz5Var3.e;
                                if (w06Var.a()) {
                                    m06 k06Var11 = new k06(n06Var3);
                                    this.G = k06Var11;
                                    t();
                                    pe8VarJ = J(k06Var11, null);
                                } else {
                                    l06Var2 = l06Var;
                                    if (!e77.i(l06Var2.b, w06Var)) {
                                        l06 l06Var11 = new l06(l06Var2.a, w06Var);
                                        this.G = l06Var11;
                                        l06Var2 = l06Var11;
                                    }
                                    w06Var2 = l06Var2.b;
                                    if (w06Var != w06Var2) {
                                        vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                    }
                                    vx vxVar10 = new vx();
                                    vxVar10.b = uadVar4;
                                    vxVar10.c = jy5Var4;
                                    vxVar10.d = sadVar4;
                                    vxVar10.e = iz5VarW;
                                    vxVar10.a = z2;
                                    this.D = vxVar10;
                                    this.E = vz5Var3;
                                    pe8VarJ = J(l06Var2, vz5Var3);
                                }
                            } else {
                                j9 = j7;
                            }
                            j10 = j8;
                            long jL19 = d26.L(j9);
                            if (z06Var2 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z5) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            j11 = j10;
                            a57 a57Var8 = a57Var2;
                            w06VarN = s06.n(jL19, z6, j11, z7, a57Var8);
                            a57Var2 = a57Var8;
                            vz5Var3 = new vz5(p06VarO, jz5Var3, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                            if (z2) {
                                long jL110 = d26.L(j9);
                                if (z06Var2 != null) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                vz5Var3 = vz5.a(vz5Var3, s06.m(jL110, z8, j11, iz5VarW.b), 1967);
                            }
                            w06Var = vz5Var3.e;
                            if (w06Var.a()) {
                                m06 k06Var12 = new k06(n06Var3);
                                this.G = k06Var12;
                                t();
                                pe8VarJ = J(k06Var12, null);
                            } else {
                                l06Var2 = l06Var;
                                if (!e77.i(l06Var2.b, w06Var)) {
                                    l06 l06Var12 = new l06(l06Var2.a, w06Var);
                                    this.G = l06Var12;
                                    l06Var2 = l06Var12;
                                }
                                w06Var2 = l06Var2.b;
                                if (w06Var != w06Var2) {
                                    vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                }
                                vx vxVar11 = new vx();
                                vxVar11.b = uadVar4;
                                vxVar11.c = jy5Var4;
                                vxVar11.d = sadVar4;
                                vxVar11.e = iz5VarW;
                                vxVar11.a = z2;
                                this.D = vxVar11;
                                this.E = vz5Var3;
                                pe8VarJ = J(l06Var2, vz5Var3);
                            }
                        } else {
                            vz5Var2 = vz5Var;
                        }
                        a57Var = new a57(jL17);
                        if (!bki.W(f3)) {
                            a57Var = null;
                        }
                        if (f6 > 0.0f) {
                            z5 = z4;
                            hy5VarI = null;
                        } else {
                            z5 = z4;
                            hy5VarI = null;
                        }
                        if (vz5Var2 != null) {
                            p06Var4 = vz5Var2.a;
                            if (!p06Var4.a.equals(jy5Var3)) {
                                jy5Var5 = jy5Var3;
                                j8 = jL;
                                a57Var2 = a57Var;
                                sz5 sz5Var18 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                mb3Var = mb3Var;
                                sz5Var = sz5Var18;
                            } else {
                                jy5Var5 = jy5Var3;
                                j8 = jL;
                                a57Var2 = a57Var;
                                sz5 sz5Var19 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                                mb3Var = mb3Var;
                                sz5Var = sz5Var19;
                            }
                        } else {
                            jy5Var5 = jy5Var3;
                            j8 = jL;
                            a57Var2 = a57Var;
                            sz5 sz5Var110 = new sz5(jy5Var5, p06VarO.b, p06VarO.c, p06VarO.g, p06VarO.i, p06VarO.j, p06VarO.m, p06VarO.n, p06VarO.o, p06VarO.p, p06VarO.q, p06VarO.r, p06VarO.s, p06VarO.t, p06VarO.u, p06VarO.w, mb3Var, p06VarO.z, p06VarO.B);
                            mb3Var = mb3Var;
                            sz5Var = sz5Var110;
                        }
                        jy5Var6 = jy5Var5;
                        if (vz5Var2 != null) {
                            p06Var3 = vz5Var2.a;
                            if (!p06Var3.a.equals(jy5Var6)) {
                                i06VarE = s06.e(p06VarO, f5);
                            } else {
                                i06VarE = s06.e(p06VarO, f5);
                            }
                        } else {
                            i06VarE = s06.e(p06VarO, f5);
                        }
                        i06Var = i06VarE;
                        if (vz5Var2 != null) {
                            p06Var2 = vz5Var2.a;
                            if (!p06Var2.a.equals(jy5Var6)) {
                                jy5Var7 = jy5Var6;
                                sz5Var2 = sz5Var;
                                z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                if (s06.T(f4, j6)) {
                                    f7 = f6;
                                    z06Var2 = z06Var;
                                } else {
                                    f7 = f6;
                                    z06Var2 = null;
                                }
                            } else {
                                jy5Var7 = jy5Var6;
                                sz5Var2 = sz5Var;
                                z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                                if (s06.T(f4, j6)) {
                                    f7 = f6;
                                    z06Var2 = z06Var;
                                } else {
                                    f7 = f6;
                                    z06Var2 = null;
                                }
                            }
                        } else {
                            jy5Var7 = jy5Var6;
                            sz5Var2 = sz5Var;
                            z06Var = new z06(jy5Var7, p06VarO.d, p06VarO.e, p06VarO.v, p06VarO.j, mb3Var, p06VarO.y, p06VarO.z);
                            if (s06.T(f4, j6)) {
                                f7 = f6;
                                z06Var2 = z06Var;
                            } else {
                                f7 = f6;
                                z06Var2 = null;
                            }
                        }
                        if (vz5Var2 != null) {
                            p06Var = vz5Var2.a;
                            hy5Var = vz5Var2.h;
                            j9 = j7;
                            if (!ysf.a(p06Var.a.a, j9)) {
                                if (hy5Var != null) {
                                    boolValueOf = Boolean.valueOf(hy5Var.a.d);
                                } else {
                                    boolValueOf = null;
                                }
                                if (hy5VarI != null) {
                                    boolValueOf2 = Boolean.valueOf(hy5VarI.a.d);
                                } else {
                                    boolValueOf2 = null;
                                }
                                if (!e77.i(boolValueOf, boolValueOf2)) {
                                    if (hy5Var != null) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    if (hy5VarI != null) {
                                        z10 = false;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z9 != z10) {
                                        if (vz5Var2.j != null) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        if (i06Var != null) {
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        if (z11 != z12) {
                                            if (vz5Var2.k != null) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (z06Var2 != null) {
                                                z14 = true;
                                            } else {
                                                z14 = false;
                                            }
                                            if (z13 != z14) {
                                            }
                                        }
                                    }
                                }
                            }
                            vz5Var3 = new vz5(p06VarO, jz5Var3, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                            if (z2) {
                                long jL111 = d26.L(j9);
                                if (z06Var2 != null) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                vz5Var3 = vz5.a(vz5Var3, s06.m(jL111, z8, j11, iz5VarW.b), 1967);
                            }
                            w06Var = vz5Var3.e;
                            if (w06Var.a()) {
                                m06 k06Var13 = new k06(n06Var3);
                                this.G = k06Var13;
                                t();
                                pe8VarJ = J(k06Var13, null);
                            } else {
                                l06Var2 = l06Var;
                                if (!e77.i(l06Var2.b, w06Var)) {
                                    l06 l06Var13 = new l06(l06Var2.a, w06Var);
                                    this.G = l06Var13;
                                    l06Var2 = l06Var13;
                                }
                                w06Var2 = l06Var2.b;
                                if (w06Var != w06Var2) {
                                    vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                                }
                                vx vxVar12 = new vx();
                                vxVar12.b = uadVar4;
                                vxVar12.c = jy5Var4;
                                vxVar12.d = sadVar4;
                                vxVar12.e = iz5VarW;
                                vxVar12.a = z2;
                                this.D = vxVar12;
                                this.E = vz5Var3;
                                pe8VarJ = J(l06Var2, vz5Var3);
                            }
                        } else {
                            j9 = j7;
                        }
                        j10 = j8;
                        long jL112 = d26.L(j9);
                        if (z06Var2 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z5) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        j11 = j10;
                        a57 a57Var9 = a57Var2;
                        w06VarN = s06.n(jL112, z6, j11, z7, a57Var9);
                        a57Var2 = a57Var9;
                        vz5Var3 = new vz5(p06VarO, jz5Var3, iz5VarW, j11, w06VarN, f3, a57Var2, hy5VarI, sz5Var2, i06Var, z06Var2);
                        if (z2) {
                            long jL113 = d26.L(j9);
                            if (z06Var2 != null) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            vz5Var3 = vz5.a(vz5Var3, s06.m(jL113, z8, j11, iz5VarW.b), 1967);
                        }
                        w06Var = vz5Var3.e;
                        if (w06Var.a()) {
                            m06 k06Var14 = new k06(n06Var3);
                            this.G = k06Var14;
                            t();
                            pe8VarJ = J(k06Var14, null);
                        } else {
                            l06Var2 = l06Var;
                            if (!e77.i(l06Var2.b, w06Var)) {
                                l06 l06Var14 = new l06(l06Var2.a, w06Var);
                                this.G = l06Var14;
                                l06Var2 = l06Var14;
                            }
                            w06Var2 = l06Var2.b;
                            if (w06Var != w06Var2) {
                                vz5Var3 = vz5.a(vz5Var3, w06Var2, 2031);
                            }
                            vx vxVar13 = new vx();
                            vxVar13.b = uadVar4;
                            vxVar13.c = jy5Var4;
                            vxVar13.d = sadVar4;
                            vxVar13.e = iz5VarW;
                            vxVar13.a = z2;
                            this.D = vxVar13;
                            this.E = vz5Var3;
                            pe8VarJ = J(l06Var2, vz5Var3);
                        }
                    }
                }
            }
        } else {
            m06Var = m06Var3;
            t();
            pe8VarJ = J(new k06(n06Var4), null);
        }
        this.B = (m06) pe8VarJ.q;
        this.C = (vz5) pe8VarJ.t;
        if (m06Var.getClass() != ((m06) pe8VarJ.q).getClass()) {
            this.y = true;
        }
        if (!m06Var.equals((m06) pe8VarJ.q)) {
            m06 m06Var4 = (m06) pe8VarJ.q;
            if (!(m06Var4 instanceof k06) && !(m06Var4 instanceof l06)) {
                qp3.c();
                return null;
            }
        }
        return (m06) pe8VarJ.q;
    }

    public final void C(uad uadVar) {
        w86 w86Var;
        lz5 lz5Var = this.v;
        if (lz5Var == null || (w86Var = this.u) == null) {
            return;
        }
        p96 p96Var = this.I;
        if (!(p96Var instanceof o96)) {
            if (!e77.i(p96Var, m96.b)) {
                qp3.c();
                return;
            } else {
                p96.a.getClass();
                n96.b.getClass();
            }
        }
        xw2 xw2Var = w86Var.a.e0;
        j96 j96Var = lz5Var.a;
        eh7 eh7Var = (eh7) w86Var.a(x13.j);
        uadVar.getClass();
        eh7Var.getClass();
        r16 r16Var = this.p;
        qz5 qz5Var = new qz5(j96Var, r16Var.b, uadVar.a, uadVar.j, uadVar.b, uadVar.q, uadVar.c, uadVar.g, uadVar.d, uadVar.i, uadVar.k, uadVar.m, uadVar.n, uadVar.o, uadVar.p, uadVar.r, r16Var.i, eh7Var, uadVar.l);
        float f = this.g.c;
        xw2Var.getClass();
        lz5Var.c = this;
        lz5Var.d = xw2Var;
        if (!e77.i(lz5Var.e, uadVar) || !e77.i(lz5Var.f, qz5Var) || lz5Var.i != f || !e77.i(lz5Var.g, this.p.a) || lz5Var.h != this.p.m) {
            lz5Var.e = uadVar;
            lz5Var.f = qz5Var;
            lz5Var.i = f;
            r16 r16Var2 = this.p;
            lz5Var.g = r16Var2.a;
            lz5Var.h = r16Var2.m;
        }
        nz5 nz5Var = lz5Var.b;
        if (nz5Var != null) {
            nz5Var.t1();
        }
    }

    public final boolean D(w86 w86Var) {
        iz5 iz5VarW = w();
        iz5 iz5Var = this.x;
        boolean z = iz5VarW != iz5Var;
        this.x = iz5VarW;
        if (iz5VarW.c != (iz5Var != null ? iz5Var.c : 1.0f)) {
            w86Var.a.J1();
            lz5 lz5Var = this.v;
            if (lz5Var != null) {
                nz5 nz5Var = lz5Var.b;
            }
        }
        qy5 qy5Var = this.w;
        if (qy5Var != null) {
            fz5 fz5Var = this.f;
            if (fz5Var.b == null && fz5Var.a == null && fz5Var.c == null && !qy5Var.c()) {
                qy5Var.b();
                this.w = null;
                w86Var.b();
            }
        }
        return z;
    }

    public final uad E(final p86 p86Var) {
        final h16 h16Var;
        uad uadVarN0;
        c96 c96Var = p86Var.t;
        final w04 w04VarE = p86Var.e();
        final eh7 eh7Var = (eh7) p86Var.a(x13.j);
        uad uadVar = this.P;
        if (uadVar != null) {
            if (!ysf.a(this.Q, c96Var.t0) || !e77.i(this.R, w04VarE) || this.S != eh7Var) {
                uadVar = null;
            }
            if (uadVar != null) {
                return uadVar;
            }
        }
        pzf pzfVar = this.Z;
        if (pzfVar != null) {
            final o1d o1dVar = new o1d();
            h16Var = this;
            pzfVar.d(h16Var.c0, h16Var.e0, new et5() { // from class: d16
                @Override // defpackage.et5
                public final Object b() {
                    o1dVar.q = s06.n0(h16Var, p86Var.t.t0, w04VarE, eh7Var);
                    return woi.a;
                }
            });
            Object obj = o1dVar.q;
            if (obj == null) {
                e77.X("observedStyle");
                throw null;
            }
            uadVarN0 = (uad) obj;
        } else {
            h16Var = this;
            uadVarN0 = s06.n0(h16Var, c96Var.t0, w04VarE, eh7Var);
        }
        h16Var.C(uadVarN0);
        h16Var.P = uadVarN0;
        h16Var.Q = c96Var.t0;
        h16Var.R = w04VarE;
        h16Var.S = eh7Var;
        return uadVarN0;
    }

    public final o86 F(long j, o26 o26Var) {
        long jT;
        if (this.h != o26Var) {
            return o86.d;
        }
        qy5 qy5Var = this.w;
        if (qy5Var != null && (qy5Var.k.c || (e9e.L(qy5Var.h.b()) == 1.0f && e9e.L(qy5Var.i.b()) == 1.0f))) {
            return o86.d;
        }
        qy5 qy5Var2 = this.w;
        az5 az5VarD = qy5Var2 != null ? qy5Var2.d() : bki.b;
        float f = az5VarD.f;
        float f2 = az5VarD.e;
        if ((f2 == 1.0f && f == 1.0f) || !s06.Z(j)) {
            return o86.d;
        }
        int iOrdinal = this.i.ordinal();
        if (iOrdinal == 0) {
            jT = s06.t(az5VarD.a, j);
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            jT = qt.w(j);
        }
        return new o86(f2, f, jT);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    public final void G() {
        e16 j35Var;
        if (this.y) {
            boolean z = (!(this.B instanceof l06) || this.C == null || this.A) ? false : true;
            e16 e16Var = this.u0;
            if (z) {
                if (!(e16Var instanceof uid) || zsk.D(this.O, 4194304)) {
                    j35Var = new uid(this);
                } else {
                    j35Var = this.u0;
                }
            } else if (e16Var instanceof j35) {
                j35Var = this.u0;
            } else {
                j35Var = new j35(this);
            }
            j35Var.getClass();
            if (!j35Var.equals(this.u0)) {
                e16 e16Var2 = this.u0;
                this.u0 = j35Var;
                if (this.s) {
                    e16Var2.a();
                }
            }
            this.y = false;
        }
    }

    public final void H(w86 w86Var) {
        h16 h16Var;
        k3b k3bVar;
        p4g p4gVar;
        fz5 fz5Var = this.f;
        if (fz5Var.b == null && fz5Var.a == null && fz5Var.c == null && this.w == null) {
            return;
        }
        qy5 qy5Var = this.w;
        if (qy5Var == null) {
            h16Var = this;
            qy5Var = new qy5(w86Var, new b0(1, h16Var, h16.class, "onInteractionResponseCompleted", "onInteractionResponseCompleted(Ldev/chrisbanes/haze/glass/GlassInteractionController;)V", 0, (byte) 5));
            h16Var.w = qy5Var;
        } else {
            h16Var = this;
        }
        qy5 qy5Var2 = qy5Var;
        zs9 zs9Var = (zs9) ((da3) w86Var.a.h1()).q.R(xe8.S);
        float fG = zs9Var != null ? zs9Var.G() : 1.0f;
        h06 h06Var = h16Var.j;
        h06Var.getClass();
        int iOrdinal = h06Var.ordinal();
        if (iOrdinal == 0) {
            k3bVar = new k3b(Boolean.valueOf(fG == 0.0f), Boolean.FALSE);
        } else if (iOrdinal == 1) {
            k3bVar = new k3b(Boolean.TRUE, Boolean.FALSE);
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return;
            }
            k3bVar = new k3b(Boolean.FALSE, Boolean.TRUE);
        }
        boolean zBooleanValue = ((Boolean) k3bVar.q).booleanValue();
        boolean zBooleanValue2 = ((Boolean) k3bVar.t).booleanValue();
        fz5 fz5Var2 = h16Var.f;
        id5 id5Var = h16Var.p.v;
        ry5 ry5Var = new ry5(fz5Var2, id5Var, zBooleanValue, zBooleanValue2);
        if (!qy5Var2.C && !ry5Var.equals(qy5Var2.k)) {
            ry5 ry5Var2 = qy5Var2.k;
            qy5Var2.e();
            qy5Var2.k = ry5Var;
            if (!e77.i(ry5Var2.a, fz5Var2)) {
                qy5Var2.E = zsk.V(fz5Var2);
            }
            boolean z = ry5Var2.d != zBooleanValue2;
            boolean zI = e77.i(ry5Var2.b, id5Var);
            fz5 fz5Var3 = ry5Var2.a;
            dz5 dz5Var = qy5Var2.l;
            qy5Var2.g(fz5Var3, fz5Var2, dz5Var, dz5Var, z);
            if ((z || !zI) && (p4gVar = qy5Var2.o) != null && p4gVar.c()) {
                qy5.i(qy5Var2, qy5Var2.m, false, 4);
            }
            if (!ry5Var2.c && zBooleanValue) {
                hz5 hz5VarC = e9e.C(qy5Var2.k.a, qy5Var2.l);
                qy5Var2.e.f(hz5VarC.a);
                qy5Var2.f.f(hz5VarC.b);
                qy5Var2.g.f(hz5VarC.c);
                qy5Var2.h.f(hz5VarC.d);
                qy5Var2.i.f(hz5VarC.e);
                qy5.i(qy5Var2, qy5Var2.m, false, 4);
            }
        }
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            long j = w86Var.a.t0;
            if (!qy5Var2.C) {
                qy5Var2.k(j, null);
            }
            h16Var.D(w86Var);
        } finally {
            xw2.x(syfVarR, syfVarU, gt5VarE);
        }
    }

    public final void I() {
        if (this.q > 0) {
            this.r = true;
            return;
        }
        r16 r16VarB = p16.b(this.n, this.k, this.m);
        r16 r16Var = this.p;
        this.p = r16VarB;
        if (r16Var.u != r16VarB.u) {
            z(2097152);
            z(1048576);
        }
        if (!r16Var.v.equals(r16VarB.v)) {
            z(2097152);
        }
        if (!e77.i(r16Var.b, r16VarB.b)) {
            z(1);
        }
        if (r16Var.c != r16VarB.c) {
            z(2);
        }
        if (!ili.a(r16Var.d, r16VarB.d)) {
            z(64);
        }
        if (r16Var.e != r16VarB.e) {
            z(4);
        }
        if (!r16Var.i.equals(r16VarB.i)) {
            z(128);
        }
        if (r16Var.r != r16VarB.r) {
            z(131072);
        }
        if (r16Var.s != r16VarB.s) {
            z(262144);
        }
        if (!ili.a(r16Var.f, r16VarB.f)) {
            z(8);
        }
        if (!ili.a(r16Var.g, r16VarB.g)) {
            z(16);
        }
        if (!e77.i(r16Var.a, r16VarB.a)) {
            z(512);
        }
        if (r16Var.m != r16VarB.m) {
            z(4096);
        }
        if (r16Var.n != r16VarB.n) {
            z(8192);
        }
        if (r16Var.o != r16VarB.o) {
            z(16384);
        }
        if (r16Var.p != r16VarB.p) {
            z(32768);
        }
        if (!cf4.c(r16Var.h, r16VarB.h)) {
            z(32);
        }
        if (r16Var.q != r16VarB.q) {
            z(65536);
        }
        if (r16Var.k != r16VarB.k) {
            z(1024);
        }
        if (r16Var.j != r16VarB.j) {
            z(256);
        }
        if (r16Var.l != r16VarB.l) {
            z(2048);
        }
    }

    public final pe8 J(m06 m06Var, vz5 vz5Var) {
        pe8 pe8Var = this.r0;
        pe8Var.getClass();
        m06Var.getClass();
        pe8Var.q = m06Var;
        pe8Var.t = vz5Var;
        return pe8Var;
    }

    public final void K() {
        ez5 ez5Var = this.c;
        bz5 bz5Var = ez5Var != null ? ez5Var.b : null;
        this.p.getClass();
        if (e77.i(bz5Var, null)) {
            ez5 ez5Var2 = this.d;
            bz5 bz5Var2 = ez5Var2 != null ? ez5Var2.b : null;
            this.p.getClass();
            if (e77.i(bz5Var2, null)) {
                ez5 ez5Var3 = this.e;
                if (e77.i(ez5Var3 != null ? ez5Var3.b : null, this.p.t)) {
                    return;
                }
            }
        }
        float f = this.g.c;
        ez5 ez5Var4 = this.c;
        this.p.getClass();
        this.c = L(ez5Var4, null);
        ez5 ez5Var5 = this.d;
        this.p.getClass();
        this.d = L(ez5Var5, null);
        this.e = L(this.e, this.p.t);
        A(Float.valueOf(f));
    }

    public final ez5 L(ez5 ez5Var, bz5 bz5Var) {
        if (e77.i(ez5Var != null ? ez5Var.b : null, bz5Var)) {
            return ez5Var;
        }
        if (bz5Var == null) {
            return null;
        }
        long j = this.b + 1;
        this.b = j;
        return new ez5(j, bz5Var);
    }

    public final b1d M() {
        nz5 nz5Var;
        w86 w86Var;
        lz5 lz5Var = this.v;
        if (lz5Var != null && (nz5Var = lz5Var.b) != null) {
            if (!nz5Var.F) {
                nz5Var = null;
            }
            if (nz5Var != null && (w86Var = this.u) != null) {
                long j = w86Var.a.t0;
                gca gcaVarR = rn3.R(nz5Var);
                if (!gcaVarR.q1().F) {
                    gcaVarR = null;
                }
                b1d b1dVarW = gcaVarR != null ? gcaVarR.W(i53.t(gcaVarR), false) : null;
                if (b1dVarW != null) {
                    o86 o86VarF = F(j, this.h);
                    o86VarF.getClass();
                    float f = o86VarF.b;
                    float f2 = o86VarF.a;
                    long j2 = o86VarF.c;
                    if (!o86VarF.equals(o86.d)) {
                        int i = (int) (j2 >> 32);
                        int i2 = (int) (j2 & 4294967295L);
                        b1dVarW = new b1d(((b1dVarW.a - Float.intBitsToFloat(i)) / f2) + Float.intBitsToFloat(i), ((b1dVarW.b - Float.intBitsToFloat(i2)) / f) + Float.intBitsToFloat(i2), ((b1dVarW.c - Float.intBitsToFloat(i)) / f2) + Float.intBitsToFloat(i), ((b1dVarW.d - Float.intBitsToFloat(i2)) / f) + Float.intBitsToFloat(i2));
                    }
                    if (Math.abs(b1dVarW.a) <= Float.MAX_VALUE && Math.abs(b1dVarW.b) <= Float.MAX_VALUE && Math.abs(b1dVarW.c) <= Float.MAX_VALUE && Math.abs(b1dVarW.d) <= Float.MAX_VALUE) {
                        return b1dVarW;
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.g96
    public final void b() {
        lz5 lz5Var = this.v;
        if (lz5Var != null && lz5Var.c == this) {
            lz5Var.c = null;
            lz5Var.d = null;
            lz5Var.e = null;
            lz5Var.f = null;
            lz5Var.i = 1.0f;
            lz5Var.g = null;
            lz5Var.h = Float.NaN;
        }
        this.v = null;
        if (this.s) {
            qy5 qy5Var = this.w;
            if (qy5Var != null) {
                qy5Var.b();
            }
            this.w = null;
            this.a0++;
            p4g p4gVar = this.b0;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.b0 = null;
            pzf pzfVar = this.Z;
            if (pzfVar != null) {
                pzfVar.f();
            }
            this.Z = null;
            this.u = null;
            this.s = false;
            this.u0.a();
            j35 j35Var = this.s0;
            if (j35Var != null) {
                j35Var.b();
            }
        }
        this.s0 = null;
        this.t0 = false;
        this.A = false;
        this.y = true;
        this.H = 1.0f;
        this.C = null;
        t();
    }

    @Override // defpackage.h96
    public final void c() {
        this.u0.c();
    }

    @Override // defpackage.h96
    public final void d() {
        this.u0.d();
    }

    @Override // defpackage.f96
    public final boolean e() {
        return !k();
    }

    @Override // defpackage.f96
    public final void f(p86 p86Var, Object obj) {
        ((rz5) obj).getClass();
        Trace.beginSection("HazeGlass.prepare");
        try {
            w86 w86Var = this.u;
            if (w86Var != null) {
                D(w86Var);
            }
            cvg cvgVar = zid.a;
            boolean z = Build.VERSION.SDK_INT >= 33 && gs.c(p86Var.E0().H()).isHardwareAccelerated();
            if (!Boolean.valueOf(z).equals(this.z)) {
                this.z = Boolean.valueOf(z);
                this.y = true;
            }
            boolean z2 = !z && this.u0.i();
            this.t0 = z2;
            if (z2) {
                j35 j35Var = this.s0;
                if (j35Var == null) {
                    j35Var = new j35(this);
                    this.s0 = j35Var;
                }
                j35Var.k(p86Var, p86Var);
            } else if (!s(p86Var)) {
                Trace.beginSection("HazeGlass.prepareBudget");
                try {
                    B(p86Var, z, null, false);
                    Trace.endSection();
                    Trace.beginSection("HazeGlass.selectDelegate");
                    try {
                        G();
                        Trace.endSection();
                        Trace.beginSection("HazeGlass.delegatePrepare");
                        try {
                            e16 e16Var = this.u0;
                            try {
                                e16Var.k(p86Var, p86Var);
                            } catch (xid e) {
                                if (!e16Var.i()) {
                                    throw e;
                                }
                                this.A = true;
                                this.y = true;
                                j35 j35Var2 = new j35(this);
                                e16 e16Var2 = this.u0;
                                if (j35Var2 != e16Var2) {
                                    this.u0 = j35Var2;
                                    if (this.s) {
                                        e16Var2.a();
                                    }
                                }
                                j35Var2.k(p86Var, p86Var);
                                p86Var.t.I1();
                            }
                            Trace.endSection();
                            r(p86Var);
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            }
            Trace.endSection();
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    @Override // defpackage.f96
    public final boolean g() {
        return v().e();
    }

    @Override // defpackage.f96
    public final void h(p86 p86Var, Object obj) {
        ((rz5) obj).getClass();
        o86 o86VarF = F(p86Var.t.t0, o26.q);
        if (e77.i(o86VarF, o86.d)) {
            v().l(p86Var, p86Var);
            return;
        }
        float f = o86VarF.a;
        float f2 = o86VarF.b;
        long j = o86VarF.c;
        ai2 ai2VarE0 = p86Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            ((p26) ai2VarE0.t).A(f, f2, j);
            v().l(p86Var, p86Var);
        } finally {
            lra.v(ai2VarE0, jO);
        }
    }

    @Override // defpackage.h96
    public final boolean i() {
        return this.u0.g();
    }

    @Override // defpackage.f96
    public final boolean j(Object obj) {
        ((rz5) obj).getClass();
        if (this.p.m * this.l != 0.0f) {
            return true;
        }
        this.t0 = false;
        this.O = 0;
        return false;
    }

    @Override // defpackage.f96
    public final boolean k() {
        if (!this.p0) {
            pzf pzfVar = this.Z;
            if (pzfVar != null) {
                pzfVar.d(this.d0, this.e0, new bf0(this, (byte) 16));
            } else {
                this.q0 = cf4.b(this.p.h, 0.0f) > 0 || !bki.G(this.p.a);
            }
            this.p0 = true;
        }
        return this.q0;
    }

    @Override // defpackage.g96
    public final void l(w86 w86Var) {
        w86Var.getClass();
        if (this.s) {
            return;
        }
        this.s = true;
        this.u = w86Var;
        int i = this.a0 + 1;
        this.a0 = i;
        pzf pzfVar = new pzf(new c16(w86Var, this, i));
        pzfVar.e();
        this.Z = pzfVar;
        this.P = null;
        this.T = false;
        this.p0 = false;
        H(w86Var);
        this.u0.getClass();
    }

    @Override // defpackage.g96
    public final void m(w86 w86Var, Object obj, u96 u96Var) {
        lz5 lz5Var;
        rz5 rz5Var = (rz5) obj;
        w86Var.getClass();
        rz5Var.getClass();
        u96Var.getClass();
        lz5 lz5Var2 = this.v;
        lz5 lz5Var3 = rz5Var.e;
        if (!e77.i(lz5Var2, lz5Var3) && (lz5Var = this.v) != null && lz5Var.c == this) {
            lz5Var.c = null;
            lz5Var.d = null;
            lz5Var.e = null;
            lz5Var.f = null;
            lz5Var.i = 1.0f;
            lz5Var.g = null;
            lz5Var.h = Float.NaN;
        }
        this.v = lz5Var3;
        this.N = 0;
        this.M = true;
        try {
            this.q++;
            try {
                q(rz5Var, (p96) w86Var.a(q96.a));
                this.L.h();
                c26 c26Var = (c26) this.t.j(w86Var);
                if (this.m != c26Var) {
                    this.m = c26Var;
                    z(16777216);
                    I();
                }
                o16 o16Var = (o16) w86Var.a(p16.a);
                o16Var.getClass();
                if (this.n != o16Var) {
                    this.n = o16Var;
                }
                I();
                int i = this.q - 1;
                this.q = i;
                if (i == 0 && this.r) {
                    this.r = false;
                    I();
                }
                ey5 ey5Var = (ey5) w86Var.a(dy5.a);
                ey5Var.getClass();
                if (!e77.i(this.o, ey5Var)) {
                    this.o = ey5Var;
                    z(16777216);
                }
                K();
                H(w86Var);
                C(s06.n0(this, w86Var.a.t0, rn3.S(w86Var.a).R, (eh7) w86Var.a(x13.j)));
                this.M = false;
                if (zsk.f(this.N, 118489889)) {
                    w86Var.a.J1();
                }
                if (zsk.f(this.O, 133169151)) {
                    this.y = true;
                }
                if (zsk.f(this.N, 133169151)) {
                    w86Var.b();
                }
            } catch (Throwable th) {
                int i2 = this.q - 1;
                this.q = i2;
                if (i2 == 0 && this.r) {
                    this.r = false;
                    I();
                }
                throw th;
            }
        } catch (Throwable th2) {
            this.M = false;
            throw th2;
        }
    }

    @Override // defpackage.e96
    public final void n(gji gjiVar) {
        w86 w86Var = this.u;
        if (w86Var != null) {
            this.u0.h(w86Var, gjiVar);
            j35 j35Var = this.s0;
            if (j35Var != null) {
                j35Var.h(w86Var, gjiVar);
            }
        }
    }

    @Override // defpackage.e96
    public final b1d o(v86 v86Var, Object obj) {
        w04 w04Var = v86Var.q;
        ((rz5) obj).getClass();
        b1d b1dVar = v86Var.t;
        float f = w().c;
        if (!this.T || !ysf.a(this.U, b1dVar.f()) || this.V != w04Var.b() || this.W != w04Var.r0() || this.X != f) {
            uad uadVarN0 = s06.n0(this, b1dVar.f(), v86Var, eh7.q);
            tad tadVar = uadVarN0.a;
            float f2 = tadVar.e <= 0.0f ? 0.0f : tadVar.f;
            float f3 = tadVar.d;
            float fT = zsk.t(tadVar.a * f, 0.0f, 1.0f);
            float f4 = uadVarN0.i;
            float f5 = uadVarN0.g;
            float fQ = s06.Q(f2);
            float fQ2 = s06.Q(f3);
            float fQ3 = s06.Q(fT);
            float fQ4 = s06.Q(f4);
            float fQ5 = s06.Q(Math.max(s06.Q(f5), s06.Q(0.0f)) + s06.Q(((fQ4 * 0.5f) + 1.0f) * fQ2 * fQ3) + fQ);
            this.Y = fQ5 >= 0.0f ? fQ5 : 0.0f;
            this.U = b1dVar.f();
            this.V = w04Var.b();
            this.W = w04Var.r0();
            this.X = f;
            this.T = true;
        }
        return b1dVar.h(this.Y);
    }

    @Override // defpackage.e96
    public final void p(p86 p86Var, Object obj) {
        o26 o26Var = o26.q;
        c96 c96Var = p86Var.t;
        ((rz5) obj).getClass();
        try {
            G();
            e16 e16VarV = v();
            try {
                o86 o86VarF = F(c96Var.t0, o26Var);
                if (e77.i(o86VarF, o86.d)) {
                    e16VarV.f(p86Var, p86Var);
                } else {
                    float f = o86VarF.a;
                    float f2 = o86VarF.b;
                    long j = o86VarF.c;
                    ai2 ai2VarE0 = p86Var.E0();
                    long jO = ai2VarE0.O();
                    ai2VarE0.H().j();
                    try {
                        ((p26) ai2VarE0.t).A(f, f2, j);
                        e16VarV.f(p86Var, p86Var);
                        ai2VarE0.H().q();
                        ai2VarE0.j0(jO);
                    } catch (Throwable th) {
                        ai2VarE0.H().q();
                        ai2VarE0.j0(jO);
                        throw th;
                    }
                }
            } catch (xid e) {
                if (!e16VarV.i()) {
                    throw e;
                }
                this.A = true;
                this.y = true;
                j35 j35Var = new j35(this);
                e16 e16Var = this.u0;
                if (j35Var != e16Var) {
                    this.u0 = j35Var;
                    if (this.s) {
                        e16Var.a();
                    }
                }
                j35Var.k(p86Var, p86Var);
                c96Var.I1();
                o86 o86VarF2 = F(c96Var.t0, o26Var);
                if (e77.i(o86VarF2, o86.d)) {
                    j35Var.m(p86Var, p86Var, true);
                } else {
                    float f3 = o86VarF2.a;
                    float f4 = o86VarF2.b;
                    long j2 = o86VarF2.c;
                    ai2 ai2VarE1 = p86Var.E0();
                    long jO2 = ai2VarE1.O();
                    ai2VarE1.H().j();
                    try {
                        ((p26) ai2VarE1.t).A(f3, f4, j2);
                        j35Var.m(p86Var, p86Var, true);
                        ai2VarE1.H().q();
                        ai2VarE1.j0(jO2);
                    } catch (Throwable th2) {
                        ai2VarE1.H().q();
                        ai2VarE1.j0(jO2);
                        throw th2;
                    }
                }
            }
            this.O = 0;
        } catch (Throwable th3) {
            this.O = 0;
            throw th3;
        }
    }

    public final void q(rz5 rz5Var, p96 p96Var) {
        o16 o16Var = rz5Var.a;
        if (!e77.i(this.k, o16Var)) {
            this.k = o16Var;
            I();
            z(524288);
        }
        if (!e77.i(this.I, p96Var)) {
            this.I = p96Var;
            y(8388608);
        }
        o26 o26Var = rz5Var.b;
        if (this.h != o26Var) {
            this.h = o26Var;
            A(null);
        }
        n26 n26Var = rz5Var.c;
        if (this.i != n26Var) {
            this.i = n26Var;
            A(null);
        }
        h06 h06Var = rz5Var.d;
        if (this.j != h06Var) {
            this.j = h06Var;
            A(null);
        }
    }

    public final void r(p86 p86Var) {
        int i = this.K;
        c96 c96Var = p86Var.t;
        this.J = new uz5(i, c96Var.t0, c96Var.u0, c96Var.v0, this.H, p86Var.e(), (eh7) p86Var.a(x13.j), this.P, x(c96Var.t0), w());
    }

    public final boolean s(p86 p86Var) {
        uad uadVar;
        c96 c96Var = p86Var.t;
        uz5 uz5Var = this.J;
        if (uz5Var == null || (uadVar = this.P) == null) {
            return false;
        }
        return this.C != null && this.u0.g() && uz5Var.a == this.K && ysf.a(uz5Var.b, c96Var.t0) && ysf.a(uz5Var.c, c96Var.u0) && rma.c(uz5Var.d, c96Var.v0) && uz5Var.e == this.H && e77.i(uz5Var.f, p86Var.e()) && uz5Var.g == p86Var.a(x13.j) && uz5Var.h == uadVar && uz5Var.i == x(c96Var.t0) && uz5Var.j == w();
    }

    public final void t() {
        this.D = null;
        this.E = null;
    }

    public final o86 u() {
        w86 w86Var = this.u;
        return w86Var != null ? F(w86Var.a.t0, o26.t) : o86.d;
    }

    public final e16 v() {
        j35 j35Var = this.s0;
        if (j35Var != null) {
            if (!this.t0) {
                j35Var = null;
            }
            if (j35Var != null) {
                return j35Var;
            }
        }
        return this.u0;
    }

    public final iz5 w() {
        qy5 qy5Var = this.w;
        return qy5Var != null ? qy5Var.e() : this.g;
    }

    public final az5 x(long j) {
        qy5 qy5Var = this.w;
        if (qy5Var != null) {
            return qy5Var.d();
        }
        if (!ysf.a(this.n0, j)) {
            this.n0 = j;
            this.o0 = new az5(qt.w(j));
        }
        return this.o0;
    }

    public final void y(int i) {
        boolean z = this.M;
        if (z) {
            this.N |= i;
        }
        int i2 = this.O;
        int i3 = i2 | i;
        if (i3 != i2) {
            this.O = i3;
            this.K++;
            if (!z) {
                c4b c4bVar = this.L;
                c4bVar.i(c4bVar.h() + 1);
            }
        }
        if ((131071999 & i) != 0) {
            this.P = null;
        }
        if ((118489889 & i) != 0) {
            this.T = false;
        }
        if ((i & 544) != 0) {
            this.p0 = false;
        }
    }

    public final void z(int i) {
        b0 b0Var = this.a;
        if (b0Var != null) {
            b0Var.j(Integer.valueOf(i));
        }
    }
}
