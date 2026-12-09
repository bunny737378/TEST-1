package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class e42 implements sg5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public e42(hc3 hc3Var, e4a e4aVar, e4a e4aVar2, yj2 yj2Var) {
        this.t = hc3Var;
        this.u = e4aVar;
        this.v = e4aVar2;
        this.w = yj2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        if (r4.m(r2, r5) == r10) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r4.m(r2, r5) == r10) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ab, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(int[] r18, defpackage.ja3 r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.lang.Object r3 = r0.t
            java.lang.String[] r3 = (java.lang.String[]) r3
            java.lang.Object r4 = r0.w
            sg5 r4 = (defpackage.sg5) r4
            boolean r5 = r2 instanceof defpackage.rii
            if (r5 == 0) goto L21
            r5 = r2
            rii r5 = (defpackage.rii) r5
            int r6 = r5.z
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L21
            int r6 = r6 - r7
            r5.z = r6
            goto L26
        L21:
            rii r5 = new rii
            r5.<init>(r0, r2)
        L26:
            java.lang.Object r2 = r5.x
            int r6 = r5.z
            r7 = 0
            r8 = 2
            r9 = 1
            if (r6 == 0) goto L46
            if (r6 == r9) goto L39
            if (r6 == r8) goto L39
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r7
        L39:
            int[] r0 = r5.w
            e42 r1 = r5.v
            defpackage.d26.N(r2)
            r16 = r1
            r1 = r0
            r0 = r16
            goto Lac
        L46:
            defpackage.d26.N(r2)
            java.lang.Object r2 = r0.u
            o1d r2 = (defpackage.o1d) r2
            java.lang.Object r6 = r2.q
            jc3 r10 = defpackage.jc3.q
            if (r6 != 0) goto L64
            java.util.Set r2 = defpackage.ze0.f1(r3)
            r5.v = r0
            r5.w = r1
            r5.z = r9
            java.lang.Object r2 = r4.m(r2, r5)
            if (r2 != r10) goto Lac
            goto Lab
        L64:
            java.lang.Object r6 = r0.v
            int[] r6 = (int[]) r6
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r11 = r3.length
            r12 = 0
            r13 = r12
        L70:
            if (r12 >= r11) goto L95
            r14 = r3[r12]
            int r15 = r13 + 1
            r19 = r7
            java.lang.Object r7 = r2.q
            if (r7 == 0) goto L8f
            int[] r7 = (int[]) r7
            r13 = r6[r13]
            r7 = r7[r13]
            r13 = r1[r13]
            if (r7 == r13) goto L89
            r9.add(r14)
        L89:
            int r12 = r12 + 1
            r7 = r19
            r13 = r15
            goto L70
        L8f:
            java.lang.String r0 = "Required value was null."
            defpackage.ds.r(r0)
            return r19
        L95:
            boolean r2 = r9.isEmpty()
            if (r2 != 0) goto Lac
            java.util.Set r2 = defpackage.ql2.D1(r9)
            r5.v = r0
            r5.w = r1
            r5.z = r8
            java.lang.Object r2 = r4.m(r2, r5)
            if (r2 != r10) goto Lac
        Lab:
            return r10
        Lac:
            java.lang.Object r0 = r0.u
            o1d r0 = (defpackage.o1d) r0
            r0.q = r1
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e42.a(int[], ja3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f3  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        d42 d42Var;
        pog pogVar;
        Object obj2 = obj;
        byte b = this.q;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.w;
        Object obj5 = this.u;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                o1d o1dVar = (o1d) obj5;
                if (ja3Var instanceof d42) {
                    d42Var = (d42) ja3Var;
                    int i = d42Var.y;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        d42Var.y = i - Integer.MIN_VALUE;
                    } else {
                        d42Var = new d42(this, ja3Var);
                    }
                } else {
                    d42Var = new d42(this, ja3Var);
                }
                Object obj7 = d42Var.w;
                int i2 = d42Var.y;
                if (i2 == 0) {
                    d26.N(obj7);
                    u97 u97Var = (u97) o1dVar.q;
                    if (u97Var != null) {
                        u97Var.l(new x92());
                        d42Var.v = obj2;
                        d42Var.y = 1;
                        if (u97Var.v(d42Var) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = d42Var.v;
                    d26.N(obj7);
                }
                o1dVar.q = i53.A((hc3) obj6, null, lc3.v, new c42((f42) obj3, (sg5) obj4, obj2, null), 1);
                return woiVar;
            case 1:
                float f = sj6.a;
                ml7 ml7Var = (ml7) ((et5) ((e4a) obj5).getValue()).b();
                if (ml7Var != null) {
                    i53.A((hc3) obj6, null, null, new kd(obj3, (Object) ml7Var, obj4, (ja3) null, (byte) 21), 3);
                }
                return woiVar;
            case 2:
                wv0 wv0Var = (wv0) obj6;
                zsg zsgVar = (zsg) obj5;
                if (ja3Var instanceof pog) {
                    pogVar = (pog) ja3Var;
                    int i3 = pogVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        pogVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        pogVar = new pog(this, ja3Var);
                    }
                } else {
                    pogVar = new pog(this, ja3Var);
                }
                Object obj8 = pogVar.v;
                int i4 = pogVar.w;
                if (i4 == 0) {
                    d26.N(obj8);
                    sg5 sg5Var = (sg5) obj4;
                    t3a t3aVar = (t3a) obj2;
                    qpb qpbVar = zsg.p;
                    zsgVar.getClass();
                    Set set = (Set) t3aVar.c(zsg.S(wv0Var));
                    Set set2 = tp4.q;
                    if (set == null) {
                        set = set2;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (Object obj9 : set) {
                        if (!((Boolean) ((b0) obj3).j(obj9)).booleanValue()) {
                            linkedHashSet.add(obj9);
                        }
                    }
                    Set set3 = (Set) tb2.j(t3aVar, bjb.p("seed_rejected_stamped_", wv0Var.name()));
                    if (set3 != null) {
                        set2 = set3;
                    }
                    k3b k3bVar = new k3b(linkedHashSet, set2);
                    pogVar.w = 1;
                    if (sg5Var.m(k3bVar, pogVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i4 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj8);
                }
                return woiVar;
            default:
                return a((int[]) obj2, ja3Var);
        }
    }

    public e42(sg5 sg5Var, zsg zsgVar, wv0 wv0Var, b0 b0Var) {
        this.w = sg5Var;
        this.u = zsgVar;
        this.t = wv0Var;
        this.v = b0Var;
    }

    public e42(o1d o1dVar, hc3 hc3Var, f42 f42Var, sg5 sg5Var) {
        this.u = o1dVar;
        this.t = hc3Var;
        this.v = f42Var;
        this.w = sg5Var;
    }

    public e42(o1d o1dVar, sg5 sg5Var, String[] strArr, int[] iArr) {
        this.u = o1dVar;
        this.w = sg5Var;
        this.t = strArr;
        this.v = iArr;
    }
}
