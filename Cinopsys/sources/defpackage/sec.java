package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class sec extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sec(String str, jhh jhhVar, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 13;
        this.y = str;
        this.z = jhhVar;
        this.A = str2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:39:0x012d  */
    /* JADX WARN: Code duplicated, block: B:45:0x015b  */
    /* JADX WARN: Code duplicated, block: B:51:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:0: B:43:0x0155->B:53:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[LOOP:1: B:37:0x0127->B:57:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:? A[LOOP:2: B:31:0x00f9->B:61:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[LOOP:3: B:25:0x00c2->B:65:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[LOOP:4: B:19:0x008d->B:69:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[LOOP:5: B:13:0x005a->B:73:?, LOOP_END, SYNTHETIC] */
    private final Object A(Object obj) {
        Iterator it;
        Iterator it2;
        qug qugVar;
        Iterator it3;
        qug qugVar2;
        Iterator it4;
        qug qugVar3;
        Iterator it5;
        qug qugVar4;
        Iterator it6;
        qug qugVar5;
        qug qugVar6;
        erb erbVar = (erb) this.y;
        sg5 sg5Var = (sg5) this.A;
        byte b = this.x;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                d26.N(obj);
                it = erbVar.a.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    qugVar = new qug((rmg) entry.getKey(), (List) entry.getValue(), 60);
                    this.A = sg5Var;
                    this.z = it;
                    this.x = (byte) 1;
                    if (sg5Var.m(qugVar, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it2 = erbVar.b.iterator();
                while (it2.hasNext()) {
                    k3b k3bVar = (k3b) it2.next();
                    qugVar2 = new qug((rmg) k3bVar.q, (List) k3bVar.t, 56);
                    this.A = sg5Var;
                    this.z = it2;
                    this.x = (byte) 2;
                    if (sg5Var.m(qugVar2, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it3 = erbVar.c.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it3.next();
                    k3b k3bVar2 = (k3b) entry2.getKey();
                    qugVar3 = new qug((rmg) k3bVar2.q, (List) entry2.getValue(), 60);
                    this.A = sg5Var;
                    this.z = it3;
                    this.x = (byte) 3;
                    if (sg5Var.m(qugVar3, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it4 = erbVar.d.iterator();
                while (it4.hasNext()) {
                    vtg vtgVar = (vtg) it4.next();
                    qugVar4 = new qug(vtgVar.b, bn1.N(vtgVar), 52);
                    this.A = sg5Var;
                    this.z = it4;
                    this.x = (byte) 4;
                    if (sg5Var.m(qugVar4, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it5 = erbVar.e.iterator();
                while (it5.hasNext()) {
                    vtg vtgVar2 = (vtg) it5.next();
                    qugVar5 = new qug(vtgVar2.b, bn1.N(vtgVar2), 44);
                    this.A = sg5Var;
                    this.z = it5;
                    this.x = (byte) 5;
                    if (sg5Var.m(qugVar5, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it6 = erbVar.f.iterator();
                while (it6.hasNext()) {
                    vtg vtgVar3 = (vtg) it6.next();
                    qugVar6 = new qug(vtgVar3.b, bn1.N(vtgVar3), 28);
                    this.A = sg5Var;
                    this.z = it6;
                    this.x = (byte) 6;
                    if (sg5Var.m(qugVar6, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            case 1:
                it = (Iterator) this.z;
                d26.N(obj);
                while (it.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it.next();
                    qugVar = new qug((rmg) entry3.getKey(), (List) entry3.getValue(), 60);
                    this.A = sg5Var;
                    this.z = it;
                    this.x = (byte) 1;
                    if (sg5Var.m(qugVar, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it2 = erbVar.b.iterator();
                while (it2.hasNext()) {
                    k3b k3bVar3 = (k3b) it2.next();
                    qugVar2 = new qug((rmg) k3bVar3.q, (List) k3bVar3.t, 56);
                    this.A = sg5Var;
                    this.z = it2;
                    this.x = (byte) 2;
                    if (sg5Var.m(qugVar2, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it3 = erbVar.c.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it3.next();
                    k3b k3bVar4 = (k3b) entry4.getKey();
                    qugVar3 = new qug((rmg) k3bVar4.q, (List) entry4.getValue(), 60);
                    this.A = sg5Var;
                    this.z = it3;
                    this.x = (byte) 3;
                    if (sg5Var.m(qugVar3, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it4 = erbVar.d.iterator();
                while (it4.hasNext()) {
                    vtg vtgVar4 = (vtg) it4.next();
                    qugVar4 = new qug(vtgVar4.b, bn1.N(vtgVar4), 52);
                    this.A = sg5Var;
                    this.z = it4;
                    this.x = (byte) 4;
                    if (sg5Var.m(qugVar4, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it5 = erbVar.e.iterator();
                while (it5.hasNext()) {
                    vtg vtgVar5 = (vtg) it5.next();
                    qugVar5 = new qug(vtgVar5.b, bn1.N(vtgVar5), 44);
                    this.A = sg5Var;
                    this.z = it5;
                    this.x = (byte) 5;
                    if (sg5Var.m(qugVar5, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it6 = erbVar.f.iterator();
                while (it6.hasNext()) {
                    vtg vtgVar6 = (vtg) it6.next();
                    qugVar6 = new qug(vtgVar6.b, bn1.N(vtgVar6), 28);
                    this.A = sg5Var;
                    this.z = it6;
                    this.x = (byte) 6;
                    if (sg5Var.m(qugVar6, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            case 2:
                it2 = (Iterator) this.z;
                d26.N(obj);
                while (it2.hasNext()) {
                    k3b k3bVar5 = (k3b) it2.next();
                    qugVar2 = new qug((rmg) k3bVar5.q, (List) k3bVar5.t, 56);
                    this.A = sg5Var;
                    this.z = it2;
                    this.x = (byte) 2;
                    if (sg5Var.m(qugVar2, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it3 = erbVar.c.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it3.next();
                    k3b k3bVar6 = (k3b) entry5.getKey();
                    qugVar3 = new qug((rmg) k3bVar6.q, (List) entry5.getValue(), 60);
                    this.A = sg5Var;
                    this.z = it3;
                    this.x = (byte) 3;
                    if (sg5Var.m(qugVar3, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it4 = erbVar.d.iterator();
                while (it4.hasNext()) {
                    vtg vtgVar7 = (vtg) it4.next();
                    qugVar4 = new qug(vtgVar7.b, bn1.N(vtgVar7), 52);
                    this.A = sg5Var;
                    this.z = it4;
                    this.x = (byte) 4;
                    if (sg5Var.m(qugVar4, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it5 = erbVar.e.iterator();
                while (it5.hasNext()) {
                    vtg vtgVar8 = (vtg) it5.next();
                    qugVar5 = new qug(vtgVar8.b, bn1.N(vtgVar8), 44);
                    this.A = sg5Var;
                    this.z = it5;
                    this.x = (byte) 5;
                    if (sg5Var.m(qugVar5, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it6 = erbVar.f.iterator();
                while (it6.hasNext()) {
                    vtg vtgVar9 = (vtg) it6.next();
                    qugVar6 = new qug(vtgVar9.b, bn1.N(vtgVar9), 28);
                    this.A = sg5Var;
                    this.z = it6;
                    this.x = (byte) 6;
                    if (sg5Var.m(qugVar6, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            case 3:
                it3 = (Iterator) this.z;
                d26.N(obj);
                while (it3.hasNext()) {
                    Map.Entry entry6 = (Map.Entry) it3.next();
                    k3b k3bVar7 = (k3b) entry6.getKey();
                    qugVar3 = new qug((rmg) k3bVar7.q, (List) entry6.getValue(), 60);
                    this.A = sg5Var;
                    this.z = it3;
                    this.x = (byte) 3;
                    if (sg5Var.m(qugVar3, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it4 = erbVar.d.iterator();
                while (it4.hasNext()) {
                    vtg vtgVar10 = (vtg) it4.next();
                    qugVar4 = new qug(vtgVar10.b, bn1.N(vtgVar10), 52);
                    this.A = sg5Var;
                    this.z = it4;
                    this.x = (byte) 4;
                    if (sg5Var.m(qugVar4, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it5 = erbVar.e.iterator();
                while (it5.hasNext()) {
                    vtg vtgVar11 = (vtg) it5.next();
                    qugVar5 = new qug(vtgVar11.b, bn1.N(vtgVar11), 44);
                    this.A = sg5Var;
                    this.z = it5;
                    this.x = (byte) 5;
                    if (sg5Var.m(qugVar5, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it6 = erbVar.f.iterator();
                while (it6.hasNext()) {
                    vtg vtgVar12 = (vtg) it6.next();
                    qugVar6 = new qug(vtgVar12.b, bn1.N(vtgVar12), 28);
                    this.A = sg5Var;
                    this.z = it6;
                    this.x = (byte) 6;
                    if (sg5Var.m(qugVar6, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            case 4:
                it4 = (Iterator) this.z;
                d26.N(obj);
                while (it4.hasNext()) {
                    vtg vtgVar13 = (vtg) it4.next();
                    qugVar4 = new qug(vtgVar13.b, bn1.N(vtgVar13), 52);
                    this.A = sg5Var;
                    this.z = it4;
                    this.x = (byte) 4;
                    if (sg5Var.m(qugVar4, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it5 = erbVar.e.iterator();
                while (it5.hasNext()) {
                    vtg vtgVar14 = (vtg) it5.next();
                    qugVar5 = new qug(vtgVar14.b, bn1.N(vtgVar14), 44);
                    this.A = sg5Var;
                    this.z = it5;
                    this.x = (byte) 5;
                    if (sg5Var.m(qugVar5, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it6 = erbVar.f.iterator();
                while (it6.hasNext()) {
                    vtg vtgVar15 = (vtg) it6.next();
                    qugVar6 = new qug(vtgVar15.b, bn1.N(vtgVar15), 28);
                    this.A = sg5Var;
                    this.z = it6;
                    this.x = (byte) 6;
                    if (sg5Var.m(qugVar6, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            case 5:
                it5 = (Iterator) this.z;
                d26.N(obj);
                while (it5.hasNext()) {
                    vtg vtgVar16 = (vtg) it5.next();
                    qugVar5 = new qug(vtgVar16.b, bn1.N(vtgVar16), 44);
                    this.A = sg5Var;
                    this.z = it5;
                    this.x = (byte) 5;
                    if (sg5Var.m(qugVar5, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                it6 = erbVar.f.iterator();
                while (it6.hasNext()) {
                    vtg vtgVar17 = (vtg) it6.next();
                    qugVar6 = new qug(vtgVar17.b, bn1.N(vtgVar17), 28);
                    this.A = sg5Var;
                    this.z = it6;
                    this.x = (byte) 6;
                    if (sg5Var.m(qugVar6, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            case 6:
                it6 = (Iterator) this.z;
                d26.N(obj);
                while (it6.hasNext()) {
                    vtg vtgVar18 = (vtg) it6.next();
                    qugVar6 = new qug(vtgVar18.b, bn1.N(vtgVar18), 28);
                    this.A = sg5Var;
                    this.z = it6;
                    this.x = (byte) 6;
                    if (sg5Var.m(qugVar6, this) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woi.a;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (r8.j(r7) != r6) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = r7.A
            i0h r0 = (defpackage.i0h) r0
            byte r1 = r7.x
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L31
            if (r1 == r5) goto L2d
            if (r1 == r4) goto L29
            if (r1 == r3) goto L25
            if (r1 == r2) goto L1d
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L1d:
            java.lang.Object r7 = r7.z
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            defpackage.d26.N(r8)
            goto L6c
        L25:
            defpackage.d26.N(r8)
            goto L58
        L29:
            defpackage.d26.N(r8)     // Catch: java.lang.Throwable -> L5b
            goto L4c
        L2d:
            defpackage.d26.N(r8)     // Catch: java.lang.Throwable -> L5b
            goto L40
        L31:
            defpackage.d26.N(r8)
            gt5 r8 = r0.J     // Catch: java.lang.Throwable -> L5b
            if (r8 == 0) goto L40
            r7.x = r5     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r8 = r8.j(r7)     // Catch: java.lang.Throwable -> L5b
            if (r8 == r6) goto L6a
        L40:
            java.lang.Object r8 = r7.y     // Catch: java.lang.Throwable -> L5b
            c0h r8 = (defpackage.c0h) r8     // Catch: java.lang.Throwable -> L5b
            r7.x = r4     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r8 = r8.a(r0, r7)     // Catch: java.lang.Throwable -> L5b
            if (r8 == r6) goto L6a
        L4c:
            gt5 r8 = r0.K
            if (r8 == 0) goto L58
            r7.x = r3
            java.lang.Object r7 = r8.j(r7)
            if (r7 == r6) goto L6a
        L58:
            woi r7 = defpackage.woi.a
            return r7
        L5b:
            r8 = move-exception
            gt5 r0 = r0.K
            if (r0 == 0) goto L6d
            r7.z = r8
            r7.x = r2
            java.lang.Object r7 = r0.j(r7)
            if (r7 != r6) goto L6b
        L6a:
            return r6
        L6b:
            r7 = r8
        L6c:
            r8 = r7
        L6d:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sec.B(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (r8 != r3) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r8 == r3) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object C(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.A
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r7.y
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r7.z
            jhh r2 = (defpackage.jhh) r2
            byte r3 = r7.x
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L25
            if (r3 == r5) goto L21
            if (r3 != r4) goto L1b
            defpackage.d26.N(r8)
            goto L56
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r6
        L21:
            defpackage.d26.N(r8)
            goto L3c
        L25:
            defpackage.d26.N(r8)
            java.lang.String r8 = "movie"
            boolean r8 = r1.equals(r8)
            jc3 r3 = defpackage.jc3.q
            if (r8 == 0) goto L43
            mv9 r8 = r2.h
            r7.x = r5
            java.lang.Object r8 = r8.e(r0, r7)
            if (r8 == r3) goto L55
        L3c:
            n0a r8 = (defpackage.n0a) r8
            if (r8 == 0) goto L5c
            java.lang.Integer r6 = r8.c
            goto L5c
        L43:
            java.lang.String r8 = "show"
            boolean r8 = r1.equals(r8)
            if (r8 == 0) goto L5c
            ate r8 = r2.g
            r7.x = r4
            java.lang.Object r8 = r8.k(r0, r7)
            if (r8 != r3) goto L56
        L55:
            return r3
        L56:
            cze r8 = (defpackage.cze) r8
            if (r8 == 0) goto L5c
            java.lang.Integer r6 = r8.c
        L5c:
            woi r7 = defpackage.woi.a
            if (r6 == 0) goto L6c
            int r8 = r6.intValue()
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r8)
            r2.d(r0, r1)
        L6c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sec.C(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a A[Catch: all -> 0x0057, TRY_ENTER, TryCatch #0 {all -> 0x0057, blocks: (B:6:0x0015, B:14:0x002a, B:16:0x0034, B:19:0x0043, B:11:0x0023), top: B:27:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0034 A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:6:0x0015, B:14:0x002a, B:16:0x0034, B:19:0x0043, B:11:0x0023), top: B:27:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004f -> B:14:0x002a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object E(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.y
            msh r0 = (defpackage.msh) r0
            java.lang.Object r1 = r7.A
            hc3 r1 = (defpackage.hc3) r1
            byte r2 = r7.x
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r2 == 0) goto L27
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L19
            defpackage.d26.N(r8)     // Catch: java.lang.Throwable -> L57
            goto L2a
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r5
        L1f:
            java.lang.Object r2 = r7.z
            msh r2 = (defpackage.msh) r2
            defpackage.d26.N(r8)     // Catch: java.lang.Throwable -> L57
            goto L43
        L27:
            defpackage.d26.N(r8)
        L2a:
            yb3 r8 = r1.i()     // Catch: java.lang.Throwable -> L57
            boolean r8 = defpackage.ick.f0(r8)     // Catch: java.lang.Throwable -> L57
            if (r8 == 0) goto L52
            rp1 r8 = r0.h     // Catch: java.lang.Throwable -> L57
            r7.A = r1     // Catch: java.lang.Throwable -> L57
            r7.z = r0     // Catch: java.lang.Throwable -> L57
            r7.x = r4     // Catch: java.lang.Throwable -> L57
            java.lang.Object r8 = r8.t(r7)     // Catch: java.lang.Throwable -> L57
            if (r8 == r6) goto L51
            r2 = r0
        L43:
            ksh r8 = (defpackage.ksh) r8     // Catch: java.lang.Throwable -> L57
            r7.A = r1     // Catch: java.lang.Throwable -> L57
            r7.z = r5     // Catch: java.lang.Throwable -> L57
            r7.x = r3     // Catch: java.lang.Throwable -> L57
            java.lang.Object r8 = r2.f(r8, r7)     // Catch: java.lang.Throwable -> L57
            if (r8 != r6) goto L2a
        L51:
            return r6
        L52:
            r0.i = r5
            woi r7 = defpackage.woi.a
            return r7
        L57:
            r7 = move-exception
            r0.i = r5
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sec.E(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0157, code lost:
    
        if (r1 != r8) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x026a, code lost:
    
        if (r0 == r8) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x026c, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object z(java.lang.Object r130) {
        /*
            Method dump skipped, instruction units count: 1213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sec.z(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((sec) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 11:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((sec) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((sec) v((ja3) obj2, (String) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new sec((lcc) this.z, (yec) this.A, (String) this.y, ja3Var, (byte) 0);
            case 1:
                return new sec((qnc) this.z, (String) this.y, (String) this.A, ja3Var);
            case 2:
                return new sec((snc) this.z, (qnc) this.A, (String) this.y, ja3Var, (byte) 2);
            case 3:
                sec secVar = new sec((byte) 3, ja3Var, this.A, this.y);
                secVar.z = obj;
                return secVar;
            case 4:
                return new sec((byte) 4, ja3Var, this.A, this.y);
            case 5:
                return new sec((hdd) this.y, ja3Var, (byte) 5);
            case 6:
                return new sec((z3e) this.A, ja3Var);
            case 7:
                return new sec((gt5) this.z, (kie) this.A, (String) this.y, ja3Var, (byte) 7);
            case 8:
                sec secVar2 = new sec((bze) this.y, ja3Var, (byte) 8);
                secVar2.A = obj;
                return secVar2;
            case 9:
                return new sec((nxe) this.z, (bze) this.A, (cte) this.y, ja3Var, (byte) 9);
            case 10:
                sec secVar3 = new sec((erb) this.y, ja3Var, (byte) 10);
                secVar3.A = obj;
                return secVar3;
            case 11:
                sec secVar4 = new sec((byte) 11, ja3Var, this.A, this.y);
                secVar4.z = obj;
                return secVar4;
            case 12:
                return new sec((byte) 12, ja3Var, this.A, this.y);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new sec((String) this.y, (jhh) this.z, (String) this.A, ja3Var);
            case 14:
                sec secVar5 = new sec((msh) this.y, ja3Var, (byte) 14);
                secVar5.A = obj;
                return secVar5;
            default:
                sec secVar6 = new sec((byte) 15, ja3Var, this.A, this.y);
                secVar6.z = obj;
                return secVar6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:154:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:157:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:162:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:167:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:169:0x0404  */
    /* JADX WARN: Code duplicated, block: B:176:0x045a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0464  */
    /* JADX WARN: Code duplicated, block: B:222:0x056d  */
    /* JADX WARN: Code duplicated, block: B:224:0x0577  */
    /* JADX WARN: Code duplicated, block: B:227:0x0584  */
    /* JADX WARN: Code duplicated, block: B:230:0x0597  */
    /* JADX WARN: Code duplicated, block: B:234:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:236:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:239:0x0605  */
    /* JADX WARN: Code duplicated, block: B:243:0x065c  */
    /* JADX WARN: Code duplicated, block: B:245:0x0660  */
    /* JADX WARN: Code duplicated, block: B:248:0x0673  */
    /* JADX WARN: Code duplicated, block: B:254:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:256:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:259:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:271:0x0757  */
    /* JADX WARN: Code duplicated, block: B:274:0x0760  */
    /* JADX WARN: Code duplicated, block: B:429:0x03d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x0752 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:442:0x05ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:0x0591 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x0619 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x05ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61, types: [qnc] */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r15v1, types: [qnc] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.Object, z3e] */
    /* JADX WARN: Type inference failed for: r1v40, types: [z3e] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v45, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v31, types: [z3e] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x0450 -> B:174:0x0452). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r71) {
        /*
            Method dump skipped, instruction units count: 2528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sec.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sec(qnc qncVar, String str, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = qncVar;
        this.y = str;
        this.A = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sec(z3e z3eVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 6;
        this.A = z3eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sec(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sec(Object obj, pzi pziVar, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = pziVar;
        this.y = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sec(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.y = obj2;
    }
}
