package defpackage;

import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class m69 implements y01 {
    public final jm8 a;
    public final t69 b;
    public final e29 c;
    public final wu4 d;
    public final p09 e;
    public final w59 f;
    public final jt8 g;
    public final sp8 h;
    public final l99 i;
    public final hth j;
    public final gw8 k;
    public final zsg l;
    public final xx8 m;
    public final my8 n;
    public final i59 o;
    public final qgh p;
    public final ef8 q;
    public final n5g r;

    public m69(jm8 jm8Var, t69 t69Var, e29 e29Var, wu4 wu4Var, p09 p09Var, w59 w59Var, jt8 jt8Var, sp8 sp8Var, l99 l99Var, hth hthVar, gw8 gw8Var, zsg zsgVar, xx8 xx8Var, my8 my8Var, i59 i59Var, qgh qghVar) {
        jm8Var.getClass();
        t69Var.getClass();
        e29Var.getClass();
        wu4Var.getClass();
        p09Var.getClass();
        w59Var.getClass();
        jt8Var.getClass();
        sp8Var.getClass();
        l99Var.getClass();
        hthVar.getClass();
        gw8Var.getClass();
        zsgVar.getClass();
        xx8Var.getClass();
        my8Var.getClass();
        i59Var.getClass();
        qghVar.getClass();
        this.a = jm8Var;
        this.b = t69Var;
        this.c = e29Var;
        this.d = wu4Var;
        this.e = p09Var;
        this.f = w59Var;
        this.g = jt8Var;
        this.h = sp8Var;
        this.i = l99Var;
        this.j = hthVar;
        this.k = gw8Var;
        this.l = zsgVar;
        this.m = xx8Var;
        this.n = my8Var;
        this.o = i59Var;
        this.p = qghVar;
        this.q = new ef8("MdblistSyncOrchestrator");
        this.r = o5g.a(atg.a);
        ov0 ov0Var = wv0.Companion;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd A[Catch: all -> 0x0108, TryCatch #1 {all -> 0x0108, blocks: (B:15:0x0037, B:46:0x00c9, B:48:0x00dd, B:49:0x00e9, B:51:0x00fa, B:54:0x0101), top: B:67:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa A[Catch: all -> 0x0108, TryCatch #1 {all -> 0x0108, blocks: (B:15:0x0037, B:46:0x00c9, B:48:0x00dd, B:49:0x00e9, B:51:0x00fa, B:54:0x0101), top: B:67:0x0037 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [y59] */
    /* JADX WARN: Type inference failed for: r9v1, types: [y59] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.y01
    public final Object b(ja3 ja3Var) throws Throwable {
        f69 f69Var;
        dtg btgVar;
        Throwable th;
        dtg dtgVar;
        boolean zBooleanValue;
        Object objF;
        boolean z;
        xw8 xw8Var;
        Object objC;
        xw8 xw8Var2;
        xw8 xw8Var3;
        qgh qghVar;
        z59 z59Var;
        xw8 xw8Var4;
        int iC;
        int iA;
        if (ja3Var instanceof f69) {
            f69Var = (f69) ja3Var;
            int i = f69Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                f69Var.B = i - Integer.MIN_VALUE;
            } else {
                f69Var = new f69(this, (la3) ja3Var);
            }
        } else {
            f69Var = new f69(this, (la3) ja3Var);
        }
        Object obj = f69Var.z;
        int i2 = f69Var.B;
        Object[] objArr = 0;
        xx8 xx8Var = this.m;
        final byte b = 1;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            dtg dtgVar2 = atg.a;
            try {
                f69Var.v = dtgVar2;
                f69Var.B = 1;
                Object objH = h(f69Var);
                if (objH != obj2) {
                    dtgVar = dtgVar2;
                    obj = objH;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    final Object[] objArr2 = objArr == true ? 1 : 0;
                    ?? r9 = new vt5(this) { // from class: y59
                        public final /* synthetic */ m69 t;

                        {
                            this.t = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj3, Object obj4, Object obj5) {
                            byte b2 = objArr2;
                            woi woiVar = woi.a;
                            m69 m69Var = this.t;
                            int iIntValue = ((Integer) obj3).intValue();
                            int iIntValue2 = ((Integer) obj4).intValue();
                            String str = (String) obj5;
                            switch (b2) {
                                case 0:
                                    m69Var.m(new ctg(cng.A, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                    break;
                                default:
                                    m69Var.m(new ctg(cng.B, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    f69Var.v = dtgVar;
                    f69Var.y = zBooleanValue;
                    f69Var.B = 2;
                    objF = xx8Var.f(zBooleanValue, r9, f69Var);
                    if (objF != obj2) {
                        z = zBooleanValue;
                        obj = objF;
                        xw8Var = (xw8) obj;
                        ?? r10 = new vt5(this) { // from class: y59
                            public final /* synthetic */ m69 t;

                            {
                                this.t = this;
                            }

                            @Override // defpackage.vt5
                            public final Object g(Object obj3, Object obj4, Object obj5) {
                                byte b2 = b;
                                woi woiVar = woi.a;
                                m69 m69Var = this.t;
                                int iIntValue = ((Integer) obj3).intValue();
                                int iIntValue2 = ((Integer) obj4).intValue();
                                String str = (String) obj5;
                                switch (b2) {
                                    case 0:
                                        m69Var.m(new ctg(cng.A, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                        break;
                                    default:
                                        m69Var.m(new ctg(cng.B, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        f69Var.v = dtgVar;
                        f69Var.w = xw8Var;
                        f69Var.y = z;
                        f69Var.B = 3;
                        objC = xx8Var.c(z, r10, f69Var);
                        if (objC != obj2) {
                            xw8Var2 = xw8Var;
                            obj = objC;
                            xw8Var3 = (xw8) obj;
                            qghVar = this.p;
                            z59Var = new z59(this, (byte) 0);
                            f69Var.v = dtgVar;
                            f69Var.w = xw8Var2;
                            f69Var.x = xw8Var3;
                            f69Var.y = z;
                            f69Var.B = 4;
                            if (qghVar.d(z59Var, f69Var) != obj2) {
                                btgVar = dtgVar;
                                xw8Var4 = xw8Var3;
                                iC = xw8Var2.c() + xw8Var4.c();
                                iA = xw8Var2.a() + xw8Var4.a();
                                if (iA > 0) {
                                    gu3 gu3Var = gu3.a;
                                    btgVar = new btg(iC, iA, gu3.A());
                                }
                                v1d v1dVar = new v1d(iC, xw8Var2.d() + xw8Var4.d(), iA, !xw8Var2.b() || xw8Var4.b());
                                m(btgVar);
                                return v1dVar;
                            }
                        }
                    }
                }
                return obj2;
            } catch (Throwable th2) {
                btgVar = dtgVar2;
                th = th2;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    boolean z2 = f69Var.y;
                    dtg dtgVar3 = f69Var.v;
                    try {
                        d26.N(obj);
                        z = z2;
                        dtgVar = dtgVar3;
                        xw8Var = (xw8) obj;
                        ?? r11 = new vt5(this) { // from class: y59
                            public final /* synthetic */ m69 t;

                            {
                                this.t = this;
                            }

                            @Override // defpackage.vt5
                            public final Object g(Object obj3, Object obj4, Object obj5) {
                                byte b2 = b;
                                woi woiVar = woi.a;
                                m69 m69Var = this.t;
                                int iIntValue = ((Integer) obj3).intValue();
                                int iIntValue2 = ((Integer) obj4).intValue();
                                String str = (String) obj5;
                                switch (b2) {
                                    case 0:
                                        m69Var.m(new ctg(cng.A, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                        break;
                                    default:
                                        m69Var.m(new ctg(cng.B, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        f69Var.v = dtgVar;
                        f69Var.w = xw8Var;
                        f69Var.y = z;
                        f69Var.B = 3;
                        objC = xx8Var.c(z, r11, f69Var);
                        if (objC != obj2) {
                            xw8Var2 = xw8Var;
                            obj = objC;
                            xw8Var3 = (xw8) obj;
                            qghVar = this.p;
                            z59Var = new z59(this, (byte) 0);
                            f69Var.v = dtgVar;
                            f69Var.w = xw8Var2;
                            f69Var.x = xw8Var3;
                            f69Var.y = z;
                            f69Var.B = 4;
                            if (qghVar.d(z59Var, f69Var) != obj2) {
                                btgVar = dtgVar;
                                xw8Var4 = xw8Var3;
                                iC = xw8Var2.c() + xw8Var4.c();
                                iA = xw8Var2.a() + xw8Var4.a();
                                if (iA > 0) {
                                    gu3 gu3Var2 = gu3.a;
                                    btgVar = new btg(iC, iA, gu3.A());
                                }
                                v1d v1dVar2 = new v1d(iC, xw8Var2.d() + xw8Var4.d(), iA, !xw8Var2.b() || xw8Var4.b());
                                m(btgVar);
                                return v1dVar2;
                            }
                        }
                        return obj2;
                    } catch (Throwable th3) {
                        th = th3;
                        btgVar = dtgVar3;
                    }
                } else if (i2 == 3) {
                    boolean z3 = f69Var.y;
                    xw8Var2 = f69Var.w;
                    dtg dtgVar4 = f69Var.v;
                    try {
                        d26.N(obj);
                        z = z3;
                        dtgVar = dtgVar4;
                        xw8Var3 = (xw8) obj;
                        qghVar = this.p;
                        z59Var = new z59(this, (byte) 0);
                        f69Var.v = dtgVar;
                        f69Var.w = xw8Var2;
                        f69Var.x = xw8Var3;
                        f69Var.y = z;
                        f69Var.B = 4;
                        if (qghVar.d(z59Var, f69Var) != obj2) {
                            btgVar = dtgVar;
                            xw8Var4 = xw8Var3;
                            iC = xw8Var2.c() + xw8Var4.c();
                            iA = xw8Var2.a() + xw8Var4.a();
                            if (iA > 0) {
                                gu3 gu3Var3 = gu3.a;
                                btgVar = new btg(iC, iA, gu3.A());
                            }
                            v1d v1dVar3 = new v1d(iC, xw8Var2.d() + xw8Var4.d(), iA, !xw8Var2.b() || xw8Var4.b());
                            m(btgVar);
                            return v1dVar3;
                        }
                        return obj2;
                    } catch (Throwable th4) {
                        th = th4;
                        btgVar = dtgVar4;
                    }
                } else {
                    if (i2 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xw8Var4 = f69Var.x;
                    xw8Var2 = f69Var.w;
                    btgVar = f69Var.v;
                    try {
                        d26.N(obj);
                        iC = xw8Var2.c() + xw8Var4.c();
                        iA = xw8Var2.a() + xw8Var4.a();
                        if (iA > 0) {
                            gu3 gu3Var4 = gu3.a;
                            btgVar = new btg(iC, iA, gu3.A());
                        }
                        v1d v1dVar4 = new v1d(iC, xw8Var2.d() + xw8Var4.d(), iA, !xw8Var2.b() || xw8Var4.b());
                        m(btgVar);
                        return v1dVar4;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                m(btgVar);
                throw th;
            }
            dtgVar = f69Var.v;
            try {
                d26.N(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
                final byte objArr3 = objArr == true ? 1 : 0;
                ?? r12 = new vt5(this) { // from class: y59
                    public final /* synthetic */ m69 t;

                    {
                        this.t = this;
                    }

                    @Override // defpackage.vt5
                    public final Object g(Object obj3, Object obj4, Object obj5) {
                        byte b2 = objArr3;
                        woi woiVar = woi.a;
                        m69 m69Var = this.t;
                        int iIntValue = ((Integer) obj3).intValue();
                        int iIntValue2 = ((Integer) obj4).intValue();
                        String str = (String) obj5;
                        switch (b2) {
                            case 0:
                                m69Var.m(new ctg(cng.A, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                break;
                            default:
                                m69Var.m(new ctg(cng.B, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                break;
                        }
                        return woiVar;
                    }
                };
                f69Var.v = dtgVar;
                f69Var.y = zBooleanValue;
                f69Var.B = 2;
                objF = xx8Var.f(zBooleanValue, r12, f69Var);
                if (objF != obj2) {
                    z = zBooleanValue;
                    obj = objF;
                    xw8Var = (xw8) obj;
                    ?? r13 = new vt5(this) { // from class: y59
                        public final /* synthetic */ m69 t;

                        {
                            this.t = this;
                        }

                        @Override // defpackage.vt5
                        public final Object g(Object obj3, Object obj4, Object obj5) {
                            byte b2 = b;
                            woi woiVar = woi.a;
                            m69 m69Var = this.t;
                            int iIntValue = ((Integer) obj3).intValue();
                            int iIntValue2 = ((Integer) obj4).intValue();
                            String str = (String) obj5;
                            switch (b2) {
                                case 0:
                                    m69Var.m(new ctg(cng.A, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                    break;
                                default:
                                    m69Var.m(new ctg(cng.B, (nlg) null, (String) null, iIntValue, iIntValue2, str, 70));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    f69Var.v = dtgVar;
                    f69Var.w = xw8Var;
                    f69Var.y = z;
                    f69Var.B = 3;
                    objC = xx8Var.c(z, r13, f69Var);
                    if (objC != obj2) {
                        xw8Var2 = xw8Var;
                        obj = objC;
                        xw8Var3 = (xw8) obj;
                        qghVar = this.p;
                        z59Var = new z59(this, (byte) 0);
                        f69Var.v = dtgVar;
                        f69Var.w = xw8Var2;
                        f69Var.x = xw8Var3;
                        f69Var.y = z;
                        f69Var.B = 4;
                        if (qghVar.d(z59Var, f69Var) != obj2) {
                            btgVar = dtgVar;
                            xw8Var4 = xw8Var3;
                            iC = xw8Var2.c() + xw8Var4.c();
                            iA = xw8Var2.a() + xw8Var4.a();
                            if (iA > 0) {
                                gu3 gu3Var5 = gu3.a;
                                btgVar = new btg(iC, iA, gu3.A());
                            }
                            v1d v1dVar5 = new v1d(iC, xw8Var2.d() + xw8Var4.d(), iA, !xw8Var2.b() || xw8Var4.b());
                            m(btgVar);
                            return v1dVar5;
                        }
                    }
                }
                return obj2;
            } catch (Throwable th6) {
                th = th6;
                btgVar = dtgVar;
            }
        }
    }

    @Override // defpackage.y01
    public final rg5 c() {
        return rn3.s(this.r);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:133:0x02e3 A[Catch: all -> 0x03e6, TryCatch #4 {all -> 0x03e6, blocks: (B:129:0x02cf, B:131:0x02db, B:133:0x02e3, B:138:0x02f1, B:134:0x02e6, B:136:0x02ec, B:137:0x02ef), top: B:205:0x02cf }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02e6 A[Catch: all -> 0x03e6, TryCatch #4 {all -> 0x03e6, blocks: (B:129:0x02cf, B:131:0x02db, B:133:0x02e3, B:138:0x02f1, B:134:0x02e6, B:136:0x02ec, B:137:0x02ef), top: B:205:0x02cf }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02ec A[Catch: all -> 0x03e6, TryCatch #4 {all -> 0x03e6, blocks: (B:129:0x02cf, B:131:0x02db, B:133:0x02e3, B:138:0x02f1, B:134:0x02e6, B:136:0x02ec, B:137:0x02ef), top: B:205:0x02cf }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02ef A[Catch: all -> 0x03e6, TryCatch #4 {all -> 0x03e6, blocks: (B:129:0x02cf, B:131:0x02db, B:133:0x02e3, B:138:0x02f1, B:134:0x02e6, B:136:0x02ec, B:137:0x02ef), top: B:205:0x02cf }] */
    /* JADX WARN: Code duplicated, block: B:142:0x032e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0341 A[Catch: all -> 0x044e, TryCatch #7 {all -> 0x044e, blocks: (B:171:0x0415, B:148:0x036c, B:140:0x030a, B:143:0x033b, B:145:0x0341, B:149:0x037d, B:151:0x0381, B:153:0x03ac, B:158:0x03be, B:154:0x03b1, B:156:0x03b9, B:157:0x03bc, B:159:0x03cf, B:160:0x03d4, B:168:0x03f1), top: B:211:0x036c }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0365  */
    /* JADX WARN: Code duplicated, block: B:149:0x037d A[Catch: all -> 0x044e, TryCatch #7 {all -> 0x044e, blocks: (B:171:0x0415, B:148:0x036c, B:140:0x030a, B:143:0x033b, B:145:0x0341, B:149:0x037d, B:151:0x0381, B:153:0x03ac, B:158:0x03be, B:154:0x03b1, B:156:0x03b9, B:157:0x03bc, B:159:0x03cf, B:160:0x03d4, B:168:0x03f1), top: B:211:0x036c }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0381 A[Catch: all -> 0x044e, TryCatch #7 {all -> 0x044e, blocks: (B:171:0x0415, B:148:0x036c, B:140:0x030a, B:143:0x033b, B:145:0x0341, B:149:0x037d, B:151:0x0381, B:153:0x03ac, B:158:0x03be, B:154:0x03b1, B:156:0x03b9, B:157:0x03bc, B:159:0x03cf, B:160:0x03d4, B:168:0x03f1), top: B:211:0x036c }] */
    /* JADX WARN: Code duplicated, block: B:153:0x03ac A[Catch: all -> 0x044e, TryCatch #7 {all -> 0x044e, blocks: (B:171:0x0415, B:148:0x036c, B:140:0x030a, B:143:0x033b, B:145:0x0341, B:149:0x037d, B:151:0x0381, B:153:0x03ac, B:158:0x03be, B:154:0x03b1, B:156:0x03b9, B:157:0x03bc, B:159:0x03cf, B:160:0x03d4, B:168:0x03f1), top: B:211:0x036c }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03b1 A[Catch: all -> 0x044e, TryCatch #7 {all -> 0x044e, blocks: (B:171:0x0415, B:148:0x036c, B:140:0x030a, B:143:0x033b, B:145:0x0341, B:149:0x037d, B:151:0x0381, B:153:0x03ac, B:158:0x03be, B:154:0x03b1, B:156:0x03b9, B:157:0x03bc, B:159:0x03cf, B:160:0x03d4, B:168:0x03f1), top: B:211:0x036c }] */
    /* JADX WARN: Code duplicated, block: B:156:0x03b9 A[Catch: all -> 0x044e, TryCatch #7 {all -> 0x044e, blocks: (B:171:0x0415, B:148:0x036c, B:140:0x030a, B:143:0x033b, B:145:0x0341, B:149:0x037d, B:151:0x0381, B:153:0x03ac, B:158:0x03be, B:154:0x03b1, B:156:0x03b9, B:157:0x03bc, B:159:0x03cf, B:160:0x03d4, B:168:0x03f1), top: B:211:0x036c }] */
    /* JADX WARN: Code duplicated, block: B:157:0x03bc A[Catch: all -> 0x044e, TryCatch #7 {all -> 0x044e, blocks: (B:171:0x0415, B:148:0x036c, B:140:0x030a, B:143:0x033b, B:145:0x0341, B:149:0x037d, B:151:0x0381, B:153:0x03ac, B:158:0x03be, B:154:0x03b1, B:156:0x03b9, B:157:0x03bc, B:159:0x03cf, B:160:0x03d4, B:168:0x03f1), top: B:211:0x036c }] */
    /* JADX WARN: Code duplicated, block: B:159:0x03cf A[Catch: all -> 0x044e, TryCatch #7 {all -> 0x044e, blocks: (B:171:0x0415, B:148:0x036c, B:140:0x030a, B:143:0x033b, B:145:0x0341, B:149:0x037d, B:151:0x0381, B:153:0x03ac, B:158:0x03be, B:154:0x03b1, B:156:0x03b9, B:157:0x03bc, B:159:0x03cf, B:160:0x03d4, B:168:0x03f1), top: B:211:0x036c }] */
    /* JADX WARN: Code duplicated, block: B:163:0x03db A[LOOP:0: B:126:0x02c7->B:163:0x03db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x02db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x0365 -> B:211:0x036c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x03be -> B:126:0x02c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.y01
    public final java.lang.Object d(boolean r29, defpackage.la3 r30) {
        /*
            Method dump skipped, instruction units count: 1180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m69.d(boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0099, code lost:
    
        if (r0 != r8) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f1, code lost:
    
        if (r13 == r8) goto L45;
     */
    @Override // defpackage.y01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.g82 r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m69.g(g82, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r6 == r4) goto L22;
     */
    @Override // defpackage.y01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.la3 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.b69
            if (r0 == 0) goto L13
            r0 = r6
            b69 r0 = (defpackage.b69) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            b69 r0 = new b69
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.d26.N(r6)
            goto L60
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L31:
            defpackage.d26.N(r6)
            goto L44
        L35:
            defpackage.d26.N(r6)
            jm8 r6 = r5.a
            rg5 r6 = r6.i
            r0.x = r3
            java.lang.Object r6 = defpackage.bf3.v(r6, r0)
            if (r6 == r4) goto L5f
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L68
            wv0 r6 = defpackage.wv0.w
            zsg r5 = r5.l
            r5.getClass()
            jog r5 = r5.H(r6)
            r0.x = r2
            java.lang.Object r6 = defpackage.bf3.v(r5, r0)
            if (r6 != r4) goto L60
        L5f:
            return r4
        L60:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 == 0) goto L69
        L68:
            r3 = 0
        L69:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m69.h(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0115, code lost:
    
        if (r1 == r14) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [cag, n49] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Throwable] */
    @Override // defpackage.y01
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.cag r24, defpackage.la3 r25) {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m69.i(cag, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:52:0x00d2, B:54:0x00d9, B:55:0x00f0, B:57:0x010c, B:59:0x0112, B:61:0x0116, B:64:0x011b, B:51:0x00cd), top: B:89:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:57:0x010c A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:52:0x00d2, B:54:0x00d9, B:55:0x00f0, B:57:0x010c, B:59:0x0112, B:61:0x0116, B:64:0x011b, B:51:0x00cd), top: B:89:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:63:0x011a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0127  */
    /* JADX WARN: Code duplicated, block: B:69:0x0131  */
    /* JADX WARN: Code duplicated, block: B:73:0x013d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x00d9, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.Object, m69] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [j1d] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [j1d] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v4, types: [j1d] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13, types: [j1d] */
    /* JADX WARN: Type inference failed for: r9v2, types: [j1d] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // defpackage.y01
    public final Object j(la3 la3Var) throws Throwable {
        e69 e69Var;
        ?? r9;
        dtg dtgVar;
        j1d j1dVar;
        d19 d19Var;
        Object objS;
        d19 d19Var2;
        v68 v68Var;
        ?? r3;
        d19 d19Var3;
        v68 v68Var2;
        Object acdVar;
        Throwable thA;
        dtg dtgVar2;
        if (la3Var instanceof e69) {
            e69Var = (e69) la3Var;
            int i = e69Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                e69Var.A = i - Integer.MIN_VALUE;
            } else {
                e69Var = new e69(this, la3Var);
            }
        } else {
            e69Var = new e69(this, la3Var);
        }
        Object objH = e69Var.y;
        ?? r4 = e69Var.A;
        atg atgVar = atg.a;
        n5g n5gVar = this.r;
        jc3 jc3Var = jc3.q;
        try {
            if (r4 == 0) {
                d26.N(objH);
                e69Var.A = 1;
                objH = h(e69Var);
                if (objH != jc3Var) {
                }
                return jc3Var;
            }
            if (r4 == 1) {
                d26.N(objH);
            } else {
                if (r4 == 2) {
                    j1d j1dVar2 = e69Var.v;
                    d26.N(objH);
                    j1dVar = j1dVar2;
                    d19Var = (d19) objH;
                    gw8 gw8Var = this.k;
                    e69Var.v = j1dVar;
                    e69Var.w = d19Var;
                    e69Var.A = 3;
                    objS = gw8Var.s(e69Var);
                    if (objS != jc3Var) {
                        d19Var2 = d19Var;
                        objH = objS;
                        r4 = j1dVar;
                        v68Var = (v68) objH;
                        my8 my8Var = this.n;
                        e69Var.v = r4;
                        e69Var.w = d19Var2;
                        e69Var.x = v68Var;
                        e69Var.A = 4;
                        objH = my8Var.g(e69Var);
                        if (objH != jc3Var) {
                            r3 = r4;
                            d19Var3 = d19Var2;
                            v68Var2 = v68Var;
                            acdVar = new Integer(((Number) objH).intValue());
                            r3 = r3;
                            thA = dcd.a(acdVar);
                            if (thA != null) {
                                leg.X0(this.q.a, null, "Play-id resolution skipped: " + thA.getMessage(), false);
                            }
                            d19 d19Var4 = d19Var3;
                            elc elcVar = new elc(d19Var4.b() <= 0 || d19Var4.d() || v68Var2.b > 0 || v68Var2.c, d19Var4.e() + v68Var2.a, d19Var4.b() + v68Var2.b, d19Var4.a(), d19Var4.c());
                            if (r3.q) {
                                dtgVar2 = (dtg) n5gVar.getValue();
                                if (dtgVar2 instanceof atg) {
                                    m(atgVar);
                                } else {
                                    m(atgVar);
                                }
                            }
                            return elcVar;
                        }
                    }
                    return jc3Var;
                }
                if (r4 != 3) {
                    if (r4 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    v68Var2 = e69Var.x;
                    d19Var3 = e69Var.w;
                    r3 = e69Var.v;
                    try {
                        d26.N(objH);
                        r3 = r3;
                        acdVar = new Integer(((Number) objH).intValue());
                        r3 = r3;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            acdVar = new acd(th);
                            r3 = r3;
                        } catch (Throwable th2) {
                            th = th2;
                            r9 = r3;
                            if (r9.q) {
                                dtgVar = (dtg) n5gVar.getValue();
                                if ((dtgVar instanceof atg) || ((dtgVar instanceof ctg) && ((ctg) dtgVar).a == cng.v)) {
                                    m(atgVar);
                                }
                            }
                            throw th;
                        }
                    }
                    thA = dcd.a(acdVar);
                    if (thA != null) {
                        leg.X0(this.q.a, null, "Play-id resolution skipped: " + thA.getMessage(), false);
                    }
                    d19 d19Var5 = d19Var3;
                    elc elcVar2 = new elc(d19Var5.b() <= 0 || d19Var5.d() || v68Var2.b > 0 || v68Var2.c, d19Var5.e() + v68Var2.a, d19Var5.b() + v68Var2.b, d19Var5.a(), d19Var5.c());
                    if (r3.q) {
                        dtgVar2 = (dtg) n5gVar.getValue();
                        if ((dtgVar2 instanceof atg) || ((dtgVar2 instanceof ctg) && ((ctg) dtgVar2).a == cng.v)) {
                            m(atgVar);
                        }
                    }
                    return elcVar2;
                }
                d19 d19Var6 = e69Var.w;
                r9 = e69Var.v;
                try {
                    d26.N(objH);
                    d19Var2 = d19Var6;
                    r4 = r9;
                    v68Var = (v68) objH;
                    try {
                        my8 my8Var2 = this.n;
                        e69Var.v = r4;
                        e69Var.w = d19Var2;
                        e69Var.x = v68Var;
                        e69Var.A = 4;
                        objH = my8Var2.g(e69Var);
                        if (objH != jc3Var) {
                            r3 = r4;
                            d19Var3 = d19Var2;
                            v68Var2 = v68Var;
                            acdVar = new Integer(((Number) objH).intValue());
                            r3 = r3;
                            thA = dcd.a(acdVar);
                            if (thA != null) {
                                leg.X0(this.q.a, null, "Play-id resolution skipped: " + thA.getMessage(), false);
                            }
                            d19 d19Var7 = d19Var3;
                            elc elcVar3 = new elc(d19Var7.b() <= 0 || d19Var7.d() || v68Var2.b > 0 || v68Var2.c, d19Var7.e() + v68Var2.a, d19Var7.b() + v68Var2.b, d19Var7.a(), d19Var7.c());
                            if (r3.q) {
                                dtgVar2 = (dtg) n5gVar.getValue();
                                if (dtgVar2 instanceof atg) {
                                    m(atgVar);
                                } else {
                                    m(atgVar);
                                }
                            }
                            return elcVar3;
                        }
                        return jc3Var;
                    } catch (Throwable th3) {
                        th = th3;
                        r3 = r4;
                        d19Var3 = d19Var2;
                        v68Var2 = v68Var;
                        acdVar = new acd(th);
                        r3 = r3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (r9.q) {
                        dtgVar = (dtg) n5gVar.getValue();
                        if (dtgVar instanceof atg) {
                            m(atgVar);
                        } else {
                            m(atgVar);
                        }
                    }
                    throw th;
                }
            }
            if (!((Boolean) objH).booleanValue()) {
                return new elc();
            }
            j1d j1dVar3 = new j1d();
            e29 e29Var = this.c;
            ik5 ik5Var = new ik5(j1dVar3, this, (byte) 26);
            e69Var.v = j1dVar3;
            e69Var.A = 2;
            objH = e29Var.d(ik5Var, e69Var);
            j1dVar = j1dVar3;
            if (objH != jc3Var) {
                d19Var = (d19) objH;
                gw8 gw8Var2 = this.k;
                e69Var.v = j1dVar;
                e69Var.w = d19Var;
                e69Var.A = 3;
                objS = gw8Var2.s(e69Var);
                if (objS != jc3Var) {
                    d19Var2 = d19Var;
                    objH = objS;
                    r4 = j1dVar;
                    v68Var = (v68) objH;
                    my8 my8Var3 = this.n;
                    e69Var.v = r4;
                    e69Var.w = d19Var2;
                    e69Var.x = v68Var;
                    e69Var.A = 4;
                    objH = my8Var3.g(e69Var);
                    if (objH != jc3Var) {
                        r3 = r4;
                        d19Var3 = d19Var2;
                        v68Var2 = v68Var;
                        acdVar = new Integer(((Number) objH).intValue());
                        r3 = r3;
                        thA = dcd.a(acdVar);
                        if (thA != null) {
                            leg.X0(this.q.a, null, "Play-id resolution skipped: " + thA.getMessage(), false);
                        }
                        d19 d19Var8 = d19Var3;
                        elc elcVar4 = new elc(d19Var8.b() <= 0 || d19Var8.d() || v68Var2.b > 0 || v68Var2.c, d19Var8.e() + v68Var2.a, d19Var8.b() + v68Var2.b, d19Var8.a(), d19Var8.c());
                        if (r3.q) {
                            dtgVar2 = (dtg) n5gVar.getValue();
                            if (dtgVar2 instanceof atg) {
                                m(atgVar);
                            } else {
                                m(atgVar);
                            }
                        }
                        return elcVar4;
                    }
                }
            }
            return jc3Var;
        } catch (Throwable th5) {
            th = th5;
            r9 = r4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb A[PHI: r3
      0x00bb: PHI (r3v12 kp8) = (r3v40 kp8), (r3v41 kp8), (r3v42 kp8) binds: [B:28:0x009f, B:30:0x00b9, B:20:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c1 A[Catch: all -> 0x00dc, TRY_ENTER, TryCatch #1 {all -> 0x00dc, blocks: (B:18:0x0061, B:35:0x00d0, B:33:0x00c1), top: B:70:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f9 A[PHI: r3
      0x00f9: PHI (r3v2 ??) = (r3v37 ??), (r3v38 ??), (r3v39 ??) binds: [B:40:0x00e6, B:41:0x00e8, B:32:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x010a A[PHI: r3
      0x010a: PHI (r3v4 ??) = (r3v31 ??), (r3v32 ??) binds: [B:43:0x0108, B:16:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0115 A[PHI: r3
      0x0115: PHI (r3v5 ??) = (r3v29 ??), (r3v30 ??) binds: [B:45:0x0113, B:15:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0120 A[PHI: r3
      0x0120: PHI (r3v6 ??) = (r3v27 ??), (r3v28 ??) binds: [B:47:0x011e, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0132  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0150  */
    /* JADX WARN: Code duplicated, block: B:60:0x016d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x0175  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ce, code lost:
    
        if (r0 != r9) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [m69] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [kp8] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4, types: [kp8] */
    /* JADX WARN: Type inference failed for: r3v5, types: [kp8] */
    /* JADX WARN: Type inference failed for: r3v6, types: [kp8] */
    /* JADX WARN: Type inference failed for: r3v7, types: [kp8] */
    /* JADX WARN: Type inference failed for: r3v8, types: [kp8] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m69.l(la3):java.lang.Object");
    }

    public final void m(dtg dtgVar) {
        this.r.j(dtgVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(la3 la3Var, String str, boolean z) {
        d69 d69Var;
        boolean z2;
        String str2;
        v68 v68Var;
        v68 v68Var2;
        Throwable th;
        String message;
        if (la3Var instanceof d69) {
            d69Var = (d69) la3Var;
            int i = d69Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                d69Var.B = i - Integer.MIN_VALUE;
            } else {
                d69Var = new d69(this, la3Var);
            }
        } else {
            d69Var = new d69(this, la3Var);
        }
        Object objV = d69Var.z;
        int i2 = d69Var.B;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            jog jogVarY0 = this.l.y0(wv0.w);
            d69Var.v = str;
            d69Var.x = z;
            d69Var.B = 1;
            objV = bf3.v(jogVarY0, d69Var);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            z = d69Var.x;
            str = d69Var.v;
            d26.N(objV);
        } else {
            if (i2 == 2) {
                z2 = d69Var.y;
                z = d69Var.x;
                str2 = d69Var.v;
                d26.N(objV);
                v68Var = (v68) objV;
                if (v68Var.b > 0) {
                    th = v68Var.g;
                    if (th != null || (message = th.getMessage()) == null) {
                        message = "list pull failed";
                    }
                    return new qm8(message);
                }
                if (z) {
                    d69Var.v = null;
                    d69Var.w = v68Var;
                    d69Var.x = z;
                    d69Var.y = z2;
                    d69Var.B = 3;
                    if (this.i.g(str2, d69Var) != jc3Var) {
                        v68Var2 = v68Var;
                    }
                    return jc3Var;
                }
                return new rm8(v68Var.e);
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v68Var2 = d69Var.w;
            d26.N(objV);
        }
        v68Var = v68Var2;
        return new rm8(v68Var.e);
        boolean zBooleanValue = ((Boolean) objV).booleanValue();
        d69Var.v = str;
        d69Var.x = z;
        d69Var.y = zBooleanValue;
        d69Var.B = 2;
        Object objV2 = this.k.v(zBooleanValue, d69Var);
        if (objV2 != jc3Var) {
            String str3 = str;
            z2 = zBooleanValue;
            objV = objV2;
            str2 = str3;
            v68Var = (v68) objV;
            if (v68Var.b > 0) {
                th = v68Var.g;
                if (th != null) {
                    message = "list pull failed";
                } else {
                    message = "list pull failed";
                }
                return new qm8(message);
            }
            if (z) {
                d69Var.v = null;
                d69Var.w = v68Var;
                d69Var.x = z;
                d69Var.y = z2;
                d69Var.B = 3;
                if (this.i.g(str2, d69Var) != jc3Var) {
                    v68Var2 = v68Var;
                    v68Var = v68Var2;
                }
            }
            return new rm8(v68Var.e);
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object o(Set set, la3 la3Var) {
        g69 g69Var;
        Set set2;
        boolean z;
        dth dthVar;
        Object objC;
        dth dthVar2;
        if (la3Var instanceof g69) {
            g69Var = (g69) la3Var;
            int i = g69Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                g69Var.A = i - Integer.MIN_VALUE;
            } else {
                g69Var = new g69(this, la3Var);
            }
        } else {
            g69Var = new g69(this, la3Var);
        }
        Object objA = g69Var.y;
        int i2 = g69Var.A;
        l99 l99Var = this.i;
        woi woiVar = woi.a;
        boolean z2 = true;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objA);
            g69Var.v = set;
            g69Var.A = 1;
            objA = l99Var.a(g69Var);
            if (objA != jc3Var) {
                set2 = set;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            set2 = g69Var.v;
            d26.N(objA);
        } else {
            if (i2 == 2) {
                z = g69Var.x;
                Set set3 = g69Var.v;
                d26.N(objA);
                dthVar = (dth) objA;
                if (z && dthVar.a() > 0) {
                    gu3 gu3Var = gu3.a;
                    String strB = gu3.B();
                    g69Var.v = null;
                    g69Var.w = dthVar;
                    g69Var.x = z;
                    g69Var.A = 3;
                    objC = l99Var.a.c(new nmg(skg.b0, strB, new Long(gu3.A())), g69Var);
                    if (objC != jc3Var) {
                        objC = woiVar;
                    }
                    if (objC != jc3Var) {
                        dthVar2 = dthVar;
                    }
                    return jc3Var;
                }
                dthVar.getClass();
                return woiVar;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dthVar2 = g69Var.w;
            Set set4 = g69Var.v;
            d26.N(objA);
        }
        dthVar = dthVar2;
        dthVar.getClass();
        return woiVar;
        String str = (String) objA;
        if (str != null) {
            gu3 gu3Var2 = gu3.a;
            Long lK = gu3.K(str);
            if ((lK != null ? lK.longValue() : 0L) >= gu3.A() - 604800000) {
                z2 = false;
            }
        }
        if (!z2 && set2.isEmpty()) {
            return woiVar;
        }
        g69Var.v = null;
        g69Var.x = z2;
        g69Var.A = 2;
        objA = this.j.a(set2, g69Var);
        if (objA != jc3Var) {
            z = z2;
            dthVar = (dth) objA;
            if (z) {
                gu3 gu3Var3 = gu3.a;
                String strB2 = gu3.B();
                g69Var.v = null;
                g69Var.w = dthVar;
                g69Var.x = z;
                g69Var.A = 3;
                objC = l99Var.a.c(new nmg(skg.b0, strB2, new Long(gu3.A())), g69Var);
                if (objC != jc3Var) {
                    objC = woiVar;
                }
                if (objC != jc3Var) {
                    dthVar2 = dthVar;
                    dthVar = dthVar2;
                }
            }
            dthVar.getClass();
            return woiVar;
        }
        return jc3Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0087  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x016a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object p(String str, la3 la3Var) {
        h69 h69Var;
        Object objF;
        sm8 sm8Var;
        Object objF2;
        if (la3Var instanceof h69) {
            h69Var = (h69) la3Var;
            int i = h69Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                h69Var.y = i - Integer.MIN_VALUE;
            } else {
                h69Var = new h69(this, la3Var);
            }
        } else {
            h69Var = new h69(this, la3Var);
        }
        Object objV = h69Var.w;
        int i2 = h69Var.y;
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        p09 p09Var = this.e;
        ja3 ja3Var = null;
        Object obj = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objV);
                byte b = 1;
                switch (str.hashCode()) {
                    case -1741312354:
                        if (str.equals("collection")) {
                            h69Var.y = 6;
                            List list = p09.p;
                            p09Var.getClass();
                            Object objF3 = p09Var.f(new zz8(p09Var, objArr2 == true ? 1 : 0, ja3Var, objArr == true ? 1 : 0), h69Var);
                            if (objF3 == obj) {
                                return obj;
                            }
                            return objF3;
                        }
                        return new rm8(0);
                    case -279939603:
                        if (str.equals("watchlist")) {
                            h69Var.y = 5;
                            List list2 = p09.p;
                            p09Var.getClass();
                            Object objF4 = p09Var.f(new zz8(p09Var, z, ja3Var, b), h69Var);
                            if (objF4 != obj) {
                                return objF4;
                            }
                            return obj;
                        }
                        return new rm8(0);
                    case 102982549:
                        if (str.equals("lists")) {
                            h69Var.y = 9;
                            Object objN = n(h69Var, null, false);
                            if (objN != obj) {
                                return objN;
                            }
                            return obj;
                        }
                        return new rm8(0);
                    case 106748863:
                        if (str.equals("plays")) {
                            jog jogVarY0 = this.l.y0(wv0.w);
                            h69Var.v = p09Var;
                            h69Var.y = 2;
                            objV = bf3.v(jogVarY0, h69Var);
                            if (objV != obj) {
                                boolean zBooleanValue = ((Boolean) objV).booleanValue();
                                h69Var.v = null;
                                h69Var.y = 3;
                                p09Var.getClass();
                                objF = p09Var.f(new e09(null, p09Var, zBooleanValue), h69Var);
                                if (objF != obj) {
                                    return objF;
                                }
                            }
                            return obj;
                        }
                        return new rm8(0);
                    case 144518515:
                        if (str.equals("structure")) {
                            h69Var.y = 10;
                            Object objA = this.f.a(ql2.D1(p09Var.o), new z59(this, (byte) 1), h69Var);
                            if (objA != obj) {
                                return objA;
                            }
                            return obj;
                        }
                        return new rm8(0);
                    case 983597686:
                        if (str.equals("ratings")) {
                            h69Var.y = 4;
                            p09Var.getClass();
                            Object objF5 = p09Var.f(new kl2((Object) p09Var, ja3Var, (byte) 4), h69Var);
                            if (objF5 != obj) {
                                return objF5;
                            }
                            return obj;
                        }
                        return new rm8(0);
                    case 1125964206:
                        if (str.equals("watched")) {
                            h69Var.y = 1;
                            p09Var.getClass();
                            Object objF6 = p09Var.f(new uq7(p09Var, null), h69Var);
                            if (objF6 != obj) {
                                return objF6;
                            }
                            return obj;
                        }
                        return new rm8(0);
                    case 1925736384:
                        if (str.equals("dropped")) {
                            h69Var.y = 7;
                            List list3 = p09.p;
                            p09Var.getClass();
                            objV = p09Var.f(new b09(null, p09Var, false), h69Var);
                            if (objV != obj) {
                                sm8Var = (sm8) objV;
                                if (sm8Var instanceof rm8) {
                                    if (sm8Var instanceof qm8) {
                                        return sm8Var;
                                    }
                                    qp3.c();
                                    return null;
                                }
                                h69Var.v = null;
                                h69Var.y = 8;
                                List list4 = p09.p;
                                p09Var.getClass();
                                objF2 = p09Var.f(new c09(null, p09Var, false), h69Var);
                                if (objF2 != obj) {
                                    return objF2;
                                }
                            }
                            return obj;
                        }
                        return new rm8(0);
                    default:
                        return new rm8(0);
                }
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
                d26.N(objV);
                return objV;
            case 2:
                p09Var = h69Var.v;
                d26.N(objV);
                boolean zBooleanValue2 = ((Boolean) objV).booleanValue();
                h69Var.v = null;
                h69Var.y = 3;
                p09Var.getClass();
                objF = p09Var.f(new e09(null, p09Var, zBooleanValue2), h69Var);
                if (objF != obj) {
                    return objF;
                }
                return obj;
            case 7:
                d26.N(objV);
                sm8Var = (sm8) objV;
                if (sm8Var instanceof rm8) {
                    if (sm8Var instanceof qm8) {
                        return sm8Var;
                    }
                    qp3.c();
                    return null;
                }
                h69Var.v = null;
                h69Var.y = 8;
                List list5 = p09.p;
                p09Var.getClass();
                objF2 = p09Var.f(new c09(null, p09Var, false), h69Var);
                if (objF2 != obj) {
                    return objF2;
                }
                return obj;
            case 8:
                d26.N(objV);
                return objV;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd A[PHI: r1 r3 r4
      0x00cd: PHI (r1v14 java.lang.Object) = (r1v13 java.lang.Object), (r1v24 java.lang.Object) binds: [B:40:0x00cb, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r3v6 boolean) = (r3v5 boolean), (r3v13 boolean) binds: [B:40:0x00cb, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r4v2 java.lang.Object) = (r4v1 java.lang.Object), (r4v6 java.lang.Object) binds: [B:40:0x00cb, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:52:0x0106  */
    /* JADX WARN: Code duplicated, block: B:55:0x010a  */
    /* JADX WARN: Code duplicated, block: B:57:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0112  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:65:0x011f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0125  */
    /* JADX WARN: Code duplicated, block: B:68:0x012a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0131  */
    /* JADX WARN: Code duplicated, block: B:72:0x0136  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object q(la3 la3Var) {
        i69 i69Var;
        boolean z;
        String str;
        Object objP;
        String str2;
        Object obj;
        Object objO;
        boolean z2;
        String strB;
        Object objC;
        Object obj2;
        boolean z3;
        Throwable thA;
        String message;
        Throwable thA2;
        String message2;
        if (la3Var instanceof i69) {
            i69Var = (i69) la3Var;
            int i = i69Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                i69Var.C = i - Integer.MIN_VALUE;
            } else {
                i69Var = new i69(this, la3Var);
            }
        } else {
            i69Var = new i69(this, la3Var);
        }
        Object objJ = i69Var.A;
        int i2 = i69Var.C;
        i59 i59Var = this.o;
        l99 l99Var = this.i;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objJ);
            i69Var.C = 1;
            objJ = l99Var.j(i69Var);
            if (objJ != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objJ);
        } else {
            if (i2 == 2) {
                z = i69Var.y;
                d26.N(objJ);
                str = (String) objJ;
                if (str != null) {
                    i69Var.v = str;
                    i69Var.y = z;
                    i69Var.C = 3;
                    objP = i59Var.p(str, i69Var);
                    if (objP != jc3Var) {
                        str2 = str;
                        obj = objP;
                        i69Var.v = null;
                        i69Var.w = obj;
                        i69Var.y = z;
                        i69Var.C = 4;
                        objO = i59Var.o(str2, i69Var);
                        if (objO != jc3Var) {
                            if (obj instanceof acd) {
                            }
                            i69Var.v = null;
                            i69Var.w = obj;
                            i69Var.x = objO;
                            i69Var.y = z;
                            i69Var.z = z2;
                            i69Var.C = 5;
                            mmg mmgVar = l99Var.a;
                            if (z2) {
                                gu3 gu3Var = gu3.a;
                                strB = gu3.B();
                            } else {
                                strB = null;
                            }
                            gu3 gu3Var2 = gu3.a;
                            objC = mmgVar.c(new nmg(skg.c0, strB, new Long(gu3.A())), i69Var);
                            if (objC != jc3Var) {
                                objC = woiVar;
                            }
                            if (objC != jc3Var) {
                                obj2 = obj;
                                z3 = z2;
                            }
                        }
                    }
                    return jc3Var;
                }
                return woiVar;
            }
            if (i2 == 3) {
                z = i69Var.y;
                str2 = i69Var.v;
                d26.N(objJ);
                obj = ((dcd) objJ).q;
                i69Var.v = null;
                i69Var.w = obj;
                i69Var.y = z;
                i69Var.C = 4;
                objO = i59Var.o(str2, i69Var);
                if (objO != jc3Var) {
                    if (obj instanceof acd) {
                    }
                    i69Var.v = null;
                    i69Var.w = obj;
                    i69Var.x = objO;
                    i69Var.y = z;
                    i69Var.z = z2;
                    i69Var.C = 5;
                    mmg mmgVar2 = l99Var.a;
                    if (z2) {
                        gu3 gu3Var3 = gu3.a;
                        strB = gu3.B();
                    } else {
                        strB = null;
                    }
                    gu3 gu3Var4 = gu3.a;
                    objC = mmgVar2.c(new nmg(skg.c0, strB, new Long(gu3.A())), i69Var);
                    if (objC != jc3Var) {
                        objC = woiVar;
                    }
                    if (objC != jc3Var) {
                        obj2 = obj;
                        z3 = z2;
                    }
                }
                return jc3Var;
            }
            if (i2 == 4) {
                z = i69Var.y;
                Object obj3 = i69Var.w;
                d26.N(objJ);
                objO = ((dcd) objJ).q;
                obj = obj3;
                z2 = (obj instanceof acd) && !(objO instanceof acd);
                i69Var.v = null;
                i69Var.w = obj;
                i69Var.x = objO;
                i69Var.y = z;
                i69Var.z = z2;
                i69Var.C = 5;
                mmg mmgVar3 = l99Var.a;
                if (z2) {
                    gu3 gu3Var5 = gu3.a;
                    strB = gu3.B();
                } else {
                    strB = null;
                }
                gu3 gu3Var6 = gu3.a;
                objC = mmgVar3.c(new nmg(skg.c0, strB, new Long(gu3.A())), i69Var);
                if (objC != jc3Var) {
                    objC = woiVar;
                }
                if (objC != jc3Var) {
                    obj2 = obj;
                    z3 = z2;
                }
                return jc3Var;
            }
            if (i2 != 5) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = i69Var.z;
            objO = i69Var.x;
            obj2 = i69Var.w;
            d26.N(objJ);
        }
        if (z3) {
            if (obj2 instanceof acd) {
                obj2 = null;
            }
            Object obj4 = objO instanceof acd ? null : objO;
            Objects.toString(obj2);
            Objects.toString(obj4);
            return woiVar;
        }
        thA = dcd.a(obj2);
        if (thA != null) {
            message = thA.getMessage();
        } else {
            message = null;
        }
        thA2 = dcd.a(objO);
        if (thA2 != null) {
            message2 = thA2.getMessage();
        } else {
            message2 = null;
        }
        leg.X0(this.q.a, null, cg5.n("Social sync failed: following=", message, ", followers=", message2), false);
        return woiVar;
        Long l = (Long) objJ;
        if (l != null) {
            long jLongValue = l.longValue();
            gu3 gu3Var7 = gu3.a;
            if (jLongValue >= gu3.A() - 86400000) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = true;
        }
        if (z) {
            rg5 rg5Var = this.a.l;
            i69Var.y = z;
            i69Var.C = 2;
            objJ = bf3.v(rg5Var, i69Var);
            if (objJ != jc3Var) {
                str = (String) objJ;
                if (str != null) {
                    i69Var.v = str;
                    i69Var.y = z;
                    i69Var.C = 3;
                    objP = i59Var.p(str, i69Var);
                    if (objP != jc3Var) {
                        str2 = str;
                        obj = objP;
                        i69Var.v = null;
                        i69Var.w = obj;
                        i69Var.y = z;
                        i69Var.C = 4;
                        objO = i59Var.o(str2, i69Var);
                        if (objO != jc3Var) {
                            if (obj instanceof acd) {
                            }
                            i69Var.v = null;
                            i69Var.w = obj;
                            i69Var.x = objO;
                            i69Var.y = z;
                            i69Var.z = z2;
                            i69Var.C = 5;
                            mmg mmgVar4 = l99Var.a;
                            if (z2) {
                                gu3 gu3Var8 = gu3.a;
                                strB = gu3.B();
                            } else {
                                strB = null;
                            }
                            gu3 gu3Var9 = gu3.a;
                            objC = mmgVar4.c(new nmg(skg.c0, strB, new Long(gu3.A())), i69Var);
                            if (objC != jc3Var) {
                                objC = woiVar;
                            }
                            if (objC != jc3Var) {
                                obj2 = obj;
                                z3 = z2;
                                if (z3) {
                                    if (obj2 instanceof acd) {
                                        obj2 = null;
                                    }
                                    if (objO instanceof acd) {
                                    }
                                    Objects.toString(obj2);
                                    Objects.toString(obj4);
                                    return woiVar;
                                }
                                thA = dcd.a(obj2);
                                if (thA != null) {
                                    message = thA.getMessage();
                                } else {
                                    message = null;
                                }
                                thA2 = dcd.a(objO);
                                if (thA2 != null) {
                                    message2 = thA2.getMessage();
                                } else {
                                    message2 = null;
                                }
                                leg.X0(this.q.a, null, cg5.n("Social sync failed: following=", message, ", followers=", message2), false);
                                return woiVar;
                            }
                        }
                    }
                }
            }
            return jc3Var;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a3, code lost:
    
        if (r14 == r10) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m69.r(la3):java.lang.Object");
    }
}
