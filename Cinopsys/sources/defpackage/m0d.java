package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m0d extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0d(ss7 ss7Var, ds7 ds7Var, hc3 hc3Var, ut5 ut5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = ss7Var;
        this.B = ds7Var;
        this.C = hc3Var;
        this.D = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((m0d) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.C;
        Object obj4 = this.B;
        switch (b) {
            case 0:
                m0d m0dVar = new m0d((p0d) obj4, (o0d) obj3, (xr9) obj2, ja3Var);
                m0dVar.A = obj;
                return m0dVar;
            default:
                return new m0d((ss7) this.A, (ds7) obj4, (hc3) obj3, (ut5) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d5 A[Catch: all -> 0x0247, TRY_ENTER, TryCatch #4 {all -> 0x0247, blocks: (B:106:0x01d5, B:108:0x01d9, B:109:0x01db, B:111:0x01e1, B:127:0x0218, B:129:0x021c, B:130:0x021e, B:132:0x0224), top: B:163:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01d9 A[Catch: all -> 0x0247, TryCatch #4 {all -> 0x0247, blocks: (B:106:0x01d5, B:108:0x01d9, B:109:0x01db, B:111:0x01e1, B:127:0x0218, B:129:0x021c, B:130:0x021e, B:132:0x0224), top: B:163:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01e1 A[Catch: all -> 0x0247, TRY_LEAVE, TryCatch #4 {all -> 0x0247, blocks: (B:106:0x01d5, B:108:0x01d9, B:109:0x01db, B:111:0x01e1, B:127:0x0218, B:129:0x021c, B:130:0x021e, B:132:0x0224), top: B:163:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:127:0x0218 A[Catch: all -> 0x0247, TRY_ENTER, TryCatch #4 {all -> 0x0247, blocks: (B:106:0x01d5, B:108:0x01d9, B:109:0x01db, B:111:0x01e1, B:127:0x0218, B:129:0x021c, B:130:0x021e, B:132:0x0224), top: B:163:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:129:0x021c A[Catch: all -> 0x0247, TryCatch #4 {all -> 0x0247, blocks: (B:106:0x01d5, B:108:0x01d9, B:109:0x01db, B:111:0x01e1, B:127:0x0218, B:129:0x021c, B:130:0x021e, B:132:0x0224), top: B:163:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0224 A[Catch: all -> 0x0247, TRY_LEAVE, TryCatch #4 {all -> 0x0247, blocks: (B:106:0x01d5, B:108:0x01d9, B:109:0x01db, B:111:0x01e1, B:127:0x0218, B:129:0x021c, B:130:0x021e, B:132:0x0224), top: B:163:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0240  */
    /* JADX WARN: Code duplicated, block: B:164:0x017a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:90:0x0187 A[Catch: all -> 0x0206, TryCatch #3 {all -> 0x0206, blocks: (B:84:0x0173, B:85:0x0179, B:87:0x017e, B:88:0x017f, B:90:0x0187, B:92:0x0195, B:94:0x019b, B:97:0x01a1, B:98:0x01a4, B:99:0x01a7, B:100:0x01aa, B:123:0x020c, B:124:0x020d, B:86:0x017a), top: B:162:0x0173, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0195 A[Catch: all -> 0x0206, TryCatch #3 {all -> 0x0206, blocks: (B:84:0x0173, B:85:0x0179, B:87:0x017e, B:88:0x017f, B:90:0x0187, B:92:0x0195, B:94:0x019b, B:97:0x01a1, B:98:0x01a4, B:99:0x01a7, B:100:0x01aa, B:123:0x020c, B:124:0x020d, B:86:0x017a), top: B:162:0x0173, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x019b A[Catch: all -> 0x0206, TryCatch #3 {all -> 0x0206, blocks: (B:84:0x0173, B:85:0x0179, B:87:0x017e, B:88:0x017f, B:90:0x0187, B:92:0x0195, B:94:0x019b, B:97:0x01a1, B:98:0x01a4, B:99:0x01a7, B:100:0x01aa, B:123:0x020c, B:124:0x020d, B:86:0x017a), top: B:162:0x0173, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x019e  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a1 A[Catch: all -> 0x0206, TryCatch #3 {all -> 0x0206, blocks: (B:84:0x0173, B:85:0x0179, B:87:0x017e, B:88:0x017f, B:90:0x0187, B:92:0x0195, B:94:0x019b, B:97:0x01a1, B:98:0x01a4, B:99:0x01a7, B:100:0x01aa, B:123:0x020c, B:124:0x020d, B:86:0x017a), top: B:162:0x0173, inners: #5 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x0187, please report this as an issue */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        n5g n5gVar;
        eeb eebVar;
        eeb eebVarD;
        u97 u97Var;
        Throwable th;
        bh bhVar;
        p0d p0dVar;
        List listJ;
        int size;
        int i;
        oy0 oy0Var;
        int i2;
        f0d f0dVar;
        p0d p0dVar2;
        jy1 jy1Var;
        n5g n5gVar2;
        eeb eebVar2;
        eeb eebVarF;
        p0d p0dVar3;
        jy1 jy1Var2;
        n5g n5gVar3;
        eeb eebVar3;
        eeb eebVarF2;
        o1d o1dVar;
        Throwable th2;
        o1d o1dVar2;
        cs7 cs7Var;
        cs7 cs7Var2;
        cs7 cs7Var3;
        u97 u97Var2;
        ls7 ls7Var;
        u97 u97Var3;
        ls7 ls7Var2;
        ja3 ja3Var = null;
        switch (this.w) {
            case 0:
                hc3 hc3Var = (hc3) this.A;
                jc3 jc3Var = jc3.q;
                boolean z = this.x;
                try {
                    if (z) {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        bhVar = (bh) this.z;
                        u97Var = (u97) this.y;
                        try {
                            d26.N(obj);
                            bhVar.d();
                            p0dVar3 = (p0d) this.B;
                            synchronized (p0dVar3.d) {
                                if (p0dVar3.e == u97Var) {
                                    p0dVar3.e = null;
                                }
                                if (p0dVar3.D() != null) {
                                    g13.a("called outside of runRecomposeAndApplyChanges");
                                }
                            }
                            n5g n5gVar4 = p0d.A;
                            jy1Var2 = ((p0d) this.B).z;
                            do {
                                n5gVar3 = p0d.A;
                                eebVar3 = (eeb) n5gVar3.getValue();
                                eebVarF2 = eebVar3.f(jy1Var2);
                                if (eebVar3 != eebVarF2) {
                                }
                                return woi.a;
                            } while (!n5gVar3.i(eebVar3, eebVarF2));
                            return woi.a;
                        } catch (Throwable th3) {
                            th = th3;
                            bhVar.d();
                            p0dVar2 = (p0d) this.B;
                            synchronized (p0dVar2.d) {
                                if (p0dVar2.e == u97Var) {
                                    p0dVar2.e = null;
                                }
                                if (p0dVar2.D() != null) {
                                    g13.a("called outside of runRecomposeAndApplyChanges");
                                }
                            }
                            n5g n5gVar5 = p0d.A;
                            jy1Var = ((p0d) this.B).z;
                            do {
                                n5gVar2 = p0d.A;
                                eebVar2 = (eeb) n5gVar2.getValue();
                                eebVarF = eebVar2.f(jy1Var);
                                if (eebVar2 != eebVarF) {
                                    throw th;
                                }
                            } while (!n5gVar2.i(eebVar2, eebVarF));
                            throw th;
                        }
                    }
                    d26.N(obj);
                    u97 u97VarX = ick.X(hc3Var.i());
                    p0d p0dVar4 = (p0d) this.B;
                    n5g n5gVar6 = p0d.A;
                    synchronized (p0dVar4.d) {
                        Throwable th4 = p0dVar4.f;
                        if (th4 != null) {
                            throw th4;
                        }
                        if (((j0d) p0dVar4.v.getValue()).compareTo(j0d.t) <= 0) {
                            throw new IllegalStateException("Recomposer shut down");
                        }
                        if (p0dVar4.e != null) {
                            throw new IllegalStateException("Recomposer already running");
                        }
                        p0dVar4.e = u97VarX;
                        if (p0dVar4.D() != null) {
                            g13.a("called outside of runRecomposeAndApplyChanges");
                        }
                    }
                    m0 m0Var = new m0((p0d) this.B, (byte) 7);
                    xyf.b(xyf.a);
                    synchronized (xyf.d) {
                        xyf.i = ql2.g1(xyf.i, m0Var);
                    }
                    bh bhVar2 = new bh(m0Var, (byte) 9);
                    jy1 jy1Var3 = ((p0d) this.B).z;
                    try {
                        do {
                            n5gVar = p0d.A;
                            eebVar = (eeb) n5gVar.getValue();
                            eebVarD = eebVar.d(jy1Var3);
                            if (eebVar != eebVarD) {
                            }
                            p0dVar = (p0d) this.B;
                            synchronized (p0dVar.d) {
                                listJ = p0dVar.J();
                            }
                            size = listJ.size();
                            for (i = 0; i < size; i++) {
                                for (Object obj2 : ((r13) listJ.get(i)).x.u) {
                                    if (obj2 instanceof f0d) {
                                        f0dVar = (f0d) obj2;
                                    } else {
                                        f0dVar = null;
                                    }
                                    if (f0dVar != null) {
                                        f0dVar.b();
                                    }
                                }
                            }
                            oy0Var = new oy0((byte) 21, ja3Var, this.C, this.D);
                            this.A = null;
                            this.y = u97VarX;
                            this.z = bhVar2;
                            this.x = true;
                            if (bv3.q(this, oy0Var) == jc3Var) {
                                return jc3Var;
                            }
                            u97Var = u97VarX;
                            bhVar = bhVar2;
                            bhVar.d();
                            p0dVar3 = (p0d) this.B;
                            synchronized (p0dVar3.d) {
                                if (p0dVar3.e == u97Var) {
                                    p0dVar3.e = null;
                                }
                                if (p0dVar3.D() != null) {
                                    g13.a("called outside of runRecomposeAndApplyChanges");
                                }
                                n5g n5gVar7 = p0d.A;
                                jy1Var2 = ((p0d) this.B).z;
                                do {
                                    n5gVar3 = p0d.A;
                                    eebVar3 = (eeb) n5gVar3.getValue();
                                    eebVarF2 = eebVar3.f(jy1Var2);
                                    if (eebVar3 != eebVarF2) {
                                    }
                                    return woi.a;
                                } while (!n5gVar3.i(eebVar3, eebVarF2));
                                return woi.a;
                            }
                        } while (!n5gVar.i(eebVar, eebVarD));
                        p0dVar = (p0d) this.B;
                        synchronized (p0dVar.d) {
                            listJ = p0dVar.J();
                            size = listJ.size();
                            while (i < size) {
                                while (i2 < r9) {
                                    if (obj2 instanceof f0d) {
                                        f0dVar = (f0d) obj2;
                                    } else {
                                        f0dVar = null;
                                    }
                                    if (f0dVar != null) {
                                        f0dVar.b();
                                    }
                                }
                            }
                            oy0Var = new oy0((byte) 21, ja3Var, this.C, this.D);
                            this.A = null;
                            this.y = u97VarX;
                            this.z = bhVar2;
                            this.x = true;
                            if (bv3.q(this, oy0Var) == jc3Var) {
                                return jc3Var;
                            }
                            u97Var = u97VarX;
                            bhVar = bhVar2;
                            bhVar.d();
                            p0dVar3 = (p0d) this.B;
                            synchronized (p0dVar3.d) {
                                if (p0dVar3.e == u97Var) {
                                    p0dVar3.e = null;
                                }
                                if (p0dVar3.D() != null) {
                                    g13.a("called outside of runRecomposeAndApplyChanges");
                                }
                                n5g n5gVar8 = p0d.A;
                                jy1Var2 = ((p0d) this.B).z;
                                do {
                                    n5gVar3 = p0d.A;
                                    eebVar3 = (eeb) n5gVar3.getValue();
                                    eebVarF2 = eebVar3.f(jy1Var2);
                                    if (eebVar3 != eebVarF2) {
                                    }
                                    return woi.a;
                                } while (!n5gVar3.i(eebVar3, eebVarF2));
                                return woi.a;
                            }
                        }
                    } catch (Throwable th5) {
                        u97Var = u97VarX;
                        th = th5;
                        bhVar = bhVar2;
                        bhVar.d();
                        p0dVar2 = (p0d) this.B;
                        synchronized (p0dVar2.d) {
                            if (p0dVar2.e == u97Var) {
                                p0dVar2.e = null;
                            }
                            if (p0dVar2.D() != null) {
                                g13.a("called outside of runRecomposeAndApplyChanges");
                            }
                            n5g n5gVar9 = p0d.A;
                            jy1Var = ((p0d) this.B).z;
                            do {
                                n5gVar2 = p0d.A;
                                eebVar2 = (eeb) n5gVar2.getValue();
                                eebVarF = eebVar2.f(jy1Var);
                                if (eebVar2 != eebVarF) {
                                    throw th;
                                }
                            } while (!n5gVar2.i(eebVar2, eebVarF));
                            throw th;
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            default:
                woi woiVar = woi.a;
                ss7 ss7Var = (ss7) this.A;
                jc3 jc3Var2 = jc3.q;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    if (ss7Var.i != ds7.q) {
                        o1d o1dVar3 = new o1d();
                        o1d o1dVar4 = new o1d();
                        try {
                            ds7 ds7Var = (ds7) this.B;
                            hc3 hc3Var2 = (hc3) this.C;
                            ut5 ut5Var = (ut5) this.D;
                            this.y = o1dVar3;
                            this.z = o1dVar4;
                            this.x = true;
                            fy1 fy1Var = new fy1(1, ayc.J(this));
                            fy1Var.w();
                            cs7.Companion.getClass();
                            int iOrdinal = ds7Var.ordinal();
                            if (iOrdinal == 2) {
                                cs7Var = cs7.ON_CREATE;
                            } else if (iOrdinal != 3) {
                                cs7Var = iOrdinal != 4 ? null : cs7.ON_RESUME;
                            } else {
                                cs7Var = cs7.ON_START;
                            }
                            int iOrdinal2 = ds7Var.ordinal();
                            if (iOrdinal2 == 2) {
                                cs7Var2 = cs7.ON_DESTROY;
                            } else if (iOrdinal2 != 3) {
                                if (iOrdinal2 != 4) {
                                    cs7Var3 = null;
                                } else {
                                    cs7Var2 = cs7.ON_PAUSE;
                                }
                                j9d j9dVar = new j9d(cs7Var, o1dVar3, hc3Var2, cs7Var3, fy1Var, new v4a(), ut5Var);
                                o1dVar4.q = j9dVar;
                                ss7Var.a(j9dVar);
                                if (fy1Var.t() == jc3Var2) {
                                    return jc3Var2;
                                }
                                o1dVar = o1dVar4;
                                o1dVar2 = o1dVar3;
                                u97Var3 = (u97) o1dVar2.q;
                                if (u97Var3 != null) {
                                    u97Var3.l(null);
                                }
                                ls7Var2 = (ls7) o1dVar.q;
                                if (ls7Var2 != null) {
                                    ss7Var.f(ls7Var2);
                                }
                            } else {
                                cs7Var2 = cs7.ON_STOP;
                            }
                            cs7Var3 = cs7Var2;
                            j9d j9dVar2 = new j9d(cs7Var, o1dVar3, hc3Var2, cs7Var3, fy1Var, new v4a(), ut5Var);
                            o1dVar4.q = j9dVar2;
                            ss7Var.a(j9dVar2);
                            if (fy1Var.t() == jc3Var2) {
                                return jc3Var2;
                            }
                            o1dVar = o1dVar4;
                            o1dVar2 = o1dVar3;
                            u97Var3 = (u97) o1dVar2.q;
                            if (u97Var3 != null) {
                                u97Var3.l(null);
                            }
                            ls7Var2 = (ls7) o1dVar.q;
                            if (ls7Var2 != null) {
                                ss7Var.f(ls7Var2);
                            }
                        } catch (Throwable th7) {
                            o1dVar = o1dVar4;
                            th2 = th7;
                            o1dVar2 = o1dVar3;
                            u97Var2 = (u97) o1dVar2.q;
                            if (u97Var2 != null) {
                                u97Var2.l(null);
                            }
                            ls7Var = (ls7) o1dVar.q;
                            if (ls7Var != null) {
                                throw th2;
                            }
                            ss7Var.f(ls7Var);
                            throw th2;
                        }
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    o1dVar = (o1d) this.z;
                    o1dVar2 = (o1d) this.y;
                    try {
                        d26.N(obj);
                        u97Var3 = (u97) o1dVar2.q;
                        if (u97Var3 != null) {
                            u97Var3.l(null);
                        }
                        ls7Var2 = (ls7) o1dVar.q;
                        if (ls7Var2 != null) {
                            ss7Var.f(ls7Var2);
                        }
                    } catch (Throwable th8) {
                        th2 = th8;
                        u97Var2 = (u97) o1dVar2.q;
                        if (u97Var2 != null) {
                            u97Var2.l(null);
                        }
                        ls7Var = (ls7) o1dVar.q;
                        if (ls7Var != null) {
                            throw th2;
                        }
                        ss7Var.f(ls7Var);
                        throw th2;
                    }
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0d(p0d p0dVar, o0d o0dVar, xr9 xr9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = p0dVar;
        this.C = o0dVar;
        this.D = xr9Var;
    }
}
