package defpackage;

import com.cinopsys.movieshows.data.worker.SyncWorker;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class oi8 extends ojg implements ut5 {
    public final /* synthetic */ ze A;
    public final /* synthetic */ qi8 B;
    public boolean w;
    public boolean x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi8(ze zeVar, qi8 qi8Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = zeVar;
        this.B = qi8Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((oi8) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        oi8 oi8Var = new oi8(this.A, this.B, ja3Var);
        oi8Var.z = obj;
        return oi8Var;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0235  */
    /* JADX WARN: Code duplicated, block: B:131:0x0278  */
    /* JADX WARN: Code duplicated, block: B:133:0x027c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0282  */
    /* JADX WARN: Code duplicated, block: B:140:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:156:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x0101  */
    /* JADX WARN: Code duplicated, block: B:74:0x0125 A[Catch: all -> 0x0269, TryCatch #8 {all -> 0x0269, blocks: (B:64:0x00fb, B:69:0x0107, B:70:0x010c, B:71:0x010d, B:76:0x0138, B:80:0x0144, B:82:0x014f, B:77:0x013d, B:74:0x0125), top: B:158:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0138 A[Catch: all -> 0x0269, TryCatch #8 {all -> 0x0269, blocks: (B:64:0x00fb, B:69:0x0107, B:70:0x010c, B:71:0x010d, B:76:0x0138, B:80:0x0144, B:82:0x014f, B:77:0x013d, B:74:0x0125), top: B:158:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:77:0x013d A[Catch: all -> 0x0269, TryCatch #8 {all -> 0x0269, blocks: (B:64:0x00fb, B:69:0x0107, B:70:0x010c, B:71:0x010d, B:76:0x0138, B:80:0x0144, B:82:0x014f, B:77:0x013d, B:74:0x0125), top: B:158:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0144 A[Catch: all -> 0x0269, TryCatch #8 {all -> 0x0269, blocks: (B:64:0x00fb, B:69:0x0107, B:70:0x010c, B:71:0x010d, B:76:0x0138, B:80:0x0144, B:82:0x014f, B:77:0x013d, B:74:0x0125), top: B:158:0x00fb }] */
    /* JADX WARN: Code duplicated, block: B:81:0x014e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0186  */
    /* JADX WARN: Code duplicated, block: B:89:0x0189  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ac A[Catch: all -> 0x0266, TRY_LEAVE, TryCatch #5 {all -> 0x0266, blocks: (B:86:0x0180, B:94:0x01ac), top: B:152:0x0153 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r14v0, types: [nck] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r24v10 */
    /* JADX WARN: Type inference failed for: r24v11 */
    /* JADX WARN: Type inference failed for: r24v12 */
    /* JADX WARN: Type inference failed for: r24v14 */
    /* JADX WARN: Type inference failed for: r24v17 */
    /* JADX WARN: Type inference failed for: r24v18 */
    /* JADX WARN: Type inference failed for: r24v19 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v20 */
    /* JADX WARN: Type inference failed for: r24v21 */
    /* JADX WARN: Type inference failed for: r24v22 */
    /* JADX WARN: Type inference failed for: r24v3 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r24v9 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v13 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v16 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v18 */
    /* JADX WARN: Type inference failed for: r25v19 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v20 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [long] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object, nck] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object acdVar;
        boolean z6;
        Throwable thA;
        ?? r24;
        ?? r1;
        ?? r25;
        qi8 qi8Var;
        ?? r2;
        byte b2;
        Object obj2;
        int iOrdinal;
        String strL;
        String strB;
        String str;
        String strValueOf;
        ?? r21;
        ?? r18;
        boolean z7;
        jc3 jc3Var;
        boolean z8;
        Object objB;
        boolean z9;
        boolean z10;
        jc3 jc3Var2;
        boolean z11;
        String str2;
        qi8 qi8Var2;
        ?? r26;
        boolean z12;
        ?? r27;
        ?? r3;
        ?? r28;
        ?? r4;
        ?? r19;
        jc3 jc3Var3;
        ?? r29;
        ?? r210;
        ?? r5;
        ?? r6;
        oi8 oi8Var;
        o72 o72Var;
        oi8 oi8Var2;
        Throwable thA2;
        ?? r211;
        boolean z13;
        oi8 oi8Var3;
        jc3 jc3Var4;
        ?? r7;
        ?? r0;
        oi8 oi8Var4 = this;
        qi8 qi8Var3 = oi8Var4.B;
        ?? r14 = qi8Var3.g;
        ze zeVar = oi8Var4.A;
        ?? r8 = zeVar.h;
        Long l = zeVar.o;
        wv0 wv0Var = zeVar.a;
        y62 y62Var = zeVar.n;
        hc3 hc3Var = (hc3) oi8Var4.z;
        byte b3 = oi8Var4.y;
        woi woiVar = woi.a;
        ?? r15 = 1;
        ?? r110 = l;
        jc3 jc3Var5 = jc3.q;
        try {
            if (b3 == 0) {
                b = 5;
                d26.N(obj);
                z = y62Var == y62.u;
                if (z) {
                    z2 = true;
                } else {
                    int iOrdinal2 = wv0Var.ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                            z2 = true;
                        } else {
                            if (iOrdinal2 != 3) {
                                qp3.c();
                                return null;
                            }
                            z2 = false;
                        }
                    } else if (y62Var != y62.q || r110 == 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
                if (!e77.i(zeVar.p, "scrobble")) {
                    x62 x62Var = qi8Var3.e;
                    oi8Var4.z = hc3Var;
                    oi8Var4.w = z;
                    oi8Var4.x = z2;
                    oi8Var4.y = (byte) 1;
                    if (((w62) x62Var).f(zeVar, oi8Var4) != jc3Var5) {
                    }
                }
                return jc3Var5;
            }
            if (b3 == 1) {
                b = 5;
                z2 = oi8Var4.x;
                z = oi8Var4.w;
                d26.N(obj);
            } else if (b3 != 2) {
                b2 = 5;
                try {
                    if (b3 == 3) {
                        boolean z14 = oi8Var4.x;
                        boolean z15 = oi8Var4.w;
                        d26.N(obj);
                        objB = obj;
                        jc3Var3 = jc3Var5;
                        b = 5;
                        r19 = r14;
                        z10 = z14;
                        z9 = z15;
                        r29 = z10;
                        r210 = z9;
                        qi8Var = qi8Var3;
                        r5 = jc3Var3;
                        b2 = b;
                        r6 = r19;
                        obj2 = null;
                        oi8Var2 = oi8Var4;
                        thA2 = dcd.a(objB);
                        r3 = r5;
                        r4 = r6;
                        oi8Var = oi8Var2;
                        r27 = r29;
                        r28 = r210;
                        if (thA2 != null) {
                            r3 = r5;
                            r4 = r6;
                            oi8Var = oi8Var2;
                            r27 = r29;
                            r28 = r210;
                            if (thA2 instanceof CancellationException) {
                                throw thA2;
                            }
                        }
                        ?? r9 = r27;
                        ?? r10 = r28;
                        o72Var = qi8Var.b;
                        oi8Var.z = obj2;
                        oi8Var.w = r10;
                        oi8Var.x = r9;
                        oi8Var.y = b2;
                        r0 = r10;
                        r7 = r4;
                        if (o72Var.b(oi8Var) == r3) {
                            return r3;
                        }
                    } else if (b3 == 4) {
                        boolean z16 = oi8Var4.x;
                        z12 = oi8Var4.w;
                        d26.N(obj);
                        objB = obj;
                        z13 = z16;
                        jc3Var4 = jc3Var5;
                        qi8Var2 = qi8Var3;
                        r211 = r14;
                        oi8Var3 = oi8Var4;
                        r210 = z12;
                        r6 = r211;
                        qi8Var = qi8Var2;
                        obj2 = null;
                        b2 = 5;
                        r5 = jc3Var4;
                        oi8Var2 = oi8Var3;
                        r29 = z13;
                        thA2 = dcd.a(objB);
                        r3 = r5;
                        r4 = r6;
                        oi8Var = oi8Var2;
                        r27 = r29;
                        r28 = r210;
                        if (thA2 != null) {
                            r3 = r5;
                            r4 = r6;
                            oi8Var = oi8Var2;
                            r27 = r29;
                            r28 = r210;
                            if (thA2 instanceof CancellationException) {
                                throw thA2;
                            }
                        }
                        ?? r11 = r27;
                        ?? r12 = r28;
                        o72Var = qi8Var.b;
                        oi8Var.z = obj2;
                        oi8Var.w = r12;
                        oi8Var.x = r11;
                        oi8Var.y = b2;
                        r0 = r12;
                        r7 = r4;
                        if (o72Var.b(oi8Var) == r3) {
                            return r3;
                        }
                    } else {
                        if (b3 != 5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        boolean z17 = oi8Var4.w;
                        d26.N(obj);
                        r7 = r14;
                        r0 = z17;
                    }
                } catch (Throwable th) {
                    th = th;
                    r24 = zeVar;
                    r25 = r8;
                    r1 = jc3Var5;
                    r2 = r14;
                    obj2 = null;
                    qi8Var = qi8Var3;
                    objB = new acd(th);
                    r5 = r1;
                    r6 = r2;
                    oi8Var2 = oi8Var4;
                    r29 = r24;
                    r210 = r25;
                }
            } else {
                z5 = oi8Var4.x;
                z4 = oi8Var4.w;
                try {
                    d26.N(obj);
                    b = 5;
                    acdVar = woiVar;
                } catch (Throwable th2) {
                    th = th2;
                    b = 5;
                    acdVar = new acd(th);
                }
                z6 = z5;
                thA = dcd.a(acdVar);
                if (thA == null && (thA instanceof CancellationException)) {
                    throw thA;
                }
                if (z6) {
                    try {
                        iOrdinal = wv0Var.ordinal();
                        if (iOrdinal == 0) {
                            gu3 gu3Var = gu3.a;
                            strL = gu3.L(new Long(r8 - (r8 % 60000)));
                        } else {
                            if (iOrdinal == 1 && iOrdinal != 2 && iOrdinal != 3) {
                                throw new wv2();
                            }
                            gu3 gu3Var2 = gu3.a;
                            strL = gu3.L(new Long((long) r8));
                        }
                        if (strL != null) {
                            strB = gu3.z(strL);
                        } else {
                            strB = gu3.B();
                        }
                        str = strB;
                        if (r110 != 0) {
                            strValueOf = String.valueOf(r110.longValue());
                        } else {
                            strValueOf = null;
                        }
                        try {
                            if (zeVar.d()) {
                                try {
                                    w6j w6jVar = qi8Var3.d;
                                    String str3 = zeVar.b;
                                    String str4 = zeVar.d;
                                    Integer num = zeVar.m;
                                    oi8Var4.z = null;
                                    oi8Var4.w = z4;
                                    oi8Var4.x = z6;
                                    oi8Var4.y = (byte) 3;
                                    r18 = r14;
                                    z7 = z4;
                                    jc3Var = jc3Var5;
                                    z8 = z6;
                                    objB = w6j.b(w6jVar, str3, str, str4, null, num, null, null, null, null, strValueOf, oi8Var4, 2528);
                                    if (objB == jc3Var) {
                                        jc3Var2 = jc3Var;
                                        oi8Var4 = oi8Var4;
                                        r14 = z7;
                                        r15 = jc3Var;
                                        r110 = r18;
                                        r21 = z8;
                                    } else {
                                        z9 = z7;
                                        z10 = z8;
                                        jc3Var3 = jc3Var;
                                        r19 = r18;
                                        r29 = z10;
                                        r210 = z9;
                                        qi8Var = qi8Var3;
                                        r5 = jc3Var3;
                                        b2 = b;
                                        r6 = r19;
                                        obj2 = null;
                                        oi8Var2 = oi8Var4;
                                        thA2 = dcd.a(objB);
                                        r3 = r5;
                                        r4 = r6;
                                        oi8Var = oi8Var2;
                                        r27 = r29;
                                        r28 = r210;
                                        if (thA2 != null) {
                                            r3 = r5;
                                            r4 = r6;
                                            oi8Var = oi8Var2;
                                            r27 = r29;
                                            r28 = r210;
                                            if (thA2 instanceof CancellationException) {
                                                throw thA2;
                                            }
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r21 = z6;
                                    r15 = jc3Var5;
                                    r110 = r14;
                                    r14 = z4;
                                    qi8Var = qi8Var3;
                                    r25 = r14;
                                    r1 = r15;
                                    b2 = b;
                                    r2 = r110;
                                    r24 = r21;
                                    obj2 = null;
                                    objB = new acd(th);
                                    r5 = r1;
                                    r6 = r2;
                                    oi8Var2 = oi8Var4;
                                    r29 = r24;
                                    r210 = r25;
                                }
                            } else {
                                z11 = z4;
                                str2 = zeVar.j;
                                Integer num2 = zeVar.k;
                                Integer num3 = zeVar.l;
                                if (str2 != null || num2 == null || num3 == null) {
                                    r25 = z11;
                                    r1 = jc3Var5;
                                    b2 = b;
                                    r2 = r14;
                                    r24 = z6;
                                    qi8Var = qi8Var3;
                                    try {
                                        obj2 = null;
                                        try {
                                            leg.X0(qi8Var.h.a, null, "Skipping check-in mark: malformed episode check-in (backendId=" + zeVar.b + ")", false);
                                            objB = woiVar;
                                            r5 = r1;
                                            r6 = r2;
                                            oi8Var2 = oi8Var4;
                                            r29 = r24;
                                            r210 = r25;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            objB = new acd(th);
                                            r5 = r1;
                                            r6 = r2;
                                            oi8Var2 = oi8Var4;
                                            r29 = r24;
                                            r210 = r25;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        obj2 = null;
                                    }
                                    thA2 = dcd.a(objB);
                                    r3 = r5;
                                    r4 = r6;
                                    oi8Var = oi8Var2;
                                    r27 = r29;
                                    r28 = r210;
                                    if (thA2 != null) {
                                        r3 = r5;
                                        r4 = r6;
                                        oi8Var = oi8Var2;
                                        r27 = r29;
                                        r28 = r210;
                                        if (thA2 instanceof CancellationException) {
                                            throw thA2;
                                        }
                                    }
                                } else {
                                    try {
                                        w6j w6jVar2 = qi8Var3.d;
                                        int iIntValue = num2.intValue();
                                        int iIntValue2 = num3.intValue();
                                        Integer num4 = zeVar.m;
                                        k9 k9Var = k9.u;
                                        oi8Var4.z = null;
                                        oi8Var4.w = z11;
                                        try {
                                            oi8Var4.x = z6;
                                            oi8Var4.y = (byte) 4;
                                            qi8Var3 = null;
                                            r15 = 0;
                                            boolean z18 = z6;
                                            b = 0;
                                            ?? r212 = r14;
                                            r110 = 0;
                                            oi8 oi8Var5 = this;
                                            boolean z19 = z11;
                                            Integer num5 = num4;
                                            jc3 jc3Var6 = jc3Var5;
                                            qi8Var2 = qi8Var3;
                                            try {
                                                objB = w6j.a(w6jVar2, str2, iIntValue, iIntValue2, str, null, null, null, null, null, null, null, num5, null, null, null, null, strValueOf, k9Var, oi8Var5, 653296);
                                                oi8 oi8Var6 = oi8Var5;
                                                jc3Var2 = jc3Var6;
                                                oi8Var4 = oi8Var6;
                                                r14 = num5;
                                                r21 = oi8Var5;
                                                if (objB != jc3Var6) {
                                                    z12 = z19 ? 1 : 0;
                                                    jc3Var4 = jc3Var6;
                                                    oi8Var3 = oi8Var6;
                                                    z13 = z18;
                                                    r211 = r212;
                                                    r210 = z12;
                                                    r6 = r211;
                                                    qi8Var = qi8Var2;
                                                    obj2 = null;
                                                    b2 = 5;
                                                    r5 = jc3Var4;
                                                    oi8Var2 = oi8Var3;
                                                    r29 = z13;
                                                    thA2 = dcd.a(objB);
                                                    r3 = r5;
                                                    r4 = r6;
                                                    oi8Var = oi8Var2;
                                                    r27 = r29;
                                                    r28 = r210;
                                                    if (thA2 != null) {
                                                        r3 = r5;
                                                        r4 = r6;
                                                        oi8Var = oi8Var2;
                                                        r27 = r29;
                                                        r28 = r210;
                                                        if (thA2 instanceof CancellationException) {
                                                            throw thA2;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                oi8Var4 = oi8Var5;
                                                r1 = jc3Var6;
                                                r24 = z18;
                                                r25 = z19;
                                                r26 = r212;
                                                r2 = r26;
                                                qi8Var = qi8Var2;
                                                obj2 = null;
                                                b2 = 5;
                                                objB = new acd(th);
                                                r5 = r1;
                                                r6 = r2;
                                                oi8Var2 = oi8Var4;
                                                r29 = r24;
                                                r210 = r25;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            r24 = z6;
                                            qi8Var2 = qi8Var3;
                                            r25 = z11;
                                            r1 = jc3Var5;
                                            r26 = r14;
                                            oi8Var4 = oi8Var4;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        qi8Var2 = qi8Var3;
                                        r25 = z11;
                                        r1 = jc3Var5;
                                        r26 = r14;
                                        r24 = z6;
                                        oi8Var4 = oi8Var4;
                                    }
                                }
                                objB = new acd(th);
                                r5 = r1;
                                r6 = r2;
                                oi8Var2 = oi8Var4;
                                r29 = r24;
                                r210 = r25;
                                thA2 = dcd.a(objB);
                                r3 = r5;
                                r4 = r6;
                                oi8Var = oi8Var2;
                                r27 = r29;
                                r28 = r210;
                                if (thA2 != null) {
                                    r3 = r5;
                                    r4 = r6;
                                    oi8Var = oi8Var2;
                                    r27 = r29;
                                    r28 = r210;
                                    if (thA2 instanceof CancellationException) {
                                        throw thA2;
                                    }
                                }
                            }
                            return jc3Var2;
                        } catch (Throwable th9) {
                            th = th9;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        r24 = z6;
                        r1 = jc3Var5;
                        r25 = z4;
                        qi8Var = qi8Var3;
                        r2 = r14;
                        b2 = b;
                    }
                } else {
                    r27 = z6;
                    r3 = jc3Var5;
                    r28 = z4;
                    qi8Var = qi8Var3;
                    r4 = r14;
                    b2 = b;
                    obj2 = null;
                    oi8Var = oi8Var4;
                }
                ?? r13 = r27;
                ?? r16 = r28;
                o72Var = qi8Var.b;
                oi8Var.z = obj2;
                oi8Var.w = r16;
                oi8Var.x = r13;
                oi8Var.y = b2;
                r0 = r16;
                r7 = r4;
                if (o72Var.b(oi8Var) == r3) {
                    return r3;
                }
            }
            if (r0 == 0) {
                nck.b(r7, 30);
                r7.getClass();
                ef8 ef8Var = SyncWorker.i;
                uug.e(r7.a, 150L);
            }
            return woiVar;
            w6j w6jVar3 = qi8Var3.d;
            oi8Var4.z = hc3Var;
            oi8Var4.w = z;
            oi8Var4.x = z3;
            oi8Var4.y = (byte) 2;
            if (w6jVar3.r(zeVar, oi8Var4) != jc3Var5) {
                z4 = z;
                z5 = z3;
                acdVar = woiVar;
                z6 = z5;
                thA = dcd.a(acdVar);
                if (thA == null) {
                }
                if (z6) {
                    iOrdinal = wv0Var.ordinal();
                    if (iOrdinal == 0) {
                        if (iOrdinal == 1) {
                        }
                        gu3 gu3Var3 = gu3.a;
                        strL = gu3.L(new Long((long) r8));
                    } else {
                        gu3 gu3Var4 = gu3.a;
                        strL = gu3.L(new Long(r8 - (r8 % 60000)));
                    }
                    if (strL != null) {
                        strB = gu3.z(strL);
                    } else {
                        strB = gu3.B();
                    }
                    str = strB;
                    if (r110 != 0) {
                        strValueOf = String.valueOf(r110.longValue());
                    } else {
                        strValueOf = null;
                    }
                    if (zeVar.d()) {
                        w6j w6jVar4 = qi8Var3.d;
                        String str5 = zeVar.b;
                        String str6 = zeVar.d;
                        Integer num6 = zeVar.m;
                        oi8Var4.z = null;
                        oi8Var4.w = z4;
                        oi8Var4.x = z6;
                        oi8Var4.y = (byte) 3;
                        r18 = r14;
                        z7 = z4;
                        jc3Var = jc3Var5;
                        z8 = z6;
                        objB = w6j.b(w6jVar4, str5, str, str6, null, num6, null, null, null, null, strValueOf, oi8Var4, 2528);
                        if (objB == jc3Var) {
                            jc3Var2 = jc3Var;
                            oi8Var4 = oi8Var4;
                            r14 = z7;
                            r15 = jc3Var;
                            r110 = r18;
                            r21 = z8;
                        } else {
                            z9 = z7;
                            z10 = z8;
                            jc3Var3 = jc3Var;
                            r19 = r18;
                            r29 = z10;
                            r210 = z9;
                            qi8Var = qi8Var3;
                            r5 = jc3Var3;
                            b2 = b;
                            r6 = r19;
                            obj2 = null;
                            oi8Var2 = oi8Var4;
                            thA2 = dcd.a(objB);
                            r3 = r5;
                            r4 = r6;
                            oi8Var = oi8Var2;
                            r27 = r29;
                            r28 = r210;
                            if (thA2 != null) {
                                r3 = r5;
                                r4 = r6;
                                oi8Var = oi8Var2;
                                r27 = r29;
                                r28 = r210;
                                if (thA2 instanceof CancellationException) {
                                    throw thA2;
                                }
                            }
                        }
                    } else {
                        z11 = z4;
                        str2 = zeVar.j;
                        Integer num7 = zeVar.k;
                        Integer num8 = zeVar.l;
                        if (str2 != null) {
                            r25 = z11;
                            r1 = jc3Var5;
                            b2 = b;
                            r2 = r14;
                            r24 = z6;
                            qi8Var = qi8Var3;
                            obj2 = null;
                            leg.X0(qi8Var.h.a, null, "Skipping check-in mark: malformed episode check-in (backendId=" + zeVar.b + ")", false);
                            objB = woiVar;
                            r5 = r1;
                            r6 = r2;
                            oi8Var2 = oi8Var4;
                            r29 = r24;
                            r210 = r25;
                        } else {
                            r25 = z11;
                            r1 = jc3Var5;
                            b2 = b;
                            r2 = r14;
                            r24 = z6;
                            qi8Var = qi8Var3;
                            obj2 = null;
                            leg.X0(qi8Var.h.a, null, "Skipping check-in mark: malformed episode check-in (backendId=" + zeVar.b + ")", false);
                            objB = woiVar;
                            r5 = r1;
                            r6 = r2;
                            oi8Var2 = oi8Var4;
                            r29 = r24;
                            r210 = r25;
                        }
                        thA2 = dcd.a(objB);
                        r3 = r5;
                        r4 = r6;
                        oi8Var = oi8Var2;
                        r27 = r29;
                        r28 = r210;
                        if (thA2 != null) {
                            r3 = r5;
                            r4 = r6;
                            oi8Var = oi8Var2;
                            r27 = r29;
                            r28 = r210;
                            if (thA2 instanceof CancellationException) {
                                throw thA2;
                            }
                        }
                    }
                    return jc3Var2;
                }
                r27 = z6;
                r3 = jc3Var5;
                r28 = z4;
                qi8Var = qi8Var3;
                r4 = r14;
                b2 = b;
                obj2 = null;
                oi8Var = oi8Var4;
                ?? r17 = r27;
                ?? r111 = r28;
                o72Var = qi8Var.b;
                oi8Var.z = obj2;
                oi8Var.w = r111;
                oi8Var.x = r17;
                oi8Var.y = b2;
                r0 = r111;
                r7 = r4;
                if (o72Var.b(oi8Var) == r3) {
                    return r3;
                }
                if (r0 == 0) {
                    nck.b(r7, 30);
                    r7.getClass();
                    ef8 ef8Var2 = SyncWorker.i;
                    uug.e(r7.a, 150L);
                }
                return woiVar;
            }
            return jc3Var5;
        } catch (Throwable th11) {
            th = th11;
            z4 = z;
            z5 = z3;
            acdVar = new acd(th);
        }
        z3 = z2;
    }
}
