package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bm1 extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public byte x;
    public int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm1(l0a l0aVar, int i, nv9 nv9Var, Double d, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.z = l0aVar;
        this.y = i;
        this.A = nv9Var;
        this.B = d;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0182  */
    /* JADX WARN: Code duplicated, block: B:33:0x019f A[Catch: Exception -> 0x02f1, LOOP:1: B:31:0x0199->B:33:0x019f, LOOP_END, TryCatch #0 {Exception -> 0x02f1, blocks: (B:8:0x001f, B:29:0x0185, B:30:0x0187, B:31:0x0199, B:33:0x019f, B:34:0x01b0, B:35:0x01b9, B:37:0x01bf, B:39:0x01d3, B:40:0x01d7, B:42:0x01e9, B:44:0x01ef, B:48:0x01ff, B:13:0x0030, B:25:0x016f, B:16:0x003a, B:23:0x0157, B:21:0x0142), top: B:56:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x01bf A[Catch: Exception -> 0x02f1, TryCatch #0 {Exception -> 0x02f1, blocks: (B:8:0x001f, B:29:0x0185, B:30:0x0187, B:31:0x0199, B:33:0x019f, B:34:0x01b0, B:35:0x01b9, B:37:0x01bf, B:39:0x01d3, B:40:0x01d7, B:42:0x01e9, B:44:0x01ef, B:48:0x01ff, B:13:0x0030, B:25:0x016f, B:16:0x003a, B:23:0x0157, B:21:0x0142), top: B:56:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b9 A[SYNTHETIC] */
    private final Object A(Object obj) {
        Object value;
        Object value2;
        int i;
        Object objV;
        int i2;
        Object objS;
        List list;
        Object objC;
        int i3;
        List list2;
        List list3;
        Object value3;
        nxe nxeVar;
        LinkedHashSet linkedHashSet;
        Iterator<E> it;
        ArrayList arrayList;
        v2 v2VarK0;
        boolean z;
        bze bzeVar = (bze) this.A;
        n5g n5gVar = bzeVar.W;
        byte b = this.x;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, true, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -262145, -1, -1, 67108863)));
                i = ((nxe) this.B).t + 1;
                yj yjVar = bzeVar.t.b;
                this.y = i;
                this.x = (byte) 1;
                objV = bf3.v(yjVar, this);
                if (objV != jc3Var) {
                }
                return jc3Var;
            }
            if (b == 1) {
                i = this.y;
                d26.N(obj);
                objV = obj;
            } else {
                if (b == 2) {
                    int i4 = this.y;
                    d26.N(obj);
                    i2 = i4;
                    objS = obj;
                    list = (List) objS;
                    bq2 bq2Var = bzeVar.u;
                    this.z = list;
                    this.y = i2;
                    this.x = (byte) 3;
                    objC = bq2Var.c(this, "TRAKT", null, list);
                    if (objC != jc3Var) {
                        i3 = i2;
                        list2 = list;
                    }
                    return jc3Var;
                }
                if (b != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i5 = this.y;
                list2 = (List) this.z;
                d26.N(obj);
                objC = obj;
                i3 = i5;
            }
            list3 = (List) objC;
            do {
                value3 = n5gVar.getValue();
                nxeVar = (nxe) value3;
                v2 v2Var = nxeVar.q;
                linkedHashSet = new LinkedHashSet();
                it = v2Var.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(new Long(((yth) it.next()).a));
                }
                arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    if (!linkedHashSet.contains(new Long(((yth) obj2).a))) {
                        arrayList.add(obj2);
                    }
                }
                v2VarK0 = ayc.k0(ql2.f1(nxeVar.q, arrayList));
                if (list2.size() >= 30 || (arrayList.isEmpty() && list3.size() >= list2.size())) {
                    z = false;
                } else {
                    z = true;
                }
            } while (!n5gVar.i(value3, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, v2VarK0, false, false, i3, z, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1900545, -1, -1, 67108863)));
            return woi.a;
            String str = (String) objV;
            obi obiVar = bzeVar.f;
            String str2 = bzeVar.F;
            this.y = i;
            this.x = (byte) 2;
            rji rjiVar = obi.i;
            i2 = i;
            objS = obiVar.s(i2, this, str2, "likes", str);
            if (objS != jc3Var) {
                list = (List) objS;
                bq2 bq2Var2 = bzeVar.u;
                this.z = list;
                this.y = i2;
                this.x = (byte) 3;
                objC = bq2Var2.c(this, "TRAKT", null, list);
                if (objC != jc3Var) {
                    i3 = i2;
                    list2 = list;
                    list3 = (List) objC;
                    do {
                        value3 = n5gVar.getValue();
                        nxeVar = (nxe) value3;
                        v2 v2Var2 = nxeVar.q;
                        linkedHashSet = new LinkedHashSet();
                        it = v2Var2.iterator();
                        while (it.hasNext()) {
                            linkedHashSet.add(new Long(((yth) it.next()).a));
                        }
                        arrayList = new ArrayList();
                        while (r5.hasNext()) {
                            if (!linkedHashSet.contains(new Long(((yth) obj2).a))) {
                                arrayList.add(obj2);
                            }
                        }
                        v2VarK0 = ayc.k0(ql2.f1(nxeVar.q, arrayList));
                        if (list2.size() >= 30) {
                            z = false;
                        } else {
                            z = false;
                        }
                    } while (!n5gVar.i(value3, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, v2VarK0, false, false, i3, z, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1900545, -1, -1, 67108863)));
                    return woi.a;
                }
            }
            return jc3Var;
        } catch (Exception unused) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -262145, -1, -1, 67108863)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        if (defpackage.bf3.p(1600, r9) == r4) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object z(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.x
            r1 = 2
            woi r2 = defpackage.woi.a
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r0 == 0) goto L20
            if (r0 == r3) goto L1a
            if (r0 != r1) goto L13
            defpackage.d26.N(r10)
            goto L84
        L13:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            r9 = 0
            return r9
        L1a:
            int r0 = r9.y
            defpackage.d26.N(r10)
            goto L77
        L20:
            defpackage.d26.N(r10)
            java.lang.Object r10 = r9.z
            gce r10 = (defpackage.gce) r10
            if (r10 == 0) goto L64
            java.util.List r0 = defpackage.ege.j
            java.util.Iterator r0 = r0.iterator()
            r5 = 0
            r6 = r5
        L31:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L60
            java.lang.Object r7 = r0.next()
            fce r7 = (defpackage.fce) r7
            java.util.List r7 = r7.c
            if (r7 == 0) goto L47
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L5d
        L47:
            java.util.Iterator r7 = r7.iterator()
        L4b:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L5d
            java.lang.Object r8 = r7.next()
            ece r8 = (defpackage.ece) r8
            gce r8 = r8.a
            if (r8 != r10) goto L4b
            r0 = r6
            goto L62
        L5d:
            int r6 = r6 + 1
            goto L31
        L60:
            r10 = -1
            r0 = r10
        L62:
            if (r0 >= 0) goto L65
        L64:
            return r2
        L65:
            java.lang.Object r10 = r9.A
            do7 r10 = (defpackage.do7) r10
            int r6 = r0 + 1
            r9.y = r0
            r9.x = r3
            pq6 r3 = defpackage.do7.w
            java.lang.Object r10 = r10.f(r6, r5, r9)
            if (r10 == r4) goto L83
        L77:
            r9.y = r0
            r9.x = r1
            r0 = 1600(0x640, double:7.905E-321)
            java.lang.Object r10 = defpackage.bf3.p(r0, r9)
            if (r10 != r4) goto L84
        L83:
            return r4
        L84:
            java.lang.Object r9 = r9.B
            et5 r9 = (defpackage.et5) r9
            r9.b()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm1.z(java.lang.Object):java.lang.Object");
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
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
        }
        return ((bm1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        switch (b) {
            case 0:
                return new bm1((gt5) this.z, (sm1) this.A, this.y, (c4b) obj2, ja3Var, (byte) 0);
            case 1:
                return new bm1((v12) this.A, (wh9) obj2, this.y, ja3Var);
            case 2:
                return new bm1((pzi) this.A, obj2, ja3Var, (byte) 2);
            case 3:
                return new bm1((l0a) this.z, this.y, (nv9) this.A, (Double) obj2, ja3Var);
            case 4:
                return new bm1((s4c) this.z, (ArrayList) this.A, this.y, (ArrayList) obj2, ja3Var, (byte) 4);
            case 5:
                return new bm1((qnc) this.z, (String) this.A, this.y, (String) obj2, ja3Var, (byte) 5);
            case 6:
                return new bm1((gpc) this.z, (hpc) this.A, this.y, (Double) obj2, ja3Var, (byte) 6);
            case 7:
                return new bm1((gce) this.z, (do7) this.A, (et5) obj2, ja3Var);
            case 8:
                return new bm1((pzi) this.A, obj2, ja3Var, (byte) 8);
            default:
                return new bm1((f7i) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x0495  */
    /* JADX WARN: Code duplicated, block: B:199:0x04b2 A[Catch: Exception -> 0x05bc, LOOP:1: B:197:0x04ac->B:199:0x04b2, LOOP_END, TryCatch #1 {Exception -> 0x05bc, blocks: (B:175:0x0374, B:195:0x0498, B:196:0x049a, B:197:0x04ac, B:199:0x04b2, B:200:0x04c3, B:201:0x04cc, B:203:0x04d2, B:205:0x04e6, B:206:0x04ea, B:208:0x04fc, B:210:0x0502, B:214:0x0511, B:179:0x0385, B:191:0x047f, B:182:0x038f, B:189:0x0465, B:187:0x0451), top: B:288:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:203:0x04d2 A[Catch: Exception -> 0x05bc, TryCatch #1 {Exception -> 0x05bc, blocks: (B:175:0x0374, B:195:0x0498, B:196:0x049a, B:197:0x04ac, B:199:0x04b2, B:200:0x04c3, B:201:0x04cc, B:203:0x04d2, B:205:0x04e6, B:206:0x04ea, B:208:0x04fc, B:210:0x0502, B:214:0x0511, B:179:0x0385, B:191:0x047f, B:182:0x038f, B:189:0x0465, B:187:0x0451), top: B:288:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x050f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0713  */
    /* JADX WARN: Code duplicated, block: B:301:0x04e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x04cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0108  */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x023f, code lost:
    
        if (r0.b(r9) == r14) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0351, code lost:
    
        if (r11.b(r9) == r14) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x072f, code lost:
    
        if (r0 != r14) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x073e, code lost:
    
        if (r0 == r14) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x07ca, code lost:
    
        if (defpackage.bf3.p(1000, r9) == r14) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8, types: [int] */
    /* JADX WARN: Type inference failed for: r12v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v6, types: [mp4] */
    /* JADX WARN: Type inference failed for: r2v32 */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r102) {
        /*
            Method dump skipped, instruction units count: 2036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm1(v12 v12Var, wh9 wh9Var, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.A = v12Var;
        this.B = wh9Var;
        this.y = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm1(gce gceVar, do7 do7Var, et5 et5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 7;
        this.z = gceVar;
        this.A = do7Var;
        this.B = et5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm1(f7i f7iVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 9;
        this.B = f7iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm1(pzi pziVar, Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = pziVar;
        this.B = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bm1(Object obj, Object obj2, int i, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.y = i;
        this.B = obj3;
    }
}
