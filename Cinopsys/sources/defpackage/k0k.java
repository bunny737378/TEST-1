package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class k0k implements y0g {
    public static final Set i = ze0.f1(new String[]{"PRIVATE", "FRIENDS_ONLY"});
    public final tzj a;
    public final w0g b;
    public final ef8 c;
    public final oyc d;
    public final n5g e;
    public final oyc f;
    public final v4a g;
    public long h;

    public k0k(da3 da3Var, tzj tzjVar, w0g w0gVar) {
        da3Var.getClass();
        tzjVar.getClass();
        w0gVar.getClass();
        this.a = tzjVar;
        this.b = w0gVar;
        this.c = new ef8("WetrakrSocialSource");
        this.d = rn3.W(new p28(w0gVar.d(), (byte) 20), da3Var, nqe.a, tp4.q);
        n5g n5gVarA = o5g.a(np4.q);
        this.e = n5gVarA;
        this.f = rn3.s(n5gVarA);
        this.g = new v4a();
    }

    public static IllegalArgumentException o(String str) {
        return new IllegalArgumentException(bjb.p("Not a WeTrakr user id: ", str));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    public static x0g s(w4k w4kVar, l2d l2dVar, yjj yjjVar) {
        String str;
        String str2;
        String strB;
        String str3;
        String str4;
        String strValueOf = String.valueOf(w4kVar.a);
        n4k n4kVar = w4kVar.b;
        if (n4kVar == null || (str4 = n4kVar.a) == null) {
            str = strValueOf;
        } else {
            if (xcg.X0(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                str = str4;
            } else {
                str = strValueOf;
            }
        }
        if (n4kVar == null || (str3 = n4kVar.b) == null) {
            str2 = str;
        } else {
            String str5 = xcg.X0(str3) ? null : str3;
            if (str5 != null) {
                str2 = str5;
            } else {
                str2 = str;
            }
        }
        String strA = qqh.a(w4kVar.c);
        boolean zI = e77.i(w4kVar.d, "vip");
        if (yjjVar == null || (strB = yjjVar.f) == null) {
            gu3 gu3Var = gu3.a;
            strB = gu3.B();
        }
        return new x0g(l2dVar, strValueOf, str, str2, strA, zI, strB, 128);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008b, code lost:
    
        if (r9.c(r11, r10, r1) == r6) goto L33;
     */
    @Override // defpackage.y0g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r10, defpackage.ja3 r11) {
        /*
            r9 = this;
            java.lang.String r0 = "Failed to remove follower: "
            boolean r1 = r11 instanceof defpackage.c0k
            if (r1 == 0) goto L15
            r1 = r11
            c0k r1 = (defpackage.c0k) r1
            int r2 = r1.z
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.z = r2
            goto L1c
        L15:
            c0k r1 = new c0k
            la3 r11 = (defpackage.la3) r11
            r1.<init>(r9, r11)
        L1c:
            java.lang.Object r11 = r1.x
            int r2 = r1.z
            r3 = 0
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            goto L8e
        L2f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r3
        L35:
            long r7 = r1.w
            java.lang.String r10 = r1.v
            defpackage.d26.N(r11)     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            goto L58
        L3d:
            defpackage.d26.N(r11)
            java.lang.Long r11 = defpackage.edg.J0(r10)
            if (r11 == 0) goto L9a
            long r7 = r11.longValue()
            tzj r11 = r9.a     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r1.v = r10     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r1.w = r7     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r1.z = r5     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            java.lang.Object r11 = r11.d(r7, r1)     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            if (r11 == r6) goto L8d
        L58:
            pbd r11 = (defpackage.pbd) r11     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            boolean r2 = r11.a()     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            int r11 = r11.a
            if (r2 != 0) goto L7d
            r2 = 404(0x194, float:5.66E-43)
            if (r11 == r2) goto L7d
            java.lang.Exception r9 = new java.lang.Exception     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r10.<init>(r0)     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r10.append(r11)     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r9.<init>(r10)     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            acd r10 = new acd     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r10.<init>(r9)     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            return r10
        L7d:
            w0g r9 = r9.b     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            l2d r11 = defpackage.l2d.t     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r1.v = r3     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r1.w = r7     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            r1.z = r4     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            java.lang.Object r9 = r9.c(r11, r10, r1)     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            if (r9 != r6) goto L8e
        L8d:
            return r6
        L8e:
            woi r9 = defpackage.woi.a     // Catch: java.lang.Exception -> L91 java.util.concurrent.CancellationException -> L98
            return r9
        L91:
            r9 = move-exception
            acd r10 = new acd
            r10.<init>(r9)
            return r10
        L98:
            r9 = move-exception
            throw r9
        L9a:
            java.lang.IllegalArgumentException r9 = o(r10)
            acd r10 = new acd
            r10.<init>(r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0k.a(java.lang.String, ja3):java.lang.Object");
    }

    @Override // defpackage.y0g
    public final Object b(int i2, int i3, ja3 ja3Var, String str) {
        return new d0g(null, null, null, 15);
    }

    @Override // defpackage.y0g
    public final Object c(int i2, int i3, ja3 ja3Var, String str) {
        return t(str, i2, 50, new ks5(4, this.a, tzj.class, "getUserFollowing", "getUserFollowing(JIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 8), new bwj((byte) 7, false), (la3) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x010e A[EDGE_INSN: B:115:0x010e->B:71:0x010e BREAK  A[LOOP:0: B:62:0x00f0->B:117:0x00f0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0145 A[EDGE_INSN: B:121:0x0145->B:84:0x0145 BREAK  A[LOOP:1: B:75:0x0127->B:122:0x0127], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be A[Catch: Exception -> 0x0162, CancellationException -> 0x0171, all -> 0x0176, TryCatch #5 {all -> 0x0176, blocks: (B:74:0x011e, B:75:0x0127, B:78:0x012f, B:80:0x0139, B:83:0x0141, B:84:0x0145, B:54:0x00d3, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:62:0x00f0, B:65:0x00f8, B:67:0x0102, B:70:0x010a, B:71:0x010e, B:33:0x0077, B:44:0x00b0, B:47:0x00ba, B:49:0x00be, B:51:0x00c4, B:39:0x0093, B:42:0x00a4), top: B:110:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4 A[Catch: Exception -> 0x0162, CancellationException -> 0x0171, all -> 0x0176, TryCatch #5 {all -> 0x0176, blocks: (B:74:0x011e, B:75:0x0127, B:78:0x012f, B:80:0x0139, B:83:0x0141, B:84:0x0145, B:54:0x00d3, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:62:0x00f0, B:65:0x00f8, B:67:0x0102, B:70:0x010a, B:71:0x010e, B:33:0x0077, B:44:0x00b0, B:47:0x00ba, B:49:0x00be, B:51:0x00c4, B:39:0x0093, B:42:0x00a4), top: B:110:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e1 A[Catch: Exception -> 0x0162, CancellationException -> 0x0171, all -> 0x0176, TryCatch #5 {all -> 0x0176, blocks: (B:74:0x011e, B:75:0x0127, B:78:0x012f, B:80:0x0139, B:83:0x0141, B:84:0x0145, B:54:0x00d3, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:62:0x00f0, B:65:0x00f8, B:67:0x0102, B:70:0x010a, B:71:0x010e, B:33:0x0077, B:44:0x00b0, B:47:0x00ba, B:49:0x00be, B:51:0x00c4, B:39:0x0093, B:42:0x00a4), top: B:110:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7 A[Catch: Exception -> 0x0162, CancellationException -> 0x0171, all -> 0x0176, TryCatch #5 {all -> 0x0176, blocks: (B:74:0x011e, B:75:0x0127, B:78:0x012f, B:80:0x0139, B:83:0x0141, B:84:0x0145, B:54:0x00d3, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:62:0x00f0, B:65:0x00f8, B:67:0x0102, B:70:0x010a, B:71:0x010e, B:33:0x0077, B:44:0x00b0, B:47:0x00ba, B:49:0x00be, B:51:0x00c4, B:39:0x0093, B:42:0x00a4), top: B:110:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8 A[Catch: Exception -> 0x0162, CancellationException -> 0x0171, all -> 0x0176, TRY_ENTER, TryCatch #5 {all -> 0x0176, blocks: (B:74:0x011e, B:75:0x0127, B:78:0x012f, B:80:0x0139, B:83:0x0141, B:84:0x0145, B:54:0x00d3, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:62:0x00f0, B:65:0x00f8, B:67:0x0102, B:70:0x010a, B:71:0x010e, B:33:0x0077, B:44:0x00b0, B:47:0x00ba, B:49:0x00be, B:51:0x00c4, B:39:0x0093, B:42:0x00a4), top: B:110:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0102 A[Catch: Exception -> 0x0162, CancellationException -> 0x0171, all -> 0x0176, TryCatch #5 {all -> 0x0176, blocks: (B:74:0x011e, B:75:0x0127, B:78:0x012f, B:80:0x0139, B:83:0x0141, B:84:0x0145, B:54:0x00d3, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:62:0x00f0, B:65:0x00f8, B:67:0x0102, B:70:0x010a, B:71:0x010e, B:33:0x0077, B:44:0x00b0, B:47:0x00ba, B:49:0x00be, B:51:0x00c4, B:39:0x0093, B:42:0x00a4), top: B:110:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0107  */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f A[Catch: Exception -> 0x0162, CancellationException -> 0x0171, all -> 0x0176, TRY_ENTER, TryCatch #5 {all -> 0x0176, blocks: (B:74:0x011e, B:75:0x0127, B:78:0x012f, B:80:0x0139, B:83:0x0141, B:84:0x0145, B:54:0x00d3, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:62:0x00f0, B:65:0x00f8, B:67:0x0102, B:70:0x010a, B:71:0x010e, B:33:0x0077, B:44:0x00b0, B:47:0x00ba, B:49:0x00be, B:51:0x00c4, B:39:0x0093, B:42:0x00a4), top: B:110:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0139 A[Catch: Exception -> 0x0162, CancellationException -> 0x0171, all -> 0x0176, TryCatch #5 {all -> 0x0176, blocks: (B:74:0x011e, B:75:0x0127, B:78:0x012f, B:80:0x0139, B:83:0x0141, B:84:0x0145, B:54:0x00d3, B:57:0x00dd, B:59:0x00e1, B:61:0x00e7, B:62:0x00f0, B:65:0x00f8, B:67:0x0102, B:70:0x010a, B:71:0x010e, B:33:0x0077, B:44:0x00b0, B:47:0x00ba, B:49:0x00be, B:51:0x00c4, B:39:0x0093, B:42:0x00a4), top: B:110:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:81:0x013e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0155  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [v4a] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15, types: [v4a] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [b0k, ja3] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [t4a] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [t4a] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [v4a] */
    /* JADX WARN: Type inference failed for: r3v12, types: [v4a] */
    /* JADX WARN: Type inference failed for: r3v13, types: [v4a] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [v4a] */
    /* JADX WARN: Type inference failed for: r3v8, types: [t4a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [w0g] */
    /* JADX WARN: Type inference failed for: r5v0, types: [tzj] */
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
    @Override // defpackage.y0g
    public final Object d(la3 la3Var) throws Throwable {
        ?? b0kVar;
        ?? r2;
        ?? r3;
        ?? r4;
        long jA;
        Object objC;
        ?? r5;
        long j;
        long j2;
        List list;
        ArrayList arrayList;
        Iterator it;
        boolean zHasNext;
        l2d l2dVar;
        yjj yjjVar;
        w4k w4kVar;
        x0g x0gVarS;
        long j3;
        List list2;
        Object objB;
        ?? r6;
        pbd pbdVar;
        ArrayList arrayList2;
        Iterator it2;
        boolean zHasNext2;
        l2d l2dVar2;
        yjj yjjVar2;
        w4k w4kVar2;
        x0g x0gVarS2;
        ?? r7;
        pbd pbdVar2;
        if (la3Var instanceof b0k) {
            b0k b0kVar2 = (b0k) la3Var;
            int i2 = b0kVar2.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b0kVar2.A = i2 - Integer.MIN_VALUE;
                b0kVar = b0kVar2;
            } else {
                b0kVar = new b0k(this, la3Var);
            }
        } else {
            b0kVar = new b0k(this, la3Var);
        }
        Object obj = b0kVar.y;
        ?? r8 = b0kVar.A;
        ?? r9 = this.b;
        ?? r10 = this.a;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            try {
                try {
                    if (r8 == 0) {
                        d26.N(obj);
                        ?? r0 = this.g;
                        b0kVar.v = r0;
                        b0kVar.A = 1;
                        if (r0.c(b0kVar) != jc3Var) {
                            r4 = r0;
                        }
                        return jc3Var;
                    }
                    if (r8 == 1) {
                        v4a v4aVar = b0kVar.v;
                        d26.N(obj);
                        r4 = v4aVar;
                    } else {
                        if (r8 == 2) {
                            long j4 = b0kVar.x;
                            v4a v4aVar2 = b0kVar.v;
                            d26.N(obj);
                            objC = obj;
                            jA = j4;
                            r7 = v4aVar2;
                            if (!((pbd) objC).a()) {
                                objC = null;
                            }
                            pbdVar2 = (pbd) objC;
                            r5 = r7;
                            if (pbdVar2 != null) {
                                list2 = (List) pbdVar2.d;
                                r5 = r7;
                                if (list2 != null) {
                                    b0kVar.v = r7;
                                    b0kVar.w = list2;
                                    b0kVar.x = jA;
                                    b0kVar.A = 3;
                                    objB = r10.b(b0kVar);
                                    if (objB != jc3Var) {
                                        j3 = jA;
                                        r6 = r7;
                                        if (!((pbd) objB).a()) {
                                            objB = null;
                                        }
                                        pbdVar = (pbd) objB;
                                        r5 = r6;
                                        if (pbdVar != null) {
                                            list = (List) pbdVar.d;
                                            r5 = r6;
                                            if (list != null) {
                                                arrayList2 = new ArrayList();
                                                it2 = list2.iterator();
                                                while (true) {
                                                    zHasNext2 = it2.hasNext();
                                                    l2dVar2 = l2d.q;
                                                    if (!zHasNext2) {
                                                        break;
                                                        break;
                                                    }
                                                    yjjVar2 = (yjj) it2.next();
                                                    w4kVar2 = yjjVar2.c;
                                                    if (w4kVar2 != null) {
                                                        x0gVarS2 = s(w4kVar2, l2dVar2, yjjVar2);
                                                    } else {
                                                        x0gVarS2 = null;
                                                    }
                                                    if (x0gVarS2 != null) {
                                                        arrayList2.add(x0gVarS2);
                                                    }
                                                }
                                                b0kVar.v = r6;
                                                b0kVar.w = list;
                                                b0kVar.x = j3;
                                                b0kVar.A = 4;
                                                if (r9.f(l2dVar2, arrayList2, b0kVar) != jc3Var) {
                                                    j2 = j3;
                                                    r8 = r6;
                                                    arrayList = new ArrayList();
                                                    it = list.iterator();
                                                    while (true) {
                                                        zHasNext = it.hasNext();
                                                        l2dVar = l2d.t;
                                                        if (zHasNext) {
                                                            break;
                                                            break;
                                                        }
                                                        yjjVar = (yjj) it.next();
                                                        w4kVar = yjjVar.d;
                                                        if (w4kVar != null) {
                                                            x0gVarS = s(w4kVar, l2dVar, yjjVar);
                                                        } else {
                                                            x0gVarS = null;
                                                        }
                                                        if (x0gVarS != null) {
                                                            arrayList.add(x0gVarS);
                                                        }
                                                        b0kVar.g(null);
                                                        throw th;
                                                    }
                                                    b0kVar.v = r8;
                                                    b0kVar.w = null;
                                                    b0kVar.x = j2;
                                                    b0kVar.A = 5;
                                                    if (r9.f(l2dVar, arrayList, b0kVar) != jc3Var) {
                                                        r2 = r8;
                                                        j = j2;
                                                        this.h = j;
                                                        r3 = r2;
                                                        r3.g(null);
                                                        return woiVar;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return jc3Var;
                                }
                            }
                            r5.g(null);
                            return woiVar;
                        }
                        try {
                            if (r8 != 3) {
                                if (r8 != 4) {
                                    if (r8 != 5) {
                                        ds.r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    j = b0kVar.x;
                                    r2 = b0kVar.v;
                                    try {
                                        d26.N(obj);
                                        r2 = r2;
                                        this.h = j;
                                        r3 = r2;
                                    } catch (CancellationException e) {
                                        throw e;
                                    } catch (Exception e2) {
                                        e = e2;
                                        leg.g0(this.c.a, "Own follow graph refresh failed", e);
                                        r3 = r2;
                                    }
                                    r3.g(null);
                                    return woiVar;
                                }
                                j2 = b0kVar.x;
                                List list3 = b0kVar.w;
                                v4a v4aVar3 = b0kVar.v;
                                d26.N(obj);
                                list = list3;
                                r8 = v4aVar3;
                                arrayList = new ArrayList();
                                it = list.iterator();
                                while (true) {
                                    zHasNext = it.hasNext();
                                    l2dVar = l2d.t;
                                    if (zHasNext) {
                                        break;
                                    }
                                    yjjVar = (yjj) it.next();
                                    w4kVar = yjjVar.d;
                                    if (w4kVar != null) {
                                        x0gVarS = s(w4kVar, l2dVar, yjjVar);
                                    } else {
                                        x0gVarS = null;
                                    }
                                    if (x0gVarS != null) {
                                        arrayList.add(x0gVarS);
                                    }
                                    b0kVar.g(null);
                                    throw th;
                                }
                                b0kVar.v = r8;
                                b0kVar.w = null;
                                b0kVar.x = j2;
                                b0kVar.A = 5;
                                if (r9.f(l2dVar, arrayList, b0kVar) != jc3Var) {
                                    r2 = r8;
                                    j = j2;
                                    this.h = j;
                                    r3 = r2;
                                    r3.g(null);
                                    return woiVar;
                                }
                                return jc3Var;
                            }
                            j3 = b0kVar.x;
                            List list4 = b0kVar.w;
                            v4a v4aVar4 = b0kVar.v;
                            d26.N(obj);
                            list2 = list4;
                            r6 = v4aVar4;
                            objB = obj;
                            if (!((pbd) objB).a()) {
                                objB = null;
                            }
                            pbdVar = (pbd) objB;
                            r5 = r6;
                            if (pbdVar != null) {
                                list = (List) pbdVar.d;
                                r5 = r6;
                                if (list != null) {
                                    arrayList2 = new ArrayList();
                                    it2 = list2.iterator();
                                    while (true) {
                                        zHasNext2 = it2.hasNext();
                                        l2dVar2 = l2d.q;
                                        if (!zHasNext2) {
                                            break;
                                        }
                                        yjjVar2 = (yjj) it2.next();
                                        w4kVar2 = yjjVar2.c;
                                        if (w4kVar2 != null) {
                                            x0gVarS2 = s(w4kVar2, l2dVar2, yjjVar2);
                                        } else {
                                            x0gVarS2 = null;
                                        }
                                        if (x0gVarS2 != null) {
                                            arrayList2.add(x0gVarS2);
                                        }
                                    }
                                    b0kVar.v = r6;
                                    b0kVar.w = list;
                                    b0kVar.x = j3;
                                    b0kVar.A = 4;
                                    if (r9.f(l2dVar2, arrayList2, b0kVar) != jc3Var) {
                                        j2 = j3;
                                        r8 = r6;
                                        arrayList = new ArrayList();
                                        it = list.iterator();
                                        while (true) {
                                            zHasNext = it.hasNext();
                                            l2dVar = l2d.t;
                                            if (zHasNext) {
                                                break;
                                                break;
                                            }
                                            yjjVar = (yjj) it.next();
                                            w4kVar = yjjVar.d;
                                            if (w4kVar != null) {
                                                x0gVarS = s(w4kVar, l2dVar, yjjVar);
                                            } else {
                                                x0gVarS = null;
                                            }
                                            if (x0gVarS != null) {
                                                arrayList.add(x0gVarS);
                                            }
                                            b0kVar.g(null);
                                            throw th;
                                        }
                                        b0kVar.v = r8;
                                        b0kVar.w = null;
                                        b0kVar.x = j2;
                                        b0kVar.A = 5;
                                        if (r9.f(l2dVar, arrayList, b0kVar) != jc3Var) {
                                            r2 = r8;
                                            j = j2;
                                            this.h = j;
                                            r3 = r2;
                                            r3.g(null);
                                            return woiVar;
                                        }
                                    }
                                    return jc3Var;
                                }
                            }
                            r5.g(null);
                            return woiVar;
                        } catch (CancellationException e3) {
                            throw e3;
                        } catch (Exception e4) {
                            e = e4;
                            r2 = r10;
                            leg.g0(this.c.a, "Own follow graph refresh failed", e);
                            r3 = r2;
                        } catch (Throwable th) {
                            th = th;
                            b0kVar = r10;
                        }
                    }
                    gu3 gu3Var = gu3.a;
                    jA = gu3.A();
                    r5 = r4;
                    if (jA - this.h >= 60000) {
                        b0kVar.v = r4;
                        b0kVar.x = jA;
                        b0kVar.A = 2;
                        objC = r10.c(b0kVar);
                        r7 = r4;
                        if (objC != jc3Var) {
                            if (!((pbd) objC).a()) {
                                objC = null;
                            }
                            pbdVar2 = (pbd) objC;
                            r5 = r7;
                            if (pbdVar2 != null) {
                                list2 = (List) pbdVar2.d;
                                r5 = r7;
                                if (list2 != null) {
                                    b0kVar.v = r7;
                                    b0kVar.w = list2;
                                    b0kVar.x = jA;
                                    b0kVar.A = 3;
                                    objB = r10.b(b0kVar);
                                    if (objB != jc3Var) {
                                        j3 = jA;
                                        r6 = r7;
                                        if (!((pbd) objB).a()) {
                                            objB = null;
                                        }
                                        pbdVar = (pbd) objB;
                                        r5 = r6;
                                        if (pbdVar != null) {
                                            list = (List) pbdVar.d;
                                            r5 = r6;
                                            if (list != null) {
                                                arrayList2 = new ArrayList();
                                                it2 = list2.iterator();
                                                while (true) {
                                                    zHasNext2 = it2.hasNext();
                                                    l2dVar2 = l2d.q;
                                                    if (!zHasNext2) {
                                                        break;
                                                        break;
                                                    }
                                                    yjjVar2 = (yjj) it2.next();
                                                    w4kVar2 = yjjVar2.c;
                                                    if (w4kVar2 != null) {
                                                        x0gVarS2 = s(w4kVar2, l2dVar2, yjjVar2);
                                                    } else {
                                                        x0gVarS2 = null;
                                                    }
                                                    if (x0gVarS2 != null) {
                                                        arrayList2.add(x0gVarS2);
                                                    }
                                                }
                                                b0kVar.v = r6;
                                                b0kVar.w = list;
                                                b0kVar.x = j3;
                                                b0kVar.A = 4;
                                                if (r9.f(l2dVar2, arrayList2, b0kVar) != jc3Var) {
                                                    j2 = j3;
                                                    r8 = r6;
                                                    arrayList = new ArrayList();
                                                    it = list.iterator();
                                                    while (true) {
                                                        zHasNext = it.hasNext();
                                                        l2dVar = l2d.t;
                                                        if (zHasNext) {
                                                            break;
                                                            break;
                                                        }
                                                        yjjVar = (yjj) it.next();
                                                        w4kVar = yjjVar.d;
                                                        if (w4kVar != null) {
                                                            x0gVarS = s(w4kVar, l2dVar, yjjVar);
                                                        } else {
                                                            x0gVarS = null;
                                                        }
                                                        if (x0gVarS != null) {
                                                            arrayList.add(x0gVarS);
                                                        }
                                                        b0kVar.g(null);
                                                        throw th;
                                                    }
                                                    b0kVar.v = r8;
                                                    b0kVar.w = null;
                                                    b0kVar.x = j2;
                                                    b0kVar.A = 5;
                                                    if (r9.f(l2dVar, arrayList, b0kVar) != jc3Var) {
                                                        r2 = r8;
                                                        j = j2;
                                                        this.h = j;
                                                        r3 = r2;
                                                        r3.g(null);
                                                        return woiVar;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return jc3Var;
                    }
                    r5.g(null);
                    return woiVar;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                b0kVar = r8;
            }
        } catch (CancellationException e5) {
            throw e5;
        } catch (Exception e6) {
            e = e6;
            r2 = r8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y0g
    public final Object e(ja3 ja3Var) {
        a0k a0kVar;
        if (ja3Var instanceof a0k) {
            a0kVar = (a0k) ja3Var;
            int i2 = a0kVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a0kVar.x = i2 - Integer.MIN_VALUE;
            } else {
                a0kVar = new a0k(this, (la3) ja3Var);
            }
        } else {
            a0kVar = new a0k(this, (la3) ja3Var);
        }
        Object obj = a0kVar.v;
        int i3 = a0kVar.x;
        ja3 ja3Var2 = null;
        byte b = 1;
        if (i3 != 0) {
            if (i3 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        gt5 zzjVar = new zzj(this, ja3Var2, b);
        a0kVar.x = 1;
        Serializable serializableP = p(false, zzjVar, a0kVar);
        Serializable serializable = jc3.q;
        return serializableP == serializable ? serializable : serializableP;
    }

    @Override // defpackage.y0g
    public final oyc f() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b0 A[Catch: Exception -> 0x016a, CancellationException -> 0x0198, LOOP:2: B:39:0x00b0->B:101:?, LOOP_START, TryCatch #1 {Exception -> 0x016a, blocks: (B:68:0x0142, B:70:0x0152, B:72:0x0163, B:71:0x015a, B:37:0x00a8, B:39:0x00b0, B:41:0x00c0, B:43:0x00d1, B:45:0x00d7, B:42:0x00c8, B:47:0x00f5, B:49:0x00fb, B:51:0x00ff, B:54:0x0109, B:56:0x010d, B:58:0x0113, B:60:0x0117, B:63:0x0125, B:62:0x011b, B:35:0x0098), top: B:90:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0 A[Catch: Exception -> 0x016a, CancellationException -> 0x0198, TryCatch #1 {Exception -> 0x016a, blocks: (B:68:0x0142, B:70:0x0152, B:72:0x0163, B:71:0x015a, B:37:0x00a8, B:39:0x00b0, B:41:0x00c0, B:43:0x00d1, B:45:0x00d7, B:42:0x00c8, B:47:0x00f5, B:49:0x00fb, B:51:0x00ff, B:54:0x0109, B:56:0x010d, B:58:0x0113, B:60:0x0117, B:63:0x0125, B:62:0x011b, B:35:0x0098), top: B:90:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8 A[Catch: Exception -> 0x016a, CancellationException -> 0x0198, TryCatch #1 {Exception -> 0x016a, blocks: (B:68:0x0142, B:70:0x0152, B:72:0x0163, B:71:0x015a, B:37:0x00a8, B:39:0x00b0, B:41:0x00c0, B:43:0x00d1, B:45:0x00d7, B:42:0x00c8, B:47:0x00f5, B:49:0x00fb, B:51:0x00ff, B:54:0x0109, B:56:0x010d, B:58:0x0113, B:60:0x0117, B:63:0x0125, B:62:0x011b, B:35:0x0098), top: B:90:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5 A[Catch: Exception -> 0x016a, CancellationException -> 0x0198, TryCatch #1 {Exception -> 0x016a, blocks: (B:68:0x0142, B:70:0x0152, B:72:0x0163, B:71:0x015a, B:37:0x00a8, B:39:0x00b0, B:41:0x00c0, B:43:0x00d1, B:45:0x00d7, B:42:0x00c8, B:47:0x00f5, B:49:0x00fb, B:51:0x00ff, B:54:0x0109, B:56:0x010d, B:58:0x0113, B:60:0x0117, B:63:0x0125, B:62:0x011b, B:35:0x0098), top: B:90:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb A[Catch: Exception -> 0x016a, CancellationException -> 0x0198, TryCatch #1 {Exception -> 0x016a, blocks: (B:68:0x0142, B:70:0x0152, B:72:0x0163, B:71:0x015a, B:37:0x00a8, B:39:0x00b0, B:41:0x00c0, B:43:0x00d1, B:45:0x00d7, B:42:0x00c8, B:47:0x00f5, B:49:0x00fb, B:51:0x00ff, B:54:0x0109, B:56:0x010d, B:58:0x0113, B:60:0x0117, B:63:0x0125, B:62:0x011b, B:35:0x0098), top: B:90:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109 A[Catch: Exception -> 0x016a, CancellationException -> 0x0198, TRY_ENTER, TryCatch #1 {Exception -> 0x016a, blocks: (B:68:0x0142, B:70:0x0152, B:72:0x0163, B:71:0x015a, B:37:0x00a8, B:39:0x00b0, B:41:0x00c0, B:43:0x00d1, B:45:0x00d7, B:42:0x00c8, B:47:0x00f5, B:49:0x00fb, B:51:0x00ff, B:54:0x0109, B:56:0x010d, B:58:0x0113, B:60:0x0117, B:63:0x0125, B:62:0x011b, B:35:0x0098), top: B:90:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x010c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0113 A[Catch: Exception -> 0x016a, CancellationException -> 0x0198, TryCatch #1 {Exception -> 0x016a, blocks: (B:68:0x0142, B:70:0x0152, B:72:0x0163, B:71:0x015a, B:37:0x00a8, B:39:0x00b0, B:41:0x00c0, B:43:0x00d1, B:45:0x00d7, B:42:0x00c8, B:47:0x00f5, B:49:0x00fb, B:51:0x00ff, B:54:0x0109, B:56:0x010d, B:58:0x0113, B:60:0x0117, B:63:0x0125, B:62:0x011b, B:35:0x0098), top: B:90:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x011b A[Catch: Exception -> 0x016a, CancellationException -> 0x0198, TryCatch #1 {Exception -> 0x016a, blocks: (B:68:0x0142, B:70:0x0152, B:72:0x0163, B:71:0x015a, B:37:0x00a8, B:39:0x00b0, B:41:0x00c0, B:43:0x00d1, B:45:0x00d7, B:42:0x00c8, B:47:0x00f5, B:49:0x00fb, B:51:0x00ff, B:54:0x0109, B:56:0x010d, B:58:0x0113, B:60:0x0117, B:63:0x0125, B:62:0x011b, B:35:0x0098), top: B:90:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x013c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016a, code lost:
    
        r13 = e;
     */
    @Override // defpackage.y0g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0k.g(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y0g
    public final Object h(long j, ja3 ja3Var) {
        uzj uzjVar;
        if (ja3Var instanceof uzj) {
            uzjVar = (uzj) ja3Var;
            int i2 = uzjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uzjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                uzjVar = new uzj(this, (la3) ja3Var);
            }
        } else {
            uzjVar = new uzj(this, (la3) ja3Var);
        }
        Object obj = uzjVar.v;
        int i3 = uzjVar.x;
        if (i3 != 0) {
            if (i3 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        uzjVar.x = 1;
        Object objQ = q(j, uzjVar, "approved");
        Object obj2 = jc3.q;
        return objQ == obj2 ? obj2 : objQ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y0g
    public final Object i(long j, ja3 ja3Var) {
        wzj wzjVar;
        if (ja3Var instanceof wzj) {
            wzjVar = (wzj) ja3Var;
            int i2 = wzjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wzjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                wzjVar = new wzj(this, (la3) ja3Var);
            }
        } else {
            wzjVar = new wzj(this, (la3) ja3Var);
        }
        Object obj = wzjVar.v;
        int i3 = wzjVar.x;
        if (i3 != 0) {
            if (i3 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        wzjVar.x = 1;
        Object objQ = q(j, wzjVar, "denied");
        Object obj2 = jc3.q;
        return objQ == obj2 ? obj2 : objQ;
    }

    @Override // defpackage.y0g
    public final oyc j() {
        return this.f;
    }

    @Override // defpackage.y0g
    public final Object k(int i2, int i3, ja3 ja3Var, String str) {
        return t(str, i2, 50, new ks5(4, this.a, tzj.class, "getUserFollowers", "getUserFollowers(JIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 7), new bwj((byte) 6, false), (la3) ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y0g
    public final Object l(ja3 ja3Var) {
        yzj yzjVar;
        if (ja3Var instanceof yzj) {
            yzjVar = (yzj) ja3Var;
            int i2 = yzjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yzjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                yzjVar = new yzj(this, (la3) ja3Var);
            }
        } else {
            yzjVar = new yzj(this, (la3) ja3Var);
        }
        Object obj = yzjVar.v;
        int i3 = yzjVar.x;
        ja3 ja3Var2 = null;
        if (i3 != 0) {
            if (i3 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        gt5 zzjVar = new zzj(this, ja3Var2, (byte) 0);
        yzjVar.x = 1;
        Serializable serializableP = p(true, zzjVar, yzjVar);
        Serializable serializable = jc3.q;
        return serializableP == serializable ? serializable : serializableP;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0124 A[Catch: Exception -> 0x0190, CancellationException -> 0x01aa, PHI: r2 r4 r7 r8 r9
      0x0124: PHI (r2v13 java.lang.Object) = (r2v12 java.lang.Object), (r2v1 java.lang.Object) binds: [B:50:0x0122, B:23:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r4v13 ??) = (r4v21 ??), (r4v22 ??) binds: [B:50:0x0122, B:23:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r7v8 x0g) = (r7v6 x0g), (r7v10 x0g) binds: [B:50:0x0122, B:23:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r8v6 rl5) = (r8v4 rl5), (r8v9 rl5) binds: [B:50:0x0122, B:23:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r9v7 java.lang.String) = (r9v4 java.lang.String), (r9v11 java.lang.String) binds: [B:50:0x0122, B:23:0x0065] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0190, blocks: (B:19:0x0055, B:57:0x0146, B:51:0x0124, B:53:0x012d, B:55:0x0133, B:59:0x0164, B:61:0x0176, B:63:0x0187, B:65:0x018d, B:62:0x017e, B:49:0x0111), top: B:77:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x012d A[Catch: Exception -> 0x0190, CancellationException -> 0x01aa, TryCatch #0 {Exception -> 0x0190, blocks: (B:19:0x0055, B:57:0x0146, B:51:0x0124, B:53:0x012d, B:55:0x0133, B:59:0x0164, B:61:0x0176, B:63:0x0187, B:65:0x018d, B:62:0x017e, B:49:0x0111), top: B:77:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0176 A[Catch: Exception -> 0x0190, CancellationException -> 0x01aa, TryCatch #0 {Exception -> 0x0190, blocks: (B:19:0x0055, B:57:0x0146, B:51:0x0124, B:53:0x012d, B:55:0x0133, B:59:0x0164, B:61:0x0176, B:63:0x0187, B:65:0x018d, B:62:0x017e, B:49:0x0111), top: B:77:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:62:0x017e A[Catch: Exception -> 0x0190, CancellationException -> 0x01aa, TryCatch #0 {Exception -> 0x0190, blocks: (B:19:0x0055, B:57:0x0146, B:51:0x0124, B:53:0x012d, B:55:0x0133, B:59:0x0164, B:61:0x0176, B:63:0x0187, B:65:0x018d, B:62:0x017e, B:49:0x0111), top: B:77:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0144, code lost:
    
        if (r(r9, r7, r8, r3) != r13) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01a2, code lost:
    
        if (r(r9, r7, r8, r3) == r13) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [k0k] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [long] */
    /* JADX WARN: Type inference failed for: r4v13, types: [long] */
    /* JADX WARN: Type inference failed for: r4v17, types: [long] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [x0g] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [rl5] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v10 */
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
    @Override // defpackage.y0g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.String r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0k.m(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y0g
    public final Object n(String str, la3 la3Var) {
        vzj vzjVar;
        if (la3Var instanceof vzj) {
            vzjVar = (vzj) la3Var;
            int i2 = vzjVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vzjVar.y = i2 - Integer.MIN_VALUE;
            } else {
                vzjVar = new vzj(this, la3Var);
            }
        } else {
            vzjVar = new vzj(this, la3Var);
        }
        Object objM0 = vzjVar.w;
        int i3 = vzjVar.y;
        ja3 ja3Var = null;
        pl5 pl5Var = pl5.a;
        try {
            if (i3 == 0) {
                d26.N(objM0);
                w0g w0gVar = this.b;
                vzjVar.v = str;
                vzjVar.y = 1;
                objM0 = leg.M0(vzjVar, new sse(str, ja3Var, (byte) 14), w0gVar.a, true, false);
                jc3 jc3Var = jc3.q;
                if (objM0 == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = vzjVar.v;
                d26.N(objM0);
            }
            if (((Boolean) objM0).booleanValue()) {
                return nl5.a;
            }
            Object obj = ((Map) this.e.getValue()).get(str);
            ql5 ql5Var = ql5.a;
            return e77.i(obj, ql5Var) ? ql5Var : pl5Var;
        } catch (Exception e) {
            leg.g0(this.c.a, "Error checking follow status from DB", e);
            return pl5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Serializable p(boolean z, gt5 gt5Var, la3 la3Var) {
        d0k d0kVar;
        if (la3Var instanceof d0k) {
            d0kVar = (d0k) la3Var;
            int i2 = d0kVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d0kVar.y = i2 - Integer.MIN_VALUE;
            } else {
                d0kVar = new d0k(this, la3Var);
            }
        } else {
            d0kVar = new d0k(this, la3Var);
        }
        Object objJ = d0kVar.w;
        int i3 = d0kVar.y;
        try {
            if (i3 == 0) {
                d26.N(objJ);
                d0kVar.v = z;
                d0kVar.y = 1;
                objJ = gt5Var.j(d0kVar);
                jc3 jc3Var = jc3.q;
                if (objJ == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = d0kVar.v;
                d26.N(objJ);
            }
            pbd pbdVar = (pbd) objJ;
            if (!pbdVar.a()) {
                return new acd(new Exception("Failed to get follow requests: " + pbdVar.a));
            }
            Iterable iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                sk5 sk5VarP = qqh.p((yjj) it.next(), z);
                if (sk5VarP != null) {
                    arrayList.add(sk5VarP);
                }
            }
            return arrayList;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
    
        if (r7.h(r10, r1) == r6) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(long r8, defpackage.la3 r10, java.lang.String r11) {
        /*
            r7 = this;
            java.lang.String r0 = "Failed to resolve request: "
            boolean r1 = r10 instanceof defpackage.e0k
            if (r1 == 0) goto L15
            r1 = r10
            e0k r1 = (defpackage.e0k) r1
            int r2 = r1.z
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.z = r2
            goto L1a
        L15:
            e0k r1 = new e0k
            r1.<init>(r7, r10)
        L1a:
            java.lang.Object r10 = r1.x
            int r2 = r1.z
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r2 == 0) goto L3b
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2d
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            goto L94
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r5
        L33:
            long r8 = r1.v
            java.lang.String r11 = r1.w
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            goto L4c
        L3b:
            defpackage.d26.N(r10)
            tzj r10 = r7.a     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r1.w = r11     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r1.v = r8     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r1.z = r4     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            java.lang.Object r10 = r10.e(r8, r11, r1)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            if (r10 == r6) goto L93
        L4c:
            pbd r10 = (defpackage.pbd) r10     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            boolean r2 = r10.a()     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            if (r2 != 0) goto L6d
            java.lang.Exception r7 = new java.lang.Exception     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            int r8 = r10.a     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r9.<init>(r0)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r9.append(r8)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            java.lang.String r8 = r9.toString()     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r7.<init>(r8)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            acd r8 = new acd     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r8.<init>(r7)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            return r8
        L6d:
            java.lang.Object r10 = r10.d     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            yjj r10 = (defpackage.yjj) r10     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            java.lang.String r0 = "approved"
            boolean r11 = defpackage.e77.i(r11, r0)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            if (r11 == 0) goto L94
            if (r10 == 0) goto L94
            w4k r11 = r10.d     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            if (r11 == 0) goto L94
            l2d r0 = defpackage.l2d.t     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            x0g r10 = s(r11, r0, r10)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            w0g r7 = r7.b     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r1.w = r5     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r1.v = r8     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            r1.z = r3     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            java.lang.Object r7 = r7.h(r10, r1)     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            if (r7 != r6) goto L94
        L93:
            return r6
        L94:
            woi r7 = defpackage.woi.a     // Catch: java.lang.Exception -> L97 java.util.concurrent.CancellationException -> L9e
            return r7
        L97:
            r7 = move-exception
            acd r8 = new acd
            r8.<init>(r7)
            return r8
        L9e:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0k.q(long, la3, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(String str, x0g x0gVar, rl5 rl5Var, la3 la3Var) {
        f0k f0kVar;
        n5g n5gVar;
        Object value;
        Map mapSingletonMap;
        if (la3Var instanceof f0k) {
            f0kVar = (f0k) la3Var;
            int i2 = f0kVar.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f0kVar.z = i2 - Integer.MIN_VALUE;
            } else {
                f0kVar = new f0k(this, la3Var);
            }
        } else {
            f0kVar = new f0k(this, la3Var);
        }
        Object obj = f0kVar.x;
        int i3 = f0kVar.z;
        if (i3 == 0) {
            d26.N(obj);
            if (x0gVar != null) {
                f0kVar.v = str;
                f0kVar.w = rl5Var;
                f0kVar.z = 1;
                Object objH = this.b.h(x0gVar, f0kVar);
                jc3 jc3Var = jc3.q;
                if (objH == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rl5Var = f0kVar.w;
            str = f0kVar.v;
            d26.N(obj);
        }
        do {
            n5gVar = this.e;
            value = n5gVar.getValue();
            Map map = (Map) value;
            map.getClass();
            if (map.isEmpty()) {
                mapSingletonMap = Collections.singletonMap(str, rl5Var);
                mapSingletonMap.getClass();
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put(str, rl5Var);
                mapSingletonMap = linkedHashMap;
            }
        } while (!n5gVar.i(value, mapSingletonMap));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object t(String str, int i2, int i3, wt5 wt5Var, gt5 gt5Var, la3 la3Var) {
        j0k j0kVar;
        if (la3Var instanceof j0k) {
            j0kVar = (j0k) la3Var;
            int i4 = j0kVar.y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                j0kVar.y = i4 - Integer.MIN_VALUE;
            } else {
                j0kVar = new j0k(this, la3Var);
            }
        } else {
            j0kVar = new j0k(this, la3Var);
        }
        Object objN = j0kVar.w;
        int i5 = j0kVar.y;
        try {
            if (i5 == 0) {
                d26.N(objN);
                Long lJ0 = edg.J0(str);
                if (lJ0 == null) {
                    return new d0g(null, null, "Not a WeTrakr user id: ".concat(str), 11);
                }
                Object l = new Long(lJ0.longValue());
                Object num = new Integer(i2);
                if (i3 > 100) {
                    i3 = 100;
                }
                Object num2 = new Integer(i3);
                j0kVar.v = gt5Var;
                j0kVar.y = 1;
                objN = wt5Var.n(l, num, num2, j0kVar);
                Object obj = jc3.q;
                if (objN == obj) {
                    return obj;
                }
            } else {
                if (i5 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gt5Var = j0kVar.v;
                d26.N(objN);
            }
            pbd pbdVar = (pbd) objN;
            boolean zA = pbdVar.a();
            int i6 = pbdVar.a;
            if (!zA) {
                if (i6 == 403 && ql2.E0(i, wij.b(pbdVar).a())) {
                    return new d0g(null, null, null, 7);
                }
                return new d0g(null, null, "Failed to load users: " + i6, 11);
            }
            Iterable iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : iterable) {
                if (!e77.i(((yjj) obj2).b, "pending")) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj3 = arrayList.get(i7);
                i7++;
                w4k w4kVar = (w4k) gt5Var.j((yjj) obj3);
                sui suiVarS = w4kVar != null ? qqh.s(w4kVar) : null;
                if (suiVarS != null) {
                    arrayList2.add(suiVarS);
                }
            }
            return new d0g(arrayList2, ayc.z(pbdVar), null, 12);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new d0g(null, null, message, 11);
        }
    }
}
