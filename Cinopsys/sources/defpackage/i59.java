package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class i59 implements y0g {
    public final ao8 a;
    public final w0g b;
    public final ef8 c;
    public final oyc d;
    public final n5g e;
    public final oyc f;

    public i59(da3 da3Var, ao8 ao8Var, w0g w0gVar) {
        da3Var.getClass();
        ao8Var.getClass();
        w0gVar.getClass();
        this.a = ao8Var;
        this.b = w0gVar;
        this.c = new ef8("MdblistSocialSource");
        this.d = rn3.W(new pi3(w0gVar.d(), (byte) 1), da3Var, nqe.a, tp4.q);
        n5g n5gVarA = o5g.a(np4.q);
        this.e = n5gVarA;
        this.f = rn3.s(n5gVarA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y0g
    public final Object b(int i, int i2, ja3 ja3Var, String str) {
        a59 a59Var;
        if (ja3Var instanceof a59) {
            a59Var = (a59) ja3Var;
            int i3 = a59Var.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                a59Var.x = i3 - Integer.MIN_VALUE;
            } else {
                a59Var = new a59(this, (la3) ja3Var);
            }
        } else {
            a59Var = new a59(this, (la3) ja3Var);
        }
        Object objM0 = a59Var.v;
        int i4 = a59Var.x;
        ja3 ja3Var2 = null;
        byte b = 1;
        if (i4 == 0) {
            d26.N(objM0);
            if (!e77.i(str, "me")) {
                return new d0g(mp4.q, null, null, 14);
            }
            a59Var.x = 1;
            w0g w0gVar = this.b;
            objM0 = leg.M0(a59Var, new v0g(w0gVar, ja3Var2, b), w0gVar.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objM0);
        }
        Iterable iterable = (Iterable) objM0;
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(c2i.C((x0g) it.next()));
        }
        return new d0g(arrayList, null, null, 14);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.y0g
    public final Object c(int i, int i2, ja3 ja3Var, String str) {
        z49 z49Var;
        if (ja3Var instanceof z49) {
            z49Var = (z49) ja3Var;
            int i3 = z49Var.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                z49Var.x = i3 - Integer.MIN_VALUE;
            } else {
                z49Var = new z49(this, (la3) ja3Var);
            }
        } else {
            z49Var = new z49(this, (la3) ja3Var);
        }
        z49 z49Var2 = z49Var;
        Object objE = z49Var2.v;
        int i4 = z49Var2.x;
        try {
            if (i4 == 0) {
                d26.N(objE);
                ao8 ao8Var = this.a;
                z49Var2.x = 1;
                bm2 bm2Var = ao8Var.a;
                objE = bm2Var.e(qo6.b, "users/{username}/following", new wn8(str, null, i2, (byte) 0), new df7(bm2Var, (byte) 18), z49Var2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (!pbdVar.a()) {
                return new d0g(null, null, "Failed to load following: " + pbdVar.a, 11);
            }
            cs8 cs8Var = (cs8) pbdVar.d;
            List listB = cs8Var != null ? cs8Var.b() : null;
            if (listB == null) {
                listB = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                sui suiVarS = k2a.s((fs8) it.next());
                if (suiVarS != null) {
                    arrayList.add(suiVarS);
                }
            }
            return new d0g(arrayList, null, null, 14);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new d0g(null, null, message, 11);
        }
    }

    @Override // defpackage.y0g
    public final oyc f() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0105, code lost:
    
        if (r0.h(r14, r9) == r13) goto L48;
     */
    @Override // defpackage.y0g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r24, defpackage.la3 r25) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i59.g(java.lang.String, la3):java.lang.Object");
    }

    @Override // defpackage.y0g
    public final oyc j() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.y0g
    public final Object k(int i, int i2, ja3 ja3Var, String str) {
        y49 y49Var;
        if (ja3Var instanceof y49) {
            y49Var = (y49) ja3Var;
            int i3 = y49Var.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                y49Var.x = i3 - Integer.MIN_VALUE;
            } else {
                y49Var = new y49(this, (la3) ja3Var);
            }
        } else {
            y49Var = new y49(this, (la3) ja3Var);
        }
        y49 y49Var2 = y49Var;
        Object objE = y49Var2.v;
        int i4 = y49Var2.x;
        try {
            if (i4 == 0) {
                d26.N(objE);
                ao8 ao8Var = this.a;
                y49Var2.x = 1;
                bm2 bm2Var = ao8Var.a;
                objE = bm2Var.e(qo6.b, "users/{username}/followers", new wn8(str, null, i2, (byte) 1), new df7(bm2Var, (byte) 17), y49Var2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (!pbdVar.a()) {
                return new d0g(null, null, "Failed to load followers: " + pbdVar.a, 11);
            }
            cs8 cs8Var = (cs8) pbdVar.d;
            List listB = cs8Var != null ? cs8Var.b() : null;
            if (listB == null) {
                listB = mp4.q;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                sui suiVarS = k2a.s((fs8) it.next());
                if (suiVarS != null) {
                    arrayList.add(suiVarS);
                }
            }
            return new d0g(arrayList, null, null, 14);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new d0g(null, null, message, 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0114  */
    /* JADX WARN: Code duplicated, block: B:50:0x0120 A[Catch: Exception -> 0x01a9, TryCatch #1 {Exception -> 0x01a9, blocks: (B:20:0x0059, B:55:0x0138, B:57:0x0148, B:59:0x0159, B:61:0x015f, B:58:0x0150, B:23:0x0064, B:48:0x0117, B:50:0x0120, B:53:0x0128, B:63:0x017d, B:65:0x018f, B:67:0x01a0, B:69:0x01a6, B:66:0x0197), top: B:94:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0128 A[Catch: Exception -> 0x01a9, TryCatch #1 {Exception -> 0x01a9, blocks: (B:20:0x0059, B:55:0x0138, B:57:0x0148, B:59:0x0159, B:61:0x015f, B:58:0x0150, B:23:0x0064, B:48:0x0117, B:50:0x0120, B:53:0x0128, B:63:0x017d, B:65:0x018f, B:67:0x01a0, B:69:0x01a6, B:66:0x0197), top: B:94:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0148 A[Catch: Exception -> 0x01a9, TryCatch #1 {Exception -> 0x01a9, blocks: (B:20:0x0059, B:55:0x0138, B:57:0x0148, B:59:0x0159, B:61:0x015f, B:58:0x0150, B:23:0x0064, B:48:0x0117, B:50:0x0120, B:53:0x0128, B:63:0x017d, B:65:0x018f, B:67:0x01a0, B:69:0x01a6, B:66:0x0197), top: B:94:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0150 A[Catch: Exception -> 0x01a9, TryCatch #1 {Exception -> 0x01a9, blocks: (B:20:0x0059, B:55:0x0138, B:57:0x0148, B:59:0x0159, B:61:0x015f, B:58:0x0150, B:23:0x0064, B:48:0x0117, B:50:0x0120, B:53:0x0128, B:63:0x017d, B:65:0x018f, B:67:0x01a0, B:69:0x01a6, B:66:0x0197), top: B:94:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x018f A[Catch: Exception -> 0x01a9, TryCatch #1 {Exception -> 0x01a9, blocks: (B:20:0x0059, B:55:0x0138, B:57:0x0148, B:59:0x0159, B:61:0x015f, B:58:0x0150, B:23:0x0064, B:48:0x0117, B:50:0x0120, B:53:0x0128, B:63:0x017d, B:65:0x018f, B:67:0x01a0, B:69:0x01a6, B:66:0x0197), top: B:94:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0197 A[Catch: Exception -> 0x01a9, TryCatch #1 {Exception -> 0x01a9, blocks: (B:20:0x0059, B:55:0x0138, B:57:0x0148, B:59:0x0159, B:61:0x015f, B:58:0x0150, B:23:0x0064, B:48:0x0117, B:50:0x0120, B:53:0x0128, B:63:0x017d, B:65:0x018f, B:67:0x01a0, B:69:0x01a6, B:66:0x0197), top: B:94:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0136, code lost:
    
        if (r13.h(r1, r9) != r15) goto L98;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, w0g] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [x0g] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v14, types: [rl5] */
    /* JADX WARN: Type inference failed for: r3v16, types: [rl5] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v4, types: [rl5] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2 */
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
    public final java.lang.Object m(java.lang.String r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i59.m(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y0g
    public final Object n(String str, la3 la3Var) {
        w49 w49Var;
        if (la3Var instanceof w49) {
            w49Var = (w49) la3Var;
            int i = w49Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w49Var.x = i - Integer.MIN_VALUE;
            } else {
                w49Var = new w49(this, la3Var);
            }
        } else {
            w49Var = new w49(this, la3Var);
        }
        Object objM0 = w49Var.v;
        int i2 = w49Var.x;
        ja3 ja3Var = null;
        pl5 pl5Var = pl5.a;
        try {
            if (i2 == 0) {
                d26.N(objM0);
                w0g w0gVar = this.b;
                w49Var.x = 1;
                objM0 = leg.M0(w49Var, new sse(str, ja3Var, (byte) 14), w0gVar.a, true, false);
                jc3 jc3Var = jc3.q;
                if (objM0 == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objM0);
            }
            return ((Boolean) objM0).booleanValue() ? nl5.a : pl5Var;
        } catch (Exception e) {
            leg.g0(this.c.a, "Error checking follow status from DB", e);
            return pl5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, la3 la3Var) {
        d59 d59Var;
        if (la3Var instanceof d59) {
            d59Var = (d59) la3Var;
            int i = d59Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                d59Var.x = i - Integer.MIN_VALUE;
            } else {
                d59Var = new d59(this, la3Var);
            }
        } else {
            d59Var = new d59(this, la3Var);
        }
        Object obj = d59Var.v;
        int i2 = d59Var.x;
        ja3 ja3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        ut5 e59Var = new e59(this, str, ja3Var, (byte) 0);
        d59Var.x = 1;
        Serializable serializableQ = q(l2d.t, e59Var, d59Var);
        Serializable serializable = jc3.q;
        return serializableQ == serializable ? serializable : serializableQ;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(String str, la3 la3Var) {
        f59 f59Var;
        if (la3Var instanceof f59) {
            f59Var = (f59) la3Var;
            int i = f59Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                f59Var.x = i - Integer.MIN_VALUE;
            } else {
                f59Var = new f59(this, la3Var);
            }
        } else {
            f59Var = new f59(this, la3Var);
        }
        Object obj = f59Var.v;
        int i2 = f59Var.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return ((dcd) obj).q;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        ut5 e59Var = new e59(this, str, ja3Var, b);
        f59Var.x = 1;
        Serializable serializableQ = q(l2d.q, e59Var, f59Var);
        Serializable serializable = jc3.q;
        return serializableQ == serializable ? serializable : serializableQ;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1 A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7 A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6 A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6 A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2 A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0119 A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x0127 A[Catch: Exception -> 0x0166, CancellationException -> 0x016d, TryCatch #2 {CancellationException -> 0x016d, Exception -> 0x0166, blocks: (B:13:0x002e, B:68:0x015c, B:18:0x0043, B:25:0x0083, B:27:0x008b, B:29:0x00b1, B:31:0x00b7, B:34:0x00bf, B:35:0x00c1, B:37:0x00c6, B:40:0x00ce, B:44:0x00d7, B:47:0x00e0, B:49:0x00e6, B:22:0x0068, B:54:0x00f2, B:55:0x010a, B:56:0x0113, B:58:0x0119, B:63:0x0140, B:61:0x0127, B:64:0x0144, B:21:0x0056), top: B:75:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x015b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x008b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x00f2, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007c -> B:25:0x0083). Please report as a decompilation issue!!! */
    public final Serializable q(l2d l2dVar, ut5 ut5Var, la3 la3Var) {
        g59 g59Var;
        ArrayList arrayList;
        o1d o1dVar;
        int i;
        l2d l2dVar2;
        g59 g59Var2;
        ut5 ut5Var2;
        Object objP;
        l2d l2dVar3;
        ArrayList<fs8> arrayList2;
        o1d o1dVar2;
        pbd pbdVar;
        cs8 cs8Var;
        List listB;
        String strC;
        int i2;
        ArrayList arrayList3;
        w0g w0gVar;
        ArrayList arrayList4;
        String strC2;
        x0g x0gVar;
        if (la3Var instanceof g59) {
            g59Var = (g59) la3Var;
            int i3 = g59Var.D;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                g59Var.D = i3 - Integer.MIN_VALUE;
            } else {
                g59Var = new g59(this, la3Var);
            }
        } else {
            g59Var = new g59(this, la3Var);
        }
        Object obj = g59Var.B;
        int i4 = g59Var.D;
        jc3 jc3Var = jc3.q;
        try {
            if (i4 == 0) {
                d26.N(obj);
                arrayList = new ArrayList();
                o1dVar = new o1d();
                i = 0;
                l2dVar2 = l2dVar;
                g59Var2 = g59Var;
                ut5Var2 = ut5Var;
                Object obj2 = o1dVar.q;
                g59Var2.v = l2dVar2;
                g59Var2.w = ut5Var2;
                g59Var2.x = arrayList;
                g59Var2.y = o1dVar;
                g59Var2.A = i;
                g59Var2.D = 1;
                objP = ut5Var2.p(obj2, g59Var2);
                if (objP != jc3Var) {
                    o1d o1dVar3 = o1dVar;
                    l2dVar3 = l2dVar2;
                    obj = objP;
                    arrayList2 = arrayList;
                    o1dVar2 = o1dVar3;
                    pbdVar = (pbd) obj;
                    if (!pbdVar.a()) {
                        return new acd(new Exception("Failed to sync " + l2dVar3 + ": HTTP " + pbdVar.a));
                    }
                    cs8Var = (cs8) pbdVar.d;
                    if (cs8Var != null) {
                        listB = cs8Var.b();
                    } else {
                        listB = null;
                    }
                    if (listB == null) {
                        listB = mp4.q;
                    }
                    vl2.x0(arrayList2, listB);
                    if (cs8Var != null) {
                        strC = cs8Var.c();
                    } else {
                        strC = null;
                    }
                    if (cs8Var != null) {
                        strC = null;
                    } else {
                        strC = null;
                    }
                    if (strC != null) {
                        strC = null;
                    } else {
                        strC = null;
                    }
                    o1dVar2.q = strC;
                    if (strC != null) {
                    }
                    i2 = i;
                    if (i2 >= 500) {
                        leg.X0(this.c.a, null, l2dVar3 + " sync hit the 500-page guard; results may be short", false);
                    }
                    arrayList3 = new ArrayList();
                    for (fs8 fs8Var : arrayList2) {
                        strC2 = fs8Var.c();
                        if (strC2 == null) {
                            x0gVar = null;
                        } else {
                            String strB = fs8Var.b();
                            String strA = fs8Var.a();
                            gu3 gu3Var = gu3.a;
                            x0gVar = new x0g(l2dVar3, strC2, strC2, strB, strA, false, gu3.B(), 160);
                        }
                        if (x0gVar != null) {
                            arrayList3.add(x0gVar);
                        }
                    }
                    w0gVar = this.b;
                    g59Var2.v = null;
                    g59Var2.w = null;
                    g59Var2.x = null;
                    g59Var2.y = null;
                    g59Var2.z = arrayList3;
                    g59Var2.A = i2;
                    g59Var2.D = 2;
                    if (w0gVar.f(l2dVar3, arrayList3, g59Var2) != jc3Var) {
                        arrayList4 = arrayList3;
                    }
                }
                return jc3Var;
            }
            if (i4 == 1) {
                int i5 = g59Var.A;
                o1d o1dVar4 = g59Var.y;
                ArrayList arrayList5 = g59Var.x;
                ut5 ut5Var3 = g59Var.w;
                l2d l2dVar4 = g59Var.v;
                d26.N(obj);
                g59Var2 = g59Var;
                ut5Var2 = ut5Var3;
                o1dVar2 = o1dVar4;
                i = i5;
                arrayList2 = arrayList5;
                l2dVar3 = l2dVar4;
                pbdVar = (pbd) obj;
                if (!pbdVar.a()) {
                    return new acd(new Exception("Failed to sync " + l2dVar3 + ": HTTP " + pbdVar.a));
                }
                cs8Var = (cs8) pbdVar.d;
                if (cs8Var != null) {
                    listB = cs8Var.b();
                } else {
                    listB = null;
                }
                if (listB == null) {
                    listB = mp4.q;
                }
                vl2.x0(arrayList2, listB);
                if (cs8Var != null) {
                    strC = cs8Var.c();
                } else {
                    strC = null;
                }
                if (cs8Var != null || !cs8Var.a()) {
                    strC = null;
                }
                if (strC != null || strC.equals(o1dVar2.q)) {
                    strC = null;
                }
                o1dVar2.q = strC;
                if (strC != null || (i = i + 1) >= 500) {
                    i2 = i;
                    if (i2 >= 500) {
                        leg.X0(this.c.a, null, l2dVar3 + " sync hit the 500-page guard; results may be short", false);
                    }
                    arrayList3 = new ArrayList();
                    while (r4.hasNext()) {
                        strC2 = fs8Var.c();
                        if (strC2 == null) {
                            x0gVar = null;
                        } else {
                            String strB2 = fs8Var.b();
                            String strA2 = fs8Var.a();
                            gu3 gu3Var2 = gu3.a;
                            x0gVar = new x0g(l2dVar3, strC2, strC2, strB2, strA2, false, gu3.B(), 160);
                        }
                        if (x0gVar != null) {
                            arrayList3.add(x0gVar);
                        }
                    }
                    w0gVar = this.b;
                    g59Var2.v = null;
                    g59Var2.w = null;
                    g59Var2.x = null;
                    g59Var2.y = null;
                    g59Var2.z = arrayList3;
                    g59Var2.A = i2;
                    g59Var2.D = 2;
                    if (w0gVar.f(l2dVar3, arrayList3, g59Var2) != jc3Var) {
                        arrayList4 = arrayList3;
                    }
                } else {
                    l2dVar2 = l2dVar3;
                    o1dVar = o1dVar2;
                    arrayList = arrayList2;
                    Object obj3 = o1dVar.q;
                    g59Var2.v = l2dVar2;
                    g59Var2.w = ut5Var2;
                    g59Var2.x = arrayList;
                    g59Var2.y = o1dVar;
                    g59Var2.A = i;
                    g59Var2.D = 1;
                    objP = ut5Var2.p(obj3, g59Var2);
                    if (objP != jc3Var) {
                        o1d o1dVar5 = o1dVar;
                        l2dVar3 = l2dVar2;
                        obj = objP;
                        arrayList2 = arrayList;
                        o1dVar2 = o1dVar5;
                        pbdVar = (pbd) obj;
                        if (!pbdVar.a()) {
                            return new acd(new Exception("Failed to sync " + l2dVar3 + ": HTTP " + pbdVar.a));
                        }
                        cs8Var = (cs8) pbdVar.d;
                        if (cs8Var != null) {
                            listB = cs8Var.b();
                        } else {
                            listB = null;
                        }
                        if (listB == null) {
                            listB = mp4.q;
                        }
                        vl2.x0(arrayList2, listB);
                        if (cs8Var != null) {
                            strC = cs8Var.c();
                        } else {
                            strC = null;
                        }
                        if (cs8Var != null) {
                            strC = null;
                        } else {
                            strC = null;
                        }
                        if (strC != null) {
                            strC = null;
                        } else {
                            strC = null;
                        }
                        o1dVar2.q = strC;
                        if (strC != null) {
                        }
                        i2 = i;
                        if (i2 >= 500) {
                            leg.X0(this.c.a, null, l2dVar3 + " sync hit the 500-page guard; results may be short", false);
                        }
                        arrayList3 = new ArrayList();
                        while (r4.hasNext()) {
                            strC2 = fs8Var.c();
                            if (strC2 == null) {
                                x0gVar = null;
                            } else {
                                String strB3 = fs8Var.b();
                                String strA3 = fs8Var.a();
                                gu3 gu3Var3 = gu3.a;
                                x0gVar = new x0g(l2dVar3, strC2, strC2, strB3, strA3, false, gu3.B(), 160);
                            }
                            if (x0gVar != null) {
                                arrayList3.add(x0gVar);
                            }
                        }
                        w0gVar = this.b;
                        g59Var2.v = null;
                        g59Var2.w = null;
                        g59Var2.x = null;
                        g59Var2.y = null;
                        g59Var2.z = arrayList3;
                        g59Var2.A = i2;
                        g59Var2.D = 2;
                        if (w0gVar.f(l2dVar3, arrayList3, g59Var2) != jc3Var) {
                            arrayList4 = arrayList3;
                        }
                    }
                }
                return jc3Var;
            }
            if (i4 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList4 = g59Var.z;
            d26.N(obj);
            return new Integer(arrayList4.size());
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new acd(e2);
        }
    }
}
