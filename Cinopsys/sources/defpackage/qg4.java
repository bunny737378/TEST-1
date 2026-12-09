package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class qg4 extends sz3 implements nmb, d07, s13, zg4 {
    public dsa I;
    public gt5 J;
    public boolean K;
    public c3a L;
    public rp1 M;
    public sg4 N;
    public boolean O;
    public boolean P;
    public rf4 Q;
    public jw5 S;
    public jw5 T;
    public uf4 U;
    public tf4 V;
    public sf4 W;
    public sy1 X;
    public jg8 a0;
    public tqh b0;
    public c07 c0;
    public long R = 0;
    public long Y = 0;
    public long Z = 9205357640488583168L;

    public qg4(gt5 gt5Var, boolean z, c3a c3aVar, dsa dsaVar) {
        this.I = dsaVar;
        this.J = gt5Var;
        this.K = z;
        this.L = c3aVar;
    }

    public static void A1(qg4 qg4Var, jmb jmbVar, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        tf4 tf4Var = qg4Var.V;
        if (tf4Var == null) {
            tf4Var = new tf4();
            qg4Var.V = tf4Var;
        }
        tf4Var.o0(jmbVar);
        tf4Var.p0(j);
        tqh tqhVar = qg4Var.b0;
        dsa dsaVar = qg4Var.I;
        if (tqhVar == null) {
            qg4Var.b0 = new tqh(dsaVar);
        } else {
            tqhVar.e(dsaVar);
            tqh tqhVar2 = qg4Var.b0;
            if (tqhVar2 != null) {
                tqhVar2.c(j2);
            }
        }
        tf4Var.q0(false);
        qg4Var.X = tf4Var;
    }

    @Override // defpackage.d07
    public final void B0() {
        c07 c07Var = this.c0;
        if (c07Var != null) {
            c07Var.f();
        }
    }

    public final void B1(long j, boolean z) {
        uf4 uf4Var = this.U;
        if (uf4Var == null) {
            uf4Var = new uf4();
            this.U = uf4Var;
        }
        uf4Var.q0(j);
        uf4Var.o0(false);
        uf4Var.p0(z);
        this.X = uf4Var;
    }

    public final void C1(zf4 zf4Var) {
        if ((zf4Var instanceof xf4) && !this.O) {
            this.O = true;
            M1();
        }
        I1().j(zf4Var);
    }

    public void E1(yf4 yf4Var) {
        if (this.F) {
            i53.A(h1(), null, null, new cr((byte) 0, null, this, yf4Var), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F1(la3 la3Var) throws Throwable {
        ng4 ng4Var;
        if (la3Var instanceof ng4) {
            ng4Var = (ng4) la3Var;
            int i = ng4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ng4Var.x = i - Integer.MIN_VALUE;
            } else {
                ng4Var = new ng4(this, la3Var);
            }
        } else {
            ng4Var = new ng4(this, la3Var);
        }
        Object obj = ng4Var.v;
        int i2 = ng4Var.x;
        if (i2 == 0) {
            d26.N(obj);
            sg4 sg4Var = this.N;
            if (sg4Var != null) {
                c3a c3aVar = this.L;
                if (c3aVar != null) {
                    rg4 rg4Var = new rg4(sg4Var);
                    ng4Var.x = 1;
                    Object objB = c3aVar.b(rg4Var, ng4Var);
                    jc3 jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                }
            }
            E1(new yf4(0L));
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        this.N = null;
        E1(new yf4(0L));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G1(xf4 xf4Var, la3 la3Var) {
        og4 og4Var;
        c3a c3aVar;
        sg4 sg4Var;
        xf4 xf4Var2;
        sg4 sg4Var2;
        if (la3Var instanceof og4) {
            og4Var = (og4) la3Var;
            int i = og4Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                og4Var.z = i - Integer.MIN_VALUE;
            } else {
                og4Var = new og4(this, la3Var);
            }
        } else {
            og4Var = new og4(this, la3Var);
        }
        Object obj = og4Var.x;
        int i2 = og4Var.z;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            sg4 sg4Var3 = this.N;
            if (sg4Var3 != null && (c3aVar = this.L) != null) {
                rg4 rg4Var = new rg4(sg4Var3);
                og4Var.v = xf4Var;
                og4Var.w = null;
                og4Var.z = 1;
                if (c3aVar.b(rg4Var, og4Var) != jc3Var) {
                }
                return jc3Var;
            }
            this.N = sg4Var;
            D1(xf4Var.a());
            return woi.a;
        }
        if (i2 == 1) {
            xf4Var = og4Var.v;
            d26.N(obj);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sg4Var2 = og4Var.w;
            xf4Var2 = og4Var.v;
            d26.N(obj);
        }
        sg4Var = sg4Var2;
        xf4Var = xf4Var2;
        this.N = sg4Var;
        D1(xf4Var.a());
        return woi.a;
        sg4Var = new sg4();
        c3a c3aVar2 = this.L;
        if (c3aVar2 != null) {
            og4Var.v = xf4Var;
            og4Var.w = sg4Var;
            og4Var.z = 2;
            if (c3aVar2.b(sg4Var, og4Var) != jc3Var) {
                xf4Var2 = xf4Var;
                sg4Var2 = sg4Var;
                sg4Var = sg4Var2;
                xf4Var = xf4Var2;
            }
            return jc3Var;
        }
        this.N = sg4Var;
        D1(xf4Var.a());
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H1(yf4 yf4Var, la3 la3Var) throws Throwable {
        pg4 pg4Var;
        if (la3Var instanceof pg4) {
            pg4Var = (pg4) la3Var;
            int i = pg4Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                pg4Var.y = i - Integer.MIN_VALUE;
            } else {
                pg4Var = new pg4(this, la3Var);
            }
        } else {
            pg4Var = new pg4(this, la3Var);
        }
        Object obj = pg4Var.w;
        int i2 = pg4Var.y;
        if (i2 == 0) {
            d26.N(obj);
            sg4 sg4Var = this.N;
            if (sg4Var != null) {
                c3a c3aVar = this.L;
                if (c3aVar != null) {
                    tg4 tg4Var = new tg4(sg4Var);
                    pg4Var.v = yf4Var;
                    pg4Var.y = 1;
                    Object objB = c3aVar.b(tg4Var, pg4Var);
                    jc3 jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                }
            }
            E1(yf4Var);
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yf4Var = pg4Var.v;
        d26.N(obj);
        this.N = null;
        E1(yf4Var);
        return woi.a;
    }

    @Override // defpackage.d07
    public final void I(iv ivVar, cmb cmbVar) {
        if (this.K) {
            c07 c07Var = this.c0;
            if (c07Var == null) {
                c07Var = new c07(this);
                this.c0 = c07Var;
            }
            if (this.T == null) {
                jw5 jw5VarD = cs4.D(c07Var);
                t1(jw5VarD);
                this.T = jw5VarD;
            }
            c07 c07Var2 = this.c0;
            if (c07Var2 != null) {
                c07Var2.d(ivVar, cmbVar);
            }
        }
    }

    public final s32 I1() {
        rp1 rp1Var = this.M;
        if (rp1Var != null) {
            return rp1Var;
        }
        ds.i("Events channel not initialized.");
        return null;
    }

    public final void J1(long j) {
        this.R = rma.i(this.R, j);
        I1().j(new wf4(j));
    }

    public final void K1(jmb jmbVar, jmb jmbVar2, long j) {
        long jH = rma.h(jmbVar2.g(), j);
        if (((Boolean) this.J.j(smb.a(jmbVar.o()))).booleanValue()) {
            if (!this.O) {
                if (this.M == null) {
                    this.M = rn3.d(Integer.MAX_VALUE, 6, null);
                }
                M1();
            }
            I1().j(new xf4(0, jH));
        }
    }

    public boolean L1() {
        nrd nrdVar = ((xqd) this).j0;
        if (nrdVar.a.a()) {
            return true;
        }
        vu vuVar = nrdVar.b;
        return vuVar != null ? vuVar.e() : false;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0253  */
    /* JADX WARN: Code duplicated, block: B:127:0x0259  */
    /* JADX WARN: Code duplicated, block: B:129:0x025f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0266  */
    /* JADX WARN: Code duplicated, block: B:134:0x0275 A[LOOP:8: B:130:0x0264->B:134:0x0275, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x027e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0281  */
    /* JADX WARN: Code duplicated, block: B:140:0x0285  */
    /* JADX WARN: Code duplicated, block: B:141:0x028d  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:145:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:154:0x0312  */
    /* JADX WARN: Code duplicated, block: B:155:0x032b  */
    /* JADX WARN: Code duplicated, block: B:156:0x033e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0344  */
    /* JADX WARN: Code duplicated, block: B:160:0x034c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0354  */
    /* JADX WARN: Code duplicated, block: B:163:0x0358  */
    /* JADX WARN: Code duplicated, block: B:165:0x035c  */
    /* JADX WARN: Code duplicated, block: B:172:0x036e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0374  */
    /* JADX WARN: Code duplicated, block: B:176:0x037c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0381  */
    /* JADX WARN: Code duplicated, block: B:179:0x0385  */
    /* JADX WARN: Code duplicated, block: B:181:0x0389  */
    /* JADX WARN: Code duplicated, block: B:274:0x052b  */
    /* JADX WARN: Code duplicated, block: B:276:0x0534  */
    /* JADX WARN: Code duplicated, block: B:306:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nmb
    public void M(bmb bmbVar, cmb cmbVar, long j) {
        int i;
        Object obj;
        Object obj2;
        int i2;
        Object obj3;
        txi txiVar;
        Object obj4;
        boolean z;
        Object obj5;
        String str;
        jmb jmbVarL0;
        long jM0;
        tqh tqhVar;
        jmb jmbVarL1;
        long jM1;
        tqh tqhVar2;
        float fS0;
        tqh tqhVar3;
        long jA;
        float fAtan2;
        dsa dsaVar;
        boolean zA;
        int size;
        int i3;
        Object obj6;
        jmb jmbVar;
        Object obj7;
        Object obj8;
        List list;
        int size2;
        int i4;
        jmb jmbVar2;
        jg8 jg8Var;
        Object obj9;
        int i5;
        long j2;
        int i6 = 1;
        this.P = true;
        if (this.K) {
            if (this.S == null) {
                jw5 jw5VarD = cs4.D(this);
                t1(jw5VarD);
                this.S = jw5VarD;
            }
            if (this.X == null) {
                rf4 rf4Var = this.Q;
                if (rf4Var == null) {
                    rf4Var = new rf4();
                    this.Q = rf4Var;
                }
                this.X = rf4Var;
            }
            cmb cmbVar2 = cmb.t;
            if (cmbVar == cmbVar2) {
                jg8 jg8Var2 = this.a0;
                if (jg8Var2 == null) {
                    jg8Var2 = new jg8();
                    this.a0 = jg8Var2;
                }
                if (jg8Var2.f() == 0) {
                    this.Y = 0L;
                    this.Z = 9205357640488583168L;
                }
                List list2 = bmbVar.a;
                int size3 = list2.size();
                int i7 = 0;
                while (i7 < size3) {
                    jmb jmbVar3 = (jmb) list2.get(i7);
                    if (jg8Var2.b(jmbVar3.d()) == null) {
                        long jD = jmbVar3.d();
                        txi txiVar2 = new txi();
                        i5 = i6;
                        int i8 = jg8Var2.v;
                        if (i8 == 0 || jD > jg8Var2.t[i8 - 1]) {
                            if (jg8Var2.q) {
                                long[] jArr = jg8Var2.t;
                                if (i8 >= jArr.length) {
                                    Object[] objArr = jg8Var2.u;
                                    int i9 = 0;
                                    int i10 = 0;
                                    while (i9 < i8) {
                                        int i11 = i8;
                                        Object obj10 = objArr[i9];
                                        long j3 = jD;
                                        if (obj10 != wpa.D0) {
                                            if (i9 != i10) {
                                                jArr[i10] = jArr[i9];
                                                objArr[i10] = obj10;
                                                objArr[i9] = null;
                                            }
                                            i10++;
                                        }
                                        i9++;
                                        i8 = i11;
                                        jD = j3;
                                    }
                                    j2 = jD;
                                    jg8Var2.q = false;
                                    jg8Var2.v = i10;
                                    i8 = i10;
                                } else {
                                    j2 = jD;
                                }
                            } else {
                                j2 = jD;
                            }
                            if (i8 >= jg8Var2.t.length) {
                                int i12 = (i8 + 1) << 3;
                                for (int i13 = 4; i13 < 32; i13++) {
                                    int i14 = (i5 << i13) - 12;
                                    if (i12 <= i14) {
                                        i12 = i14;
                                        break;
                                    }
                                }
                                int i15 = i12 / 8;
                                jg8Var2.t = Arrays.copyOf(jg8Var2.t, i15);
                                jg8Var2.u = Arrays.copyOf(jg8Var2.u, i15);
                            }
                            jg8Var2.t[i8] = j2;
                            jg8Var2.u[i8] = txiVar2;
                            jg8Var2.v = i8 + 1;
                        } else {
                            jg8Var2.d(jD, txiVar2);
                        }
                    } else {
                        i5 = i6;
                    }
                    i7++;
                    i6 = i5;
                }
                i = i6;
                obj = null;
                long jF = i53.t(rn3.R(this)).F(0L);
                if (!rma.c(this.Z, 9205357640488583168L) && !rma.c(jF, this.Z)) {
                    this.Y = rma.i(this.Y, rma.h(jF, this.Z));
                }
                this.Z = jF;
                List list3 = bmbVar.a;
                int size4 = list3.size();
                for (int i16 = 0; i16 < size4; i16++) {
                    jmb jmbVar4 = (jmb) list3.get(i16);
                    Object objB = jg8Var2.b(jmbVar4.d());
                    objB.getClass();
                    xuh.p((txi) objB, jmbVar4, this.Y);
                }
            } else {
                i = 1;
                obj = null;
            }
            sy1 sy1Var = this.X;
            if (sy1Var == null) {
                ds.i("currentDragState should not be null");
                return;
            }
            boolean z2 = sy1Var instanceof rf4;
            cmb cmbVar3 = cmb.q;
            if (z2) {
                rf4 rf4Var2 = (rf4) sy1Var;
                if (!bmbVar.a.isEmpty() && hh4.b(bmbVar)) {
                    List list4 = bmbVar.a;
                    int size5 = list4.size();
                    int i17 = 0;
                    while (true) {
                        if (i17 >= size5) {
                            obj9 = obj;
                            break;
                        }
                        Object obj11 = list4.get(i17);
                        if (q7b.C((jmb) obj11)) {
                            obj9 = obj11;
                            break;
                        }
                        i17++;
                    }
                    jmb jmbVar5 = (jmb) obj9;
                    if (jmbVar5 != null) {
                        int i18 = mg4.a[rf4Var2.l0().ordinal()];
                        qf4 qf4Var = qf4.t;
                        qf4 qf4Var2 = qf4.q;
                        boolean z3 = i;
                        qf4 qf4VarL0 = i18 == z3 ? !L1() ? qf4Var2 : qf4Var : rf4Var2.l0();
                        rf4Var2.o0(qf4VarL0);
                        if (cmbVar == cmbVar3) {
                            if (qf4VarL0 == qf4Var) {
                                jmbVar5.a();
                                rf4Var2.p0(z3);
                            }
                            rf4Var2.q0(z3);
                        }
                        if (cmbVar == cmbVar2) {
                            if (qf4VarL0 == qf4Var2) {
                                A1(this, jmbVar5, jmbVar5.d(), 0L, 12);
                            } else if (rf4Var2.m0()) {
                                K1(jmbVar5, jmbVar5, 0L);
                                J1(0L);
                                B1(jmbVar5.d(), true);
                            }
                        }
                    }
                }
            } else {
                boolean z4 = sy1Var instanceof tf4;
                cmb cmbVar4 = cmb.u;
                if (z4) {
                    tf4 tf4Var = (tf4) sy1Var;
                    if (cmbVar != cmbVar3) {
                        List list5 = bmbVar.a;
                        int size6 = list5.size();
                        int i19 = 0;
                        while (true) {
                            if (i19 >= size6) {
                                obj5 = obj;
                                break;
                            }
                            obj5 = list5.get(i19);
                            if (imb.a(((jmb) obj5).d(), tf4Var.m0())) {
                                break;
                            } else {
                                i19++;
                            }
                        }
                        jmb jmbVar6 = (jmb) obj5;
                        if (jmbVar6 == null) {
                            int size7 = list5.size();
                            int i20 = 0;
                            while (true) {
                                if (i20 >= size7) {
                                    obj8 = obj;
                                    break;
                                }
                                obj8 = list5.get(i20);
                                if (((jmb) obj8).h()) {
                                    break;
                                } else {
                                    i20++;
                                }
                            }
                            jmbVar6 = (jmb) obj8;
                            if (jmbVar6 == null) {
                                y1();
                            } else {
                                tf4Var.p0(jmbVar6.d());
                                if (cmbVar != cmbVar2) {
                                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                                } else if (!jmbVar6.q()) {
                                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                                    jmbVarL1 = tf4Var.l0();
                                    if (jmbVarL1 != null) {
                                        ds.i("AwaitTouchSlop.initialDown was not initialized");
                                        return;
                                    }
                                    jM1 = tf4Var.m0();
                                    tqhVar2 = this.b0;
                                    if (tqhVar2 != null) {
                                        ds.i(str);
                                        return;
                                    }
                                    z1(jmbVarL1, jM1, tqhVar2);
                                } else if (q7b.E(jmbVar6)) {
                                    size = list5.size();
                                    i3 = 0;
                                    while (true) {
                                        if (i3 < size) {
                                            obj6 = obj;
                                            break;
                                        }
                                        obj7 = list5.get(i3);
                                        if (((jmb) obj7).h()) {
                                            obj6 = obj7;
                                            break;
                                        }
                                        i3++;
                                    }
                                    jmbVar = (jmb) obj6;
                                    if (jmbVar == null) {
                                        y1();
                                    } else {
                                        tf4Var.p0(jmbVar.d());
                                    }
                                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                                } else {
                                    fS0 = yy1.s0((fzi) bki.p(this, x13.p), jmbVar6.o());
                                    tqhVar3 = this.b0;
                                    if (tqhVar3 != null) {
                                        ds.i("Touch slop detector not initialized.");
                                        return;
                                    }
                                    jA = tqh.a(tqhVar3, q7b.c0(jmbVar6), fS0);
                                    if ((9223372034707292159L & jA) != 9205357640488583168L) {
                                        str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                                        long jI = rma.i(this.R, q7b.b0(jmbVar6));
                                        this.R = jI;
                                        fAtan2 = ((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (this.R & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jI >> 32))))) * 57.29578f;
                                        dsaVar = this.I;
                                        if (dsaVar == null) {
                                            zA = true;
                                        } else {
                                            zA = hh4.a(dsaVar, fAtan2);
                                        }
                                        j1d j1dVar = new j1d();
                                        hh4.d(this, new ya(fAtan2, (Object) j1dVar, (byte) 2));
                                        if (zA && j1dVar.q) {
                                            tf4Var.q0(true);
                                        } else {
                                            jmbVar6.a();
                                            jmb jmbVarL2 = tf4Var.l0();
                                            jmbVarL2.getClass();
                                            K1(jmbVarL2, jmbVar6, jA);
                                            J1(jA);
                                            B1(jmbVar6.d(), false);
                                        }
                                    } else {
                                        str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                                        tf4Var.q0(true);
                                        this.R = rma.i(this.R, q7b.c0(jmbVar6));
                                    }
                                }
                                if (cmbVar == cmbVar4 && tf4Var.n0()) {
                                    if (jmbVar6.q()) {
                                        jmbVarL0 = tf4Var.l0();
                                        if (jmbVarL0 != null) {
                                            ds.i("AwaitTouchSlop.initialDown was not initialized");
                                            return;
                                        }
                                        jM0 = tf4Var.m0();
                                        tqhVar = this.b0;
                                        if (tqhVar != null) {
                                            ds.i(str);
                                            return;
                                        }
                                        z1(jmbVarL0, jM0, tqhVar);
                                    } else {
                                        tf4Var.q0(false);
                                    }
                                }
                            }
                        } else {
                            if (cmbVar != cmbVar2) {
                                str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                            } else if (!jmbVar6.q()) {
                                str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                                jmbVarL1 = tf4Var.l0();
                                if (jmbVarL1 != null) {
                                    ds.i("AwaitTouchSlop.initialDown was not initialized");
                                    return;
                                }
                                jM1 = tf4Var.m0();
                                tqhVar2 = this.b0;
                                if (tqhVar2 != null) {
                                    ds.i(str);
                                    return;
                                }
                                z1(jmbVarL1, jM1, tqhVar2);
                            } else if (q7b.E(jmbVar6)) {
                                size = list5.size();
                                i3 = 0;
                                while (true) {
                                    if (i3 < size) {
                                        obj6 = obj;
                                        break;
                                    }
                                    obj7 = list5.get(i3);
                                    if (((jmb) obj7).h()) {
                                        obj6 = obj7;
                                        break;
                                    }
                                    i3++;
                                }
                                jmbVar = (jmb) obj6;
                                if (jmbVar == null) {
                                    y1();
                                } else {
                                    tf4Var.p0(jmbVar.d());
                                }
                                str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                            } else {
                                fS0 = yy1.s0((fzi) bki.p(this, x13.p), jmbVar6.o());
                                tqhVar3 = this.b0;
                                if (tqhVar3 != null) {
                                    ds.i("Touch slop detector not initialized.");
                                    return;
                                }
                                jA = tqh.a(tqhVar3, q7b.c0(jmbVar6), fS0);
                                if ((9223372034707292159L & jA) != 9205357640488583168L) {
                                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                                    long jI2 = rma.i(this.R, q7b.b0(jmbVar6));
                                    this.R = jI2;
                                    fAtan2 = ((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (this.R & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jI2 >> 32))))) * 57.29578f;
                                    dsaVar = this.I;
                                    if (dsaVar == null) {
                                        zA = true;
                                    } else {
                                        zA = hh4.a(dsaVar, fAtan2);
                                    }
                                    j1d j1dVar2 = new j1d();
                                    hh4.d(this, new ya(fAtan2, (Object) j1dVar2, (byte) 2));
                                    if (zA) {
                                        jmbVar6.a();
                                        jmb jmbVarL3 = tf4Var.l0();
                                        jmbVarL3.getClass();
                                        K1(jmbVarL3, jmbVar6, jA);
                                        J1(jA);
                                        B1(jmbVar6.d(), false);
                                    } else {
                                        jmbVar6.a();
                                        jmb jmbVarL4 = tf4Var.l0();
                                        jmbVarL4.getClass();
                                        K1(jmbVarL4, jmbVar6, jA);
                                        J1(jA);
                                        B1(jmbVar6.d(), false);
                                    }
                                } else {
                                    str = "AwaitTouchSlop.touchSlopDetector was not initialized";
                                    tf4Var.q0(true);
                                    this.R = rma.i(this.R, q7b.c0(jmbVar6));
                                }
                            }
                            if (cmbVar == cmbVar4) {
                                if (jmbVar6.q()) {
                                    jmbVarL0 = tf4Var.l0();
                                    if (jmbVarL0 != null) {
                                        ds.i("AwaitTouchSlop.initialDown was not initialized");
                                        return;
                                    }
                                    jM0 = tf4Var.m0();
                                    tqhVar = this.b0;
                                    if (tqhVar != null) {
                                        ds.i(str);
                                        return;
                                    }
                                    z1(jmbVarL0, jM0, tqhVar);
                                } else {
                                    tf4Var.q0(false);
                                }
                            }
                        }
                    }
                } else if (sy1Var instanceof sf4) {
                    sf4 sf4Var = (sf4) sy1Var;
                    if (cmbVar == cmbVar4) {
                        List list6 = bmbVar.a;
                        int size8 = list6.size();
                        int i21 = 0;
                        while (true) {
                            if (i21 >= size8) {
                                z = true;
                                break;
                            } else {
                                if (((jmb) list6.get(i21)).q()) {
                                    z = false;
                                    break;
                                }
                                i21++;
                            }
                        }
                        int size9 = list6.size();
                        int i22 = 0;
                        while (true) {
                            if (i22 < size9) {
                                if (!((jmb) list6.get(i22)).h()) {
                                    i22++;
                                } else if (!list6.isEmpty()) {
                                    if (!z) {
                                        break;
                                    }
                                    long jG = ((jmb) ql2.K0(list6)).g();
                                    jmb jmbVarL5 = sf4Var.l0();
                                    jmbVarL5.getClass();
                                    long jH = rma.h(jG, jmbVarL5.g());
                                    jmb jmbVarL6 = sf4Var.l0();
                                    if (jmbVarL6 != null) {
                                        A1(this, jmbVarL6, sf4Var.m0(), jH, 8);
                                        break;
                                    } else {
                                        ds.i("AwaitGesturePickup.initialDown was not initialized.");
                                        return;
                                    }
                                }
                            }
                            y1();
                            break;
                        }
                    }
                } else {
                    if (!(sy1Var instanceof uf4)) {
                        qp3.c();
                        return;
                    }
                    uf4 uf4Var = (uf4) sy1Var;
                    if (cmbVar != cmbVar3 || !uf4Var.m0()) {
                        if (cmbVar == cmbVar2) {
                            long jN0 = uf4Var.n0();
                            List list7 = bmbVar.a;
                            int size10 = list7.size();
                            int i23 = 0;
                            while (true) {
                                if (i23 >= size10) {
                                    obj2 = obj;
                                    break;
                                }
                                obj2 = list7.get(i23);
                                if (imb.a(((jmb) obj2).d(), jN0)) {
                                    break;
                                } else {
                                    i23++;
                                }
                            }
                            jmb jmbVar7 = (jmb) obj2;
                            if (jmbVar7 == null) {
                                break;
                            }
                            boolean zL0 = uf4Var.l0();
                            boolean z5 = jmbVar7.q() && !zL0;
                            uf4Var.o0(false);
                            boolean zE = q7b.E(jmbVar7);
                            Object obj12 = vf4.a;
                            if (zE) {
                                List list8 = bmbVar.a;
                                int size11 = list8.size();
                                int i24 = 0;
                                while (true) {
                                    if (i24 >= size11) {
                                        obj3 = obj;
                                        break;
                                    }
                                    Object obj13 = list8.get(i24);
                                    if (((jmb) obj13).h()) {
                                        obj3 = obj13;
                                        break;
                                    }
                                    i24++;
                                }
                                jmb jmbVar8 = (jmb) obj3;
                                if (jmbVar8 == null) {
                                    if (z5 || !q7b.E(jmbVar7)) {
                                        i2 = 0;
                                        I1().j(obj12);
                                    } else {
                                        float f = ((fzi) bki.p(this, x13.p)).f();
                                        jg8 jg8Var3 = this.a0;
                                        I1().j(new yf4(hh4.c((jg8Var3 == null || (txiVar = (txi) jg8Var3.b(jmbVar7.d())) == null) ? 0L : txiVar.c(qsh.a(f, f)))));
                                        i2 = 0;
                                        this.P = false;
                                    }
                                    y1();
                                } else {
                                    i2 = 0;
                                    uf4Var.q0(jmbVar8.d());
                                }
                            } else {
                                i2 = 0;
                                if (z5) {
                                    I1().j(obj12);
                                } else {
                                    J1(zL0 ? q7b.c0(jmbVar7) : q7b.b0(jmbVar7));
                                    jmbVar7.a();
                                }
                            }
                        }
                        if (cmbVar == cmbVar2) {
                            list = bmbVar.a;
                            size2 = list.size();
                            for (i4 = i2; i4 < size2; i4++) {
                                jmbVar2 = (jmb) list.get(i4);
                                if (!q7b.E(jmbVar2) && (jg8Var = this.a0) != null) {
                                    jg8Var.e(jmbVar2.d());
                                }
                            }
                        }
                    }
                    long jN1 = uf4Var.n0();
                    List list9 = bmbVar.a;
                    int size12 = list9.size();
                    int i25 = 0;
                    while (true) {
                        if (i25 >= size12) {
                            obj4 = obj;
                            break;
                        }
                        Object obj14 = list9.get(i25);
                        if (imb.a(((jmb) obj14).d(), jN1)) {
                            obj4 = obj14;
                            break;
                        }
                        i25++;
                    }
                    jmb jmbVar9 = (jmb) obj4;
                    if (jmbVar9 != null && !jmbVar9.q()) {
                        jmbVar9.a();
                        uf4Var.o0(true);
                    }
                }
            }
            i2 = 0;
            if (cmbVar == cmbVar2) {
                list = bmbVar.a;
                size2 = list.size();
                while (i4 < size2) {
                    jmbVar2 = (jmb) list.get(i4);
                    if (!q7b.E(jmbVar2)) {
                    }
                }
            }
        }
    }

    public final void M1() {
        this.O = true;
        ja3 ja3Var = null;
        if (this.M == null) {
            this.M = rn3.d(Integer.MAX_VALUE, 6, null);
        }
        i53.A(h1(), null, null, new ii((Object) this, ja3Var, (byte) 7), 3);
    }

    public final void N1(gt5 gt5Var, boolean z, c3a c3aVar, dsa dsaVar, boolean z2) {
        this.J = gt5Var;
        boolean z3 = true;
        if (this.K != z) {
            this.K = z;
            if (!z) {
                jw5 jw5Var = this.T;
                if (jw5Var != null) {
                    u1(jw5Var);
                }
                jw5 jw5Var2 = this.S;
                if (jw5Var2 != null) {
                    u1(jw5Var2);
                }
                this.T = null;
                this.S = null;
                w1();
                this.c0 = null;
            }
            z2 = true;
        }
        if (!e77.i(this.L, c3aVar)) {
            w1();
            this.L = c3aVar;
        }
        if (this.I != dsaVar) {
            this.I = dsaVar;
        } else {
            z3 = z2;
        }
        if (z3) {
            if (this.P) {
                y1();
                if (this.O) {
                    I1().j(vf4.a);
                }
                this.a0 = null;
            }
            c07 c07Var = this.c0;
            if (c07Var != null) {
                c07Var.f();
            }
        }
    }

    @Override // defpackage.nmb
    public final void W() {
        if (this.P) {
            y1();
            if (this.O) {
                I1().j(vf4.a);
            }
            this.a0 = null;
        }
        this.P = false;
    }

    @Override // defpackage.iw5
    public final String g0() {
        if (!this.K) {
            return "idle";
        }
        sy1 sy1Var = this.X;
        if (sy1Var instanceof rf4) {
            return ((rf4) sy1Var).n0() ? "waiting" : "idle";
        }
        if ((sy1Var instanceof tf4) || (sy1Var instanceof sf4)) {
            return "waiting";
        }
        return sy1Var instanceof uf4 ? "recognized" : "idle";
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.O = false;
        w1();
        this.Y = 0L;
        this.Z = 9205357640488583168L;
        jw5 jw5Var = this.T;
        if (jw5Var != null) {
            u1(jw5Var);
        }
        jw5 jw5Var2 = this.S;
        if (jw5Var2 != null) {
            u1(jw5Var2);
        }
        this.T = null;
        this.S = null;
    }

    @Override // defpackage.zg4
    public final dsa q0() {
        return this.I;
    }

    public final void w1() {
        sg4 sg4Var = this.N;
        if (sg4Var != null) {
            c3a c3aVar = this.L;
            if (c3aVar != null) {
                c3aVar.c(new rg4(sg4Var));
            }
            this.N = null;
        }
    }

    public abstract Object x1(kd kdVar, ii iiVar);

    public final void y1() {
        this.R = 0L;
        rf4 rf4Var = this.Q;
        if (rf4Var == null) {
            rf4Var = new rf4();
            this.Q = rf4Var;
        }
        rf4Var.o0(qf4.u);
        rf4Var.p0(false);
        rf4Var.q0(false);
        this.X = rf4Var;
    }

    public final void z1(jmb jmbVar, long j, tqh tqhVar) {
        sf4 sf4Var = this.W;
        if (sf4Var == null) {
            sf4Var = new sf4();
            this.W = sf4Var;
        }
        sf4Var.n0(jmbVar);
        sf4Var.o0(j);
        tqh.d(tqhVar);
        this.X = sf4Var;
    }

    public void D1(long j) {
    }
}
