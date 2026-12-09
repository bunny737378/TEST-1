package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class sci implements y0g {
    public final x9i a;
    public final ew0 b;
    public final w0g c;
    public final h4d d;
    public final ef8 e;
    public final oyc f;
    public final n5g g;
    public final oyc h;

    public sci(wv0 wv0Var, da3 da3Var, x9i x9iVar, ew0 ew0Var, w0g w0gVar, h4d h4dVar) {
        wv0Var.getClass();
        da3Var.getClass();
        x9iVar.getClass();
        ew0Var.getClass();
        w0gVar.getClass();
        h4dVar.getClass();
        this.a = x9iVar;
        this.b = ew0Var;
        this.c = w0gVar;
        this.d = h4dVar;
        this.e = new ef8("SocialRepository");
        this.f = rn3.W(new i62(di5.b(new ba0(wv0Var, (byte) 7), new wi((ja3) null, (Object) this, (byte) 16)), (byte) 3), da3Var, nqe.a, tp4.q);
        n5g n5gVarA = o5g.a(np4.q);
        this.g = n5gVarA;
        this.h = rn3.s(n5gVarA);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.y0g
    public final Object b(int i, int i2, ja3 ja3Var, String str) {
        jci jciVar;
        if (ja3Var instanceof jci) {
            jciVar = (jci) ja3Var;
            int i3 = jciVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jciVar.x = i3 - Integer.MIN_VALUE;
            } else {
                jciVar = new jci(this, (la3) ja3Var);
            }
        } else {
            jciVar = new jci(this, (la3) ja3Var);
        }
        jci jciVar2 = jciVar;
        Object objE = jciVar2.v;
        int i4 = jciVar2.x;
        byte b = 10;
        try {
            if (i4 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                jciVar2.x = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "users/{id}/friends", new k9i(str, i, i2, b), new v9i(bm2Var, (byte) 7), jciVar2);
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
                return new d0g(null, null, "Failed to load friends: " + pbdVar.a, 11);
            }
            Iterable iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(c2i.D(((lyh) it.next()).a()));
            }
            return new d0g(arrayList, ayc.z(pbdVar), null, 12);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new d0g(null, null, message, 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // defpackage.y0g
    public final Object c(int i, int i2, ja3 ja3Var, String str) {
        ici iciVar;
        if (ja3Var instanceof ici) {
            iciVar = (ici) ja3Var;
            int i3 = iciVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iciVar.x = i3 - Integer.MIN_VALUE;
            } else {
                iciVar = new ici(this, (la3) ja3Var);
            }
        } else {
            iciVar = new ici(this, (la3) ja3Var);
        }
        Object objX = iciVar.v;
        int i4 = iciVar.x;
        try {
            if (i4 == 0) {
                d26.N(objX);
                x9i x9iVar = this.a;
                iciVar.x = 1;
                objX = x9i.x(x9iVar, str, i, i2, iciVar);
                jc3 jc3Var = jc3.q;
                if (objX == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objX);
            }
            pbd pbdVar = (pbd) objX;
            if (!pbdVar.a()) {
                return new d0g(null, null, "Failed to load following: " + pbdVar.a, 11);
            }
            Iterable iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(c2i.D(((dyh) it.next()).b()));
            }
            return new d0g(arrayList, ayc.z(pbdVar), null, 12);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new d0g(null, null, message, 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.y0g
    public final Object e(ja3 ja3Var) {
        lci lciVar;
        if (ja3Var instanceof lci) {
            lciVar = (lci) ja3Var;
            int i = lciVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lciVar.x = i - Integer.MIN_VALUE;
            } else {
                lciVar = new lci(this, (la3) ja3Var);
            }
        } else {
            lciVar = new lci(this, (la3) ja3Var);
        }
        lci lciVar2 = lciVar;
        Object objE = lciVar2.v;
        int i2 = lciVar2.x;
        try {
            if (i2 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                lciVar2.x = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "users/requests/following", new w4i((byte) 9), new s9i(bm2Var, (byte) 28), lciVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (!pbdVar.a()) {
                return new acd(new Exception("Failed to get pending requests: " + pbdVar.a));
            }
            Iterable iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(qsh.e((rxh) it.next()));
            }
            return arrayList;
        } catch (Exception e) {
            return new acd(e);
        }
    }

    @Override // defpackage.y0g
    public final oyc f() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x013d, code lost:
    
        if (r2.h(r15, r9) == r14) goto L60;
     */
    @Override // defpackage.y0g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r26, defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sci.g(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y0g
    public final Object h(long j, ja3 ja3Var) {
        dci dciVar;
        uxh uxhVar;
        long j2 = j;
        if (ja3Var instanceof dci) {
            dciVar = (dci) ja3Var;
            int i = dciVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                dciVar.z = i - Integer.MIN_VALUE;
            } else {
                dciVar = new dci(this, (la3) ja3Var);
            }
        } else {
            dciVar = new dci(this, (la3) ja3Var);
        }
        dci dciVar2 = dciVar;
        Object objE = dciVar2.x;
        int i2 = dciVar2.z;
        byte b = 1;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                dciVar2.v = j2;
                dciVar2.z = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.c, "users/requests/{id}", new r0f((int) j2, (byte) 8), new s9i(bm2Var, b), dciVar2);
                if (objE != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                j2 = dciVar2.v;
                d26.N(objE);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                uxhVar = dciVar2.w;
                d26.N(objE);
            }
            ef8 ef8Var = this.e;
            uxhVar.b().getClass();
            ef8Var.getClass();
            return woi.a;
            pbd pbdVar = (pbd) objE;
            if (!pbdVar.a()) {
                return new acd(new Exception("Failed to approve request: " + pbdVar.a));
            }
            uxh uxhVar2 = (uxh) pbdVar.d;
            if (uxhVar2 == null) {
                return new acd(new Exception("Empty response when approving request"));
            }
            l2d l2dVar = l2d.t;
            String strC = uxhVar2.b().c();
            String str = uxhVar2.b().a;
            String strB = uxhVar2.b().b();
            String strA = uxhVar2.b().a();
            if (!uxhVar2.b().e && !uxhVar2.b().f) {
                b = 0;
            }
            x0g x0gVar = new x0g(l2dVar, strC, str, strB, strA, (boolean) b, uxhVar2.a(), 128);
            w0g w0gVar = this.c;
            dciVar2.w = uxhVar2;
            dciVar2.v = j2;
            dciVar2.z = 2;
            if (w0gVar.h(x0gVar, dciVar2) != jc3Var) {
                uxhVar = uxhVar2;
                ef8 ef8Var2 = this.e;
                uxhVar.b().getClass();
                ef8Var2.getClass();
                return woi.a;
            }
            return jc3Var;
        } catch (Exception e) {
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.y0g
    public final Object i(long j, ja3 ja3Var) {
        fci fciVar;
        if (ja3Var instanceof fci) {
            fciVar = (fci) ja3Var;
            int i = fciVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fciVar.x = i - Integer.MIN_VALUE;
            } else {
                fciVar = new fci(this, (la3) ja3Var);
            }
        } else {
            fciVar = new fci(this, (la3) ja3Var);
        }
        fci fciVar2 = fciVar;
        Object objE = fciVar2.v;
        int i2 = fciVar2.x;
        try {
            if (i2 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                fciVar2.x = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.f, "users/requests/{id}", new r0f((int) j, (byte) 7), new s9i(bm2Var, (byte) 2), fciVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            boolean zA = pbdVar.a();
            int i3 = pbdVar.a;
            if (zA || i3 == 204) {
                return woi.a;
            }
            return new acd(new Exception("Failed to deny request: " + i3));
        } catch (Exception e) {
            return new acd(e);
        }
    }

    @Override // defpackage.y0g
    public final oyc j() {
        return this.h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // defpackage.y0g
    public final Object k(int i, int i2, ja3 ja3Var, String str) {
        hci hciVar;
        if (ja3Var instanceof hci) {
            hciVar = (hci) ja3Var;
            int i3 = hciVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hciVar.x = i3 - Integer.MIN_VALUE;
            } else {
                hciVar = new hci(this, (la3) ja3Var);
            }
        } else {
            hciVar = new hci(this, (la3) ja3Var);
        }
        Object objW = hciVar.v;
        int i4 = hciVar.x;
        try {
            if (i4 == 0) {
                d26.N(objW);
                x9i x9iVar = this.a;
                hciVar.x = 1;
                objW = x9i.w(x9iVar, str, i, i2, hciVar);
                jc3 jc3Var = jc3.q;
                if (objW == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objW);
            }
            pbd pbdVar = (pbd) objW;
            if (!pbdVar.a()) {
                return new d0g(null, null, "Failed to load followers: " + pbdVar.a, 11);
            }
            Iterable iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(c2i.D(((ayh) it.next()).b()));
            }
            return new d0g(arrayList, ayc.z(pbdVar), null, 12);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            return new d0g(null, null, message, 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.y0g
    public final Object l(ja3 ja3Var) {
        kci kciVar;
        if (ja3Var instanceof kci) {
            kciVar = (kci) ja3Var;
            int i = kciVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kciVar.x = i - Integer.MIN_VALUE;
            } else {
                kciVar = new kci(this, (la3) ja3Var);
            }
        } else {
            kciVar = new kci(this, (la3) ja3Var);
        }
        kci kciVar2 = kciVar;
        Object objE = kciVar2.v;
        int i2 = kciVar2.x;
        byte b = 10;
        try {
            if (i2 == 0) {
                d26.N(objE);
                x9i x9iVar = this.a;
                kciVar2.x = 1;
                bm2 bm2Var = x9iVar.a;
                objE = bm2Var.e(qo6.b, "users/requests", new w4i((byte) 10), new s9i(bm2Var, b), kciVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (!pbdVar.a()) {
                return new acd(new Exception("Failed to get follow requests: " + pbdVar.a));
            }
            Iterable iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(qsh.e((rxh) it.next()));
            }
            return arrayList;
        } catch (Exception e) {
            return new acd(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0123  */
    /* JADX WARN: Code duplicated, block: B:57:0x012f A[Catch: Exception -> 0x01bc, TryCatch #3 {Exception -> 0x01bc, blocks: (B:62:0x0148, B:63:0x014b, B:65:0x015b, B:67:0x016c, B:69:0x0172, B:66:0x0163, B:55:0x0126, B:57:0x012f, B:60:0x0137, B:71:0x0190, B:73:0x01a2, B:75:0x01b3, B:77:0x01b9, B:74:0x01aa), top: B:108:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0137 A[Catch: Exception -> 0x01bc, TryCatch #3 {Exception -> 0x01bc, blocks: (B:62:0x0148, B:63:0x014b, B:65:0x015b, B:67:0x016c, B:69:0x0172, B:66:0x0163, B:55:0x0126, B:57:0x012f, B:60:0x0137, B:71:0x0190, B:73:0x01a2, B:75:0x01b3, B:77:0x01b9, B:74:0x01aa), top: B:108:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x015b A[Catch: Exception -> 0x01bc, TryCatch #3 {Exception -> 0x01bc, blocks: (B:62:0x0148, B:63:0x014b, B:65:0x015b, B:67:0x016c, B:69:0x0172, B:66:0x0163, B:55:0x0126, B:57:0x012f, B:60:0x0137, B:71:0x0190, B:73:0x01a2, B:75:0x01b3, B:77:0x01b9, B:74:0x01aa), top: B:108:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0163 A[Catch: Exception -> 0x01bc, TryCatch #3 {Exception -> 0x01bc, blocks: (B:62:0x0148, B:63:0x014b, B:65:0x015b, B:67:0x016c, B:69:0x0172, B:66:0x0163, B:55:0x0126, B:57:0x012f, B:60:0x0137, B:71:0x0190, B:73:0x01a2, B:75:0x01b3, B:77:0x01b9, B:74:0x01aa), top: B:108:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2 A[Catch: Exception -> 0x01bc, TryCatch #3 {Exception -> 0x01bc, blocks: (B:62:0x0148, B:63:0x014b, B:65:0x015b, B:67:0x016c, B:69:0x0172, B:66:0x0163, B:55:0x0126, B:57:0x012f, B:60:0x0137, B:71:0x0190, B:73:0x01a2, B:75:0x01b3, B:77:0x01b9, B:74:0x01aa), top: B:108:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01aa A[Catch: Exception -> 0x01bc, TryCatch #3 {Exception -> 0x01bc, blocks: (B:62:0x0148, B:63:0x014b, B:65:0x015b, B:67:0x016c, B:69:0x0172, B:66:0x0163, B:55:0x0126, B:57:0x012f, B:60:0x0137, B:71:0x0190, B:73:0x01a2, B:75:0x01b3, B:77:0x01b9, B:74:0x01aa), top: B:108:0x0126 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:98:0x0201  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, w0g] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [x0g] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [x0g] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13, types: [rl5] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [rl5] */
    /* JADX WARN: Type inference failed for: r3v19, types: [rl5] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v3 */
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
    public final Object m(String str, la3 la3Var) {
        rci rciVar;
        Object value;
        Map mapSingletonMap;
        rl5 rl5Var;
        ?? r1;
        x0g x0gVar;
        ?? r5;
        x0g x0gVar2;
        ?? r12;
        Exception exc;
        ?? r0;
        Object value2;
        Map map;
        Map mapSingletonMap2;
        ?? r3;
        ?? r2;
        Exception e;
        jc3 jc3Var;
        ?? r4;
        ?? r6;
        pbd pbdVar;
        Object value3;
        Map map2;
        Map mapSingletonMap3;
        ?? r7;
        ?? r8;
        Object value4;
        Map map3;
        pl5 pl5Var;
        Map mapSingletonMap4;
        ?? r9;
        Object objE;
        rl5 rl5Var2;
        ?? r10 = str;
        if (la3Var instanceof rci) {
            rciVar = (rci) la3Var;
            int i = rciVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                rciVar.B = i - Integer.MIN_VALUE;
            } else {
                rciVar = new rci(this, la3Var);
            }
        } else {
            rciVar = new rci(this, la3Var);
        }
        rci rciVar2 = rciVar;
        Object obj = rciVar2.z;
        ?? r11 = rciVar2.B;
        ja3 ja3Var = null;
        ?? r13 = 3;
        ef8 ef8Var = this.e;
        ?? r14 = this.c;
        n5g n5gVar = this.g;
        jc3 jc3Var2 = jc3.q;
        if (r11 == 0) {
            d26.N(obj);
            rl5 rl5Var3 = (rl5) ((Map) n5gVar.getValue()).get(r10);
            if (rl5Var3 == null) {
                rl5Var3 = nl5.a;
            }
            do {
                value = n5gVar.getValue();
                Map map4 = (Map) value;
                map4.getClass();
                boolean zIsEmpty = map4.isEmpty();
                ol5 ol5Var = ol5.a;
                if (zIsEmpty) {
                    mapSingletonMap = Collections.singletonMap(r10, ol5Var);
                    mapSingletonMap.getClass();
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map4);
                    linkedHashMap.put(r10, ol5Var);
                    mapSingletonMap = linkedHashMap;
                }
            } while (!n5gVar.i(value, mapSingletonMap));
            rciVar2.v = r10;
            rciVar2.w = rl5Var3;
            rciVar2.B = 1;
            Object objM0 = leg.M0(rciVar2, new ryd((byte) 8, ja3Var, r14, r10), r14.a, true, false);
            if (objM0 != jc3Var2) {
                rl5Var = rl5Var3;
                obj = objM0;
                r1 = r10;
            }
            return jc3Var2;
        }
        if (r11 == 1) {
            rl5 rl5Var4 = rciVar2.w;
            String str2 = rciVar2.v;
            d26.N(obj);
            rl5Var = rl5Var4;
            r1 = str2;
        } else if (r11 != 2) {
            try {
                if (r11 == 3) {
                    x0g x0gVar3 = rciVar2.x;
                    rl5 rl5Var5 = rciVar2.w;
                    String str3 = rciVar2.v;
                    d26.N(obj);
                    jc3Var = jc3Var2;
                    r10 = x0gVar3;
                    r11 = rl5Var5;
                    r13 = str3;
                    try {
                        pbdVar = (pbd) obj;
                        if (!pbdVar.a()) {
                            r6 = r11;
                            r4 = r13;
                            if (pbdVar.a != 204) {
                                if (r10 != 0) {
                                    rciVar2.v = r13;
                                    rciVar2.w = r11;
                                    rciVar2.x = r10;
                                    rciVar2.y = pbdVar;
                                    rciVar2.B = 4;
                                    r8 = r11;
                                    r7 = r13;
                                    if (r14.h(r10, rciVar2) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                                do {
                                    value3 = n5gVar.getValue();
                                    map2 = (Map) value3;
                                    map2.getClass();
                                    if (map2.isEmpty()) {
                                        mapSingletonMap3 = Collections.singletonMap(r4, r6);
                                        mapSingletonMap3.getClass();
                                    } else {
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map2);
                                        linkedHashMap2.put(r4, r6);
                                        mapSingletonMap3 = linkedHashMap2;
                                    }
                                } while (!n5gVar.i(value3, mapSingletonMap3));
                                return new acd(new Exception("Failed to unfollow user: " + pbdVar.a));
                            }
                        }
                        do {
                            value4 = n5gVar.getValue();
                            map3 = (Map) value4;
                            pl5Var = pl5.a;
                            map3.getClass();
                            if (map3.isEmpty()) {
                                mapSingletonMap4 = Collections.singletonMap(r13, pl5Var);
                                mapSingletonMap4.getClass();
                            } else {
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap(map3);
                                linkedHashMap3.put(r13, pl5Var);
                                mapSingletonMap4 = linkedHashMap3;
                            }
                        } while (!n5gVar.i(value4, mapSingletonMap4));
                        return woi.a;
                    } catch (Exception e2) {
                        e = e2;
                    }
                } else {
                    if (r11 != 4) {
                        if (r11 != 5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e = (Exception) rciVar2.y;
                        rl5 rl5Var6 = rciVar2.w;
                        String str4 = rciVar2.v;
                        d26.N(obj);
                        r2 = rl5Var6;
                        r3 = str4;
                        ef8Var.getClass();
                        ?? r15 = r3;
                        exc = e;
                        r0 = r15;
                        r12 = r2;
                        do {
                            value2 = n5gVar.getValue();
                            map = (Map) value2;
                            map.getClass();
                            if (map.isEmpty()) {
                                mapSingletonMap2 = Collections.singletonMap(r0, r12);
                                mapSingletonMap2.getClass();
                            } else {
                                LinkedHashMap linkedHashMap4 = new LinkedHashMap(map);
                                linkedHashMap4.put(r0, r12);
                                mapSingletonMap2 = linkedHashMap4;
                            }
                        } while (!n5gVar.i(value2, mapSingletonMap2));
                        return d26.q(exc);
                    }
                    pbdVar = (pbd) rciVar2.y;
                    x0g x0gVar4 = rciVar2.x;
                    rl5 rl5Var7 = rciVar2.w;
                    String str5 = rciVar2.v;
                    d26.N(obj);
                    r8 = rl5Var7;
                    r7 = str5;
                }
                ef8Var.getClass();
                r6 = r8;
                r4 = r7;
                do {
                    value3 = n5gVar.getValue();
                    map2 = (Map) value3;
                    map2.getClass();
                    if (map2.isEmpty()) {
                        mapSingletonMap3 = Collections.singletonMap(r4, r6);
                        mapSingletonMap3.getClass();
                    } else {
                        LinkedHashMap linkedHashMap5 = new LinkedHashMap(map2);
                        linkedHashMap5.put(r4, r6);
                        mapSingletonMap3 = linkedHashMap5;
                    }
                } while (!n5gVar.i(value3, mapSingletonMap3));
                return new acd(new Exception("Failed to unfollow user: " + pbdVar.a));
            } catch (Exception e3) {
                e = e3;
                jc3Var = jc3Var2;
            }
        } else {
            x0gVar2 = rciVar2.x;
            rl5 rl5Var8 = rciVar2.w;
            String str6 = rciVar2.v;
            d26.N(obj);
            rl5Var2 = rl5Var8;
            r5 = str6;
            ef8Var.getClass();
            x0gVar = x0gVar2;
            r9 = r5;
            r11 = rl5Var2;
            try {
                x9i x9iVar = this.a;
                rciVar2.v = r9;
                rciVar2.w = r11;
                rciVar2.x = x0gVar;
                rciVar2.B = 3;
                bm2 bm2Var = x9iVar.a;
                try {
                    jc3Var = jc3Var2;
                    try {
                        objE = bm2Var.e(qo6.f, "users/{id}/follow", new i9i(r9, (byte) 10), new w9i(bm2Var, (byte) 7), rciVar2);
                        if (objE == jc3Var) {
                            return jc3Var;
                        }
                        r13 = r9;
                        r10 = x0gVar;
                        obj = objE;
                        r11 = r11;
                        pbdVar = (pbd) obj;
                        if (!pbdVar.a()) {
                            r6 = r11;
                            r4 = r13;
                            if (pbdVar.a != 204) {
                                if (r10 != 0) {
                                    rciVar2.v = r13;
                                    rciVar2.w = r11;
                                    rciVar2.x = r10;
                                    rciVar2.y = pbdVar;
                                    rciVar2.B = 4;
                                    r8 = r11;
                                    r7 = r13;
                                    if (r14.h(r10, rciVar2) == jc3Var) {
                                        return jc3Var;
                                    }
                                    ef8Var.getClass();
                                    r6 = r8;
                                    r4 = r7;
                                }
                                do {
                                    value3 = n5gVar.getValue();
                                    map2 = (Map) value3;
                                    map2.getClass();
                                    if (map2.isEmpty()) {
                                        mapSingletonMap3 = Collections.singletonMap(r4, r6);
                                        mapSingletonMap3.getClass();
                                    } else {
                                        LinkedHashMap linkedHashMap6 = new LinkedHashMap(map2);
                                        linkedHashMap6.put(r4, r6);
                                        mapSingletonMap3 = linkedHashMap6;
                                    }
                                } while (!n5gVar.i(value3, mapSingletonMap3));
                                return new acd(new Exception("Failed to unfollow user: " + pbdVar.a));
                            }
                        }
                        do {
                            value4 = n5gVar.getValue();
                            map3 = (Map) value4;
                            pl5Var = pl5.a;
                            map3.getClass();
                            if (map3.isEmpty()) {
                                mapSingletonMap4 = Collections.singletonMap(r13, pl5Var);
                                mapSingletonMap4.getClass();
                            } else {
                                LinkedHashMap linkedHashMap7 = new LinkedHashMap(map3);
                                linkedHashMap7.put(r13, pl5Var);
                                mapSingletonMap4 = linkedHashMap7;
                            }
                        } while (!n5gVar.i(value4, mapSingletonMap4));
                        return woi.a;
                    } catch (Exception e4) {
                        e = e4;
                        r13 = r9;
                        r10 = x0gVar;
                    }
                } catch (Exception e5) {
                    e = e5;
                    jc3Var = jc3Var2;
                }
            } catch (Exception e6) {
                e = e6;
                jc3Var = jc3Var2;
            }
        }
        x0gVar = (x0g) obj;
        r9 = r1;
        r11 = rl5Var;
        if (x0gVar == null) {
            x9i x9iVar2 = this.a;
            rciVar2.v = r9;
            rciVar2.w = r11;
            rciVar2.x = x0gVar;
            rciVar2.B = 3;
            bm2 bm2Var2 = x9iVar2.a;
            jc3Var = jc3Var2;
            objE = bm2Var2.e(qo6.f, "users/{id}/follow", new i9i(r9, (byte) 10), new w9i(bm2Var2, (byte) 7), rciVar2);
            if (objE == jc3Var) {
                return jc3Var;
            }
            r13 = r9;
            r10 = x0gVar;
            obj = objE;
            r11 = r11;
            pbdVar = (pbd) obj;
            if (!pbdVar.a()) {
                r6 = r11;
                r4 = r13;
                if (pbdVar.a != 204) {
                    if (r10 != 0) {
                        rciVar2.v = r13;
                        rciVar2.w = r11;
                        rciVar2.x = r10;
                        rciVar2.y = pbdVar;
                        rciVar2.B = 4;
                        r8 = r11;
                        r7 = r13;
                        if (r14.h(r10, rciVar2) == jc3Var) {
                            return jc3Var;
                        }
                        ef8Var.getClass();
                        r6 = r8;
                        r4 = r7;
                    }
                    do {
                        value3 = n5gVar.getValue();
                        map2 = (Map) value3;
                        map2.getClass();
                        if (map2.isEmpty()) {
                            mapSingletonMap3 = Collections.singletonMap(r4, r6);
                            mapSingletonMap3.getClass();
                        } else {
                            LinkedHashMap linkedHashMap8 = new LinkedHashMap(map2);
                            linkedHashMap8.put(r4, r6);
                            mapSingletonMap3 = linkedHashMap8;
                        }
                    } while (!n5gVar.i(value3, mapSingletonMap3));
                    return new acd(new Exception("Failed to unfollow user: " + pbdVar.a));
                }
            }
            do {
                value4 = n5gVar.getValue();
                map3 = (Map) value4;
                pl5Var = pl5.a;
                map3.getClass();
                if (map3.isEmpty()) {
                    mapSingletonMap4 = Collections.singletonMap(r13, pl5Var);
                    mapSingletonMap4.getClass();
                } else {
                    LinkedHashMap linkedHashMap9 = new LinkedHashMap(map3);
                    linkedHashMap9.put(r13, pl5Var);
                    mapSingletonMap4 = linkedHashMap9;
                }
            } while (!n5gVar.i(value4, mapSingletonMap4));
            return woi.a;
        }
        rciVar2.v = r1;
        rciVar2.w = rl5Var;
        rciVar2.x = x0gVar;
        rciVar2.B = 2;
        if (r14.c(l2d.q, r1, rciVar2) != jc3Var2) {
            r5 = r1;
            x0gVar2 = x0gVar;
            rl5Var2 = rl5Var;
            ef8Var.getClass();
            x0gVar = x0gVar2;
            r9 = r5;
            r11 = rl5Var2;
            x9i x9iVar3 = this.a;
            rciVar2.v = r9;
            rciVar2.w = r11;
            rciVar2.x = x0gVar;
            rciVar2.B = 3;
            bm2 bm2Var3 = x9iVar3.a;
            jc3Var = jc3Var2;
            objE = bm2Var3.e(qo6.f, "users/{id}/follow", new i9i(r9, (byte) 10), new w9i(bm2Var3, (byte) 7), rciVar2);
            if (objE == jc3Var) {
                return jc3Var;
            }
            r13 = r9;
            r10 = x0gVar;
            obj = objE;
            r11 = r11;
            pbdVar = (pbd) obj;
            if (!pbdVar.a()) {
                r6 = r11;
                r4 = r13;
                if (pbdVar.a != 204) {
                    if (r10 != 0) {
                        rciVar2.v = r13;
                        rciVar2.w = r11;
                        rciVar2.x = r10;
                        rciVar2.y = pbdVar;
                        rciVar2.B = 4;
                        r8 = r11;
                        r7 = r13;
                        if (r14.h(r10, rciVar2) == jc3Var) {
                            return jc3Var;
                        }
                        ef8Var.getClass();
                        r6 = r8;
                        r4 = r7;
                    }
                    do {
                        value3 = n5gVar.getValue();
                        map2 = (Map) value3;
                        map2.getClass();
                        if (map2.isEmpty()) {
                            mapSingletonMap3 = Collections.singletonMap(r4, r6);
                            mapSingletonMap3.getClass();
                        } else {
                            LinkedHashMap linkedHashMap10 = new LinkedHashMap(map2);
                            linkedHashMap10.put(r4, r6);
                            mapSingletonMap3 = linkedHashMap10;
                        }
                    } while (!n5gVar.i(value3, mapSingletonMap3));
                    return new acd(new Exception("Failed to unfollow user: " + pbdVar.a));
                }
            }
            do {
                value4 = n5gVar.getValue();
                map3 = (Map) value4;
                pl5Var = pl5.a;
                map3.getClass();
                if (map3.isEmpty()) {
                    mapSingletonMap4 = Collections.singletonMap(r13, pl5Var);
                    mapSingletonMap4.getClass();
                } else {
                    LinkedHashMap linkedHashMap11 = new LinkedHashMap(map3);
                    linkedHashMap11.put(r13, pl5Var);
                    mapSingletonMap4 = linkedHashMap11;
                }
            } while (!n5gVar.i(value4, mapSingletonMap4));
            return woi.a;
        }
        return jc3Var2;
        if (r10 != 0) {
            rciVar2.v = r13;
            rciVar2.w = r11;
            rciVar2.x = null;
            rciVar2.y = e;
            rciVar2.B = 5;
            if (r14.h(r10, rciVar2) == jc3Var) {
                return jc3Var;
            }
            r2 = r11;
            r3 = r13;
            ef8Var.getClass();
            ?? r16 = r3;
            exc = e;
            r0 = r16;
            r12 = r2;
        } else {
            r12 = r11;
            exc = e;
            r0 = r13;
        }
        do {
            value2 = n5gVar.getValue();
            map = (Map) value2;
            map.getClass();
            if (map.isEmpty()) {
                mapSingletonMap2 = Collections.singletonMap(r0, r12);
                mapSingletonMap2.getClass();
            } else {
                LinkedHashMap linkedHashMap12 = new LinkedHashMap(map);
                linkedHashMap12.put(r0, r12);
                mapSingletonMap2 = linkedHashMap12;
            }
        } while (!n5gVar.i(value2, mapSingletonMap2));
        return d26.q(exc);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.y0g
    public final Object n(String str, la3 la3Var) {
        eci eciVar;
        Object value;
        Map mapSingletonMap;
        if (la3Var instanceof eci) {
            eciVar = (eci) la3Var;
            int i = eciVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                eciVar.y = i - Integer.MIN_VALUE;
            } else {
                eciVar = new eci(this, la3Var);
            }
        } else {
            eciVar = new eci(this, la3Var);
        }
        Object objM0 = eciVar.w;
        int i2 = eciVar.y;
        ja3 ja3Var = null;
        pl5 pl5Var = pl5.a;
        try {
            if (i2 == 0) {
                d26.N(objM0);
                if (!this.b.b(wv0.u)) {
                    return pl5Var;
                }
                w0g w0gVar = this.c;
                eciVar.v = str;
                eciVar.y = 1;
                objM0 = leg.M0(eciVar, new sse(str, ja3Var, (byte) 14), w0gVar.a, true, false);
                jc3 jc3Var = jc3.q;
                if (objM0 == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = eciVar.v;
                d26.N(objM0);
            }
            Object obj = ((Boolean) objM0).booleanValue() ? nl5.a : pl5Var;
            n5g n5gVar = this.g;
            do {
                value = n5gVar.getValue();
                Map map = (Map) value;
                map.getClass();
                if (map.isEmpty()) {
                    mapSingletonMap = Collections.singletonMap(str, obj);
                    mapSingletonMap.getClass();
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.put(str, obj);
                    mapSingletonMap = linkedHashMap;
                }
            } while (!n5gVar.i(value, mapSingletonMap));
            return obj;
        } catch (Exception e) {
            leg.g0(this.e.a, "Error checking follow status from DB", e);
            return pl5Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object o(ja3 ja3Var) {
        oci ociVar;
        int iF;
        l2d l2dVar;
        ArrayList arrayList;
        if (ja3Var instanceof oci) {
            ociVar = (oci) ja3Var;
            int i = ociVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ociVar.z = i - Integer.MIN_VALUE;
            } else {
                ociVar = new oci(this, ja3Var);
            }
        } else {
            ociVar = new oci(this, ja3Var);
        }
        Object objA = ociVar.x;
        int i2 = ociVar.z;
        byte b = 0;
        ja3 ja3Var2 = null;
        ef8 ef8Var = this.e;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objA);
                ef8Var.getClass();
                iF = this.d.f();
                pci pciVar = new pci(this, ja3Var2, b);
                ociVar.v = iF;
                ociVar.z = 1;
                objA = ayc.A(iF, pciVar, ociVar);
                if (objA != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                iF = ociVar.v;
                d26.N(objA);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList = ociVar.w;
                d26.N(objA);
            }
            arrayList.size();
            ef8Var.getClass();
            return new m60(new Integer(arrayList.size()));
            z1b z1bVar = (z1b) objA;
            if (!(z1bVar instanceof y1b)) {
                if (!(z1bVar instanceof x1b)) {
                    throw new wv2();
                }
                co6 co6VarC = ((x1b) z1bVar).c("Failed to fetch followers list");
                leg.g0(ef8Var.a, "Followers list sync failed", co6VarC);
                String message = co6VarC.getMessage();
                if (message == null) {
                    message = "Failed to sync followers";
                }
                return new l60(message, co6VarC);
            }
            List listA = ((y1b) z1bVar).a();
            ArrayList arrayList2 = new ArrayList(rl2.t0(listA, 10));
            ArrayList arrayList3 = (ArrayList) listA;
            int size = arrayList3.size();
            int i3 = 0;
            while (true) {
                l2dVar = l2d.t;
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList3.get(i3);
                i3++;
                ayh ayhVar = (ayh) obj;
                arrayList2.add(new x0g(l2dVar, ayhVar.b().c(), ayhVar.b().a, ayhVar.b().b(), ayhVar.b().a(), ayhVar.b().e || ayhVar.b().f, ayhVar.a(), 128));
            }
            w0g w0gVar = this.c;
            ociVar.w = arrayList2;
            ociVar.v = iF;
            ociVar.z = 2;
            if (w0gVar.f(l2dVar, arrayList2, ociVar) != jc3Var) {
                arrayList = arrayList2;
                arrayList.size();
                ef8Var.getClass();
                return new m60(new Integer(arrayList.size()));
            }
            return jc3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(ef8Var.a, "Followers list sync failed", e2);
            String message2 = e2.getMessage();
            return new l60(message2 != null ? message2 : "Followers list sync failed", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object p(ja3 ja3Var) {
        qci qciVar;
        int iF;
        l2d l2dVar;
        ArrayList arrayList;
        if (ja3Var instanceof qci) {
            qciVar = (qci) ja3Var;
            int i = qciVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                qciVar.z = i - Integer.MIN_VALUE;
            } else {
                qciVar = new qci(this, ja3Var);
            }
        } else {
            qciVar = new qci(this, ja3Var);
        }
        Object objA = qciVar.x;
        int i2 = qciVar.z;
        ja3 ja3Var2 = null;
        byte b = 1;
        ef8 ef8Var = this.e;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objA);
                ef8Var.getClass();
                iF = this.d.f();
                pci pciVar = new pci(this, ja3Var2, b);
                qciVar.v = iF;
                qciVar.z = 1;
                objA = ayc.A(iF, pciVar, qciVar);
                if (objA != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                iF = qciVar.v;
                d26.N(objA);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList = qciVar.w;
                d26.N(objA);
            }
            arrayList.size();
            ef8Var.getClass();
            return new m60(new Integer(arrayList.size()));
            z1b z1bVar = (z1b) objA;
            if (!(z1bVar instanceof y1b)) {
                if (!(z1bVar instanceof x1b)) {
                    throw new wv2();
                }
                co6 co6VarC = ((x1b) z1bVar).c("Failed to fetch following list");
                leg.g0(ef8Var.a, "Following list sync failed", co6VarC);
                String message = co6VarC.getMessage();
                if (message == null) {
                    message = "Failed to sync following";
                }
                return new l60(message, co6VarC);
            }
            List listA = ((y1b) z1bVar).a();
            ArrayList arrayList2 = new ArrayList(rl2.t0(listA, 10));
            ArrayList arrayList3 = (ArrayList) listA;
            int size = arrayList3.size();
            int i3 = 0;
            while (true) {
                l2dVar = l2d.q;
                if (i3 >= size) {
                    break;
                }
                Object obj = arrayList3.get(i3);
                i3++;
                dyh dyhVar = (dyh) obj;
                arrayList2.add(new x0g(l2dVar, dyhVar.b().c(), dyhVar.b().a, dyhVar.b().b(), dyhVar.b().a(), dyhVar.b().e || dyhVar.b().f, dyhVar.a(), 128));
            }
            w0g w0gVar = this.c;
            qciVar.w = arrayList2;
            qciVar.v = iF;
            qciVar.z = 2;
            if (w0gVar.f(l2dVar, arrayList2, qciVar) != jc3Var) {
                arrayList = arrayList2;
                arrayList.size();
                ef8Var.getClass();
                return new m60(new Integer(arrayList.size()));
            }
            return jc3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(ef8Var.a, "Following list sync failed", e2);
            String message2 = e2.getMessage();
            return new l60(message2 != null ? message2 : "Following list sync failed", e2);
        }
    }
}
