package defpackage;

import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class lch {
    public static final zk4 a = new zk4(new w9e((byte) 25), (byte) 1);
    public static final zk4 b = new zk4(new w9e((byte) 26), (byte) 1);
    public static final zk4 c = new zk4(new w9e((byte) 27), (byte) 1);
    public static final zk4 d = new zk4(new w9e((byte) 28), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c9 A[ORIG_RETURN, RETURN] */
    public static final void a(final ech echVar, final Set set, Object obj, uu5 uu5Var, final int i, final int i2) {
        final Object obj2;
        f0d f0dVarW;
        ut5 ut5Var;
        Object obj3;
        bch bchVar;
        boolean zI;
        Object gybVar;
        bch bchVar2;
        set.getClass();
        uu5Var.k0(1342528251);
        int i3 = i | (uu5Var.g(set) ? 32 : 16) | (((i2 & 4) == 0 && uu5Var.i(obj)) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    obj3 = echVar;
                }
                uu5Var.s();
                bchVar = (bch) uu5Var.k(a);
                if (bchVar == null) {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    }
                    final byte b2 = 0;
                    final Object obj4 = obj3;
                    ut5Var = new ut5(echVar, set, obj4, i, i2, b2) { // from class: ich
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ ech t;
                        public final /* synthetic */ Set u;
                        public final /* synthetic */ Object v;
                        public final /* synthetic */ byte w;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.q = b2;
                            this.w = i2;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj5, Object obj6) {
                            byte b3 = this.q;
                            woi woiVar = woi.a;
                            switch (b3) {
                                case 0:
                                    ((Integer) obj6).getClass();
                                    int iK = nal.K(7);
                                    lch.a(this.t, this.u, this.v, (uu5) obj5, iK, this.w);
                                    break;
                                default:
                                    ((Integer) obj6).getClass();
                                    int iK2 = nal.K(7);
                                    lch.a(this.t, this.u, this.v, (uu5) obj5, iK2, this.w);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    zI = uu5Var.i(bchVar) | ((i3 & 112) == 32) | uu5Var.i(obj3);
                    Object objT = uu5Var.T();
                    if (!zI || objT == a13.a) {
                        gybVar = new gyb((Object) bchVar, (Object) echVar, (Object) set, obj3, (byte) 16);
                        bchVar2 = bchVar;
                        uu5Var.t0(gybVar);
                    } else {
                        gybVar = objT;
                        bchVar2 = bchVar;
                    }
                    jn4.f(bchVar2, echVar, set, obj3, (gt5) gybVar, uu5Var);
                    obj2 = obj3;
                }
                f0dVarW.d = ut5Var;
            }
            uu5Var.b0();
            if ((i2 & 4) != 0) {
                i3 &= -897;
            }
            obj3 = obj;
            uu5Var.s();
            bchVar = (bch) uu5Var.k(a);
            if (bchVar == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    return;
                }
                final byte b3 = 0;
                final Object obj5 = obj3;
                ut5Var = new ut5(echVar, set, obj5, i, i2, b3) { // from class: ich
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ ech t;
                    public final /* synthetic */ Set u;
                    public final /* synthetic */ Object v;
                    public final /* synthetic */ byte w;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.q = b3;
                        this.w = i2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj6, Object obj7) {
                        byte b4 = this.q;
                        woi woiVar = woi.a;
                        switch (b4) {
                            case 0:
                                ((Integer) obj7).getClass();
                                int iK = nal.K(7);
                                lch.a(this.t, this.u, this.v, (uu5) obj6, iK, this.w);
                                break;
                            default:
                                ((Integer) obj7).getClass();
                                int iK2 = nal.K(7);
                                lch.a(this.t, this.u, this.v, (uu5) obj6, iK2, this.w);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                zI = uu5Var.i(bchVar) | ((i3 & 112) == 32) | uu5Var.i(obj3);
                Object objT2 = uu5Var.T();
                if (zI) {
                    gybVar = new gyb((Object) bchVar, (Object) echVar, (Object) set, obj3, (byte) 16);
                    bchVar2 = bchVar;
                    uu5Var.t0(gybVar);
                } else {
                    gybVar = new gyb((Object) bchVar, (Object) echVar, (Object) set, obj3, (byte) 16);
                    bchVar2 = bchVar;
                    uu5Var.t0(gybVar);
                }
                jn4.f(bchVar2, echVar, set, obj3, (gt5) gybVar, uu5Var);
                obj2 = obj3;
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        obj2 = obj;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b4 = 1;
            ut5Var = new ut5(echVar, set, obj2, i, i2, b4) { // from class: ich
                public final /* synthetic */ byte q;
                public final /* synthetic */ ech t;
                public final /* synthetic */ Set u;
                public final /* synthetic */ Object v;
                public final /* synthetic */ byte w;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.q = b4;
                    this.w = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj6, Object obj7) {
                    byte b5 = this.q;
                    woi woiVar = woi.a;
                    switch (b5) {
                        case 0:
                            ((Integer) obj7).getClass();
                            int iK = nal.K(7);
                            lch.a(this.t, this.u, this.v, (uu5) obj6, iK, this.w);
                            break;
                        default:
                            ((Integer) obj7).getClass();
                            int iK2 = nal.K(7);
                            lch.a(this.t, this.u, this.v, (uu5) obj6, iK2, this.w);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void b(final ech echVar, final Set set, uu5 uu5Var, final int i) {
        final ech echVar2;
        final Set set2;
        uu5 uu5Var2;
        set.getClass();
        uu5Var.k0(-1537984996);
        int i2 = (uu5Var.g(set) ? 32 : 16) | i;
        final byte b2 = 0;
        final byte b3 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            bch bchVar = (bch) uu5Var.k(a);
            if (bchVar == null) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5(echVar, set, i, b2) { // from class: gch
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ ech t;
                        public final /* synthetic */ Set u;

                        {
                            this.q = b2;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = this.q;
                            woi woiVar = woi.a;
                            Set set3 = this.u;
                            ech echVar3 = this.t;
                            uu5 uu5Var3 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    lch.b(echVar3, set3, uu5Var3, nal.K(7));
                                    break;
                                default:
                                    lch.b(echVar3, set3, uu5Var3, nal.K(7));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new Object();
                uu5Var.t0(objT);
            }
            Object obj = objT;
            boolean zI = uu5Var.i(bchVar) | uu5Var.i(obj);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new dng(bchVar, echVar, obj, (byte) 8);
                uu5Var.t0(objT2);
            }
            jn4.e(bchVar, echVar, obj, (gt5) objT2, uu5Var);
            echVar2 = echVar;
            set2 = set;
            uu5Var2 = uu5Var;
            a(echVar2, set2, obj, uu5Var2, i2 & 126, 0);
        } else {
            echVar2 = echVar;
            set2 = set;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new ut5(echVar2, set2, i, b3) { // from class: gch
                public final /* synthetic */ byte q;
                public final /* synthetic */ ech t;
                public final /* synthetic */ Set u;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    Set set3 = this.u;
                    ech echVar3 = this.t;
                    uu5 uu5Var3 = (uu5) obj2;
                    ((Integer) obj3).getClass();
                    switch (b4) {
                        case 0:
                            lch.b(echVar3, set3, uu5Var3, nal.K(7));
                            break;
                        default:
                            lch.b(echVar3, set3, uu5Var3, nal.K(7));
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }

    public static final void c(final boolean z, final boolean z2, final boolean z3, final et5 et5Var, final et5 et5Var2, sr9 sr9Var, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-762741275);
        int i2 = i | (uu5Var.h(z) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16) | (uu5Var.h(z3) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192) | 196608;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            boolean z4 = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == jy1Var) {
                objT2 = new kch(z, z2, e4aVar, null);
                uu5Var.t0(objT2);
            }
            jn4.i(boolValueOf, boolValueOf2, (ut5) objT2, uu5Var);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            ih ihVar = (ih) uu5Var.k(v8k.e);
            WeakHashMap weakHashMap = mak.w;
            float fA = nal.c(e9e.j(uu5Var).e, uu5Var).a();
            boolean z5 = ihVar.b;
            float f = 16.0f;
            float f2 = fA + ((z5 || !z3) ? 16.0f : dm1.f + 12.0f + 0.0f) + 0.0f;
            if (z5 && z3) {
                f = 96.0f;
            }
            sr9 sr9VarK = sr9VarF.K(leg.J0(pr9Var, f, 0.0f, 16.0f, f2, 2));
            wa9 wa9VarC = tn1.c(xe8.B, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            g06.b(((Boolean) e4aVar.getValue()).booleanValue(), null, ul8.N(-774096370, new oa0(et5Var, et5Var2), uu5Var), uu5Var, 384);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(z, z2, z3, et5Var, et5Var2, sr9Var2, i) { // from class: hch
                public final /* synthetic */ boolean q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ et5 w;
                public final /* synthetic */ sr9 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    lch.c(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final boolean d(boolean z, boolean z2, boolean z3) {
        return z && z2 && !z3;
    }
}
