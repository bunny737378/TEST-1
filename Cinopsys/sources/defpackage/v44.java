package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class v44 extends ojg implements ut5 {
    public ArrayList A;
    public int B;
    public byte C;
    public final /* synthetic */ w44 D;
    public final /* synthetic */ y9h E;
    public final /* synthetic */ int F;
    public String w;
    public String x;
    public ArrayList y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v44(w44 w44Var, y9h y9hVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.D = w44Var;
        this.E = y9hVar;
        this.F = i;
    }

    public static final ArrayList A(List... listArr) {
        int[] iArr = new int[7];
        for (List<k3b> list : listArr) {
            for (k3b k3bVar : list) {
                int iIntValue = ((Number) k3bVar.q).intValue();
                int iIntValue2 = ((Number) k3bVar.t).intValue();
                if (iIntValue >= 0 && iIntValue < 7) {
                    int i = (iIntValue + 6) % 7;
                    iArr[i] = iArr[i] + iIntValue2;
                }
            }
        }
        u47 u47Var = new u47(0, 6, 1);
        ArrayList arrayList = new ArrayList(rl2.t0(u47Var, 10));
        Iterator it = u47Var.iterator();
        while (true) {
            t47 t47Var = (t47) it;
            if (!t47Var.u) {
                return arrayList;
            }
            int iNextInt = t47Var.nextInt();
            arrayList.add(new tu3(iNextInt, iArr[iNextInt]));
        }
    }

    public static final ArrayList z(List... listArr) {
        int[] iArr = new int[24];
        for (List<k3b> list : listArr) {
            for (k3b k3bVar : list) {
                int iIntValue = ((Number) k3bVar.q).intValue();
                int iIntValue2 = ((Number) k3bVar.t).intValue();
                if (iIntValue >= 0 && iIntValue < 24) {
                    iArr[iIntValue] = iArr[iIntValue] + iIntValue2;
                }
            }
        }
        u47 u47Var = new u47(0, 23, 1);
        ArrayList arrayList = new ArrayList(rl2.t0(u47Var, 10));
        Iterator it = u47Var.iterator();
        while (true) {
            t47 t47Var = (t47) it;
            if (!t47Var.u) {
                return arrayList;
            }
            int iNextInt = t47Var.nextInt();
            arrayList.add(new hl6(iNextInt, iArr[iNextInt]));
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((v44) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new v44(this.D, this.E, this.F, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00eb A[LOOP:7: B:19:0x00e5->B:21:0x00eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0123 A[PHI: r1 r4 r5 r6 r14
      0x0123: PHI (r1v18 java.lang.Object) = (r1v15 java.lang.Object), (r1v25 java.lang.Object) binds: [B:23:0x0121, B:12:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r4v4 java.lang.String) = (r4v2 java.lang.String), (r4v6 java.lang.String) binds: [B:23:0x0121, B:12:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r5v4 java.lang.String) = (r5v2 java.lang.String), (r5v6 java.lang.String) binds: [B:23:0x0121, B:12:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r6v3 int) = (r6v1 int), (r6v5 int) binds: [B:23:0x0121, B:12:0x0081] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r14v1 java.util.ArrayList) = (r14v0 java.util.ArrayList), (r14v2 java.util.ArrayList) binds: [B:23:0x0121, B:12:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0138 A[LOOP:6: B:25:0x0132->B:27:0x0138, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0174 A[PHI: r1 r4 r5 r6 r7 r14 r15
      0x0174: PHI (r1v26 java.lang.Object) = (r1v23 java.lang.Object), (r1v33 java.lang.Object) binds: [B:29:0x0172, B:11:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r4v7 java.lang.String) = (r4v4 java.lang.String), (r4v9 java.lang.String) binds: [B:29:0x0172, B:11:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r5v7 java.lang.String) = (r5v4 java.lang.String), (r5v8 java.lang.String) binds: [B:29:0x0172, B:11:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r6v6 int) = (r6v3 int), (r6v8 int) binds: [B:29:0x0172, B:11:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r7v3 ??) = (r7v1 ??), (r7v0 ??) binds: [B:29:0x0172, B:11:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r14v3 java.util.ArrayList) = (r14v1 java.util.ArrayList), (r14v4 java.util.ArrayList) binds: [B:29:0x0172, B:11:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x0174: PHI (r15v2 java.util.ArrayList) = (r15v1 java.util.ArrayList), (r15v3 java.util.ArrayList) binds: [B:29:0x0172, B:11:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0189 A[LOOP:5: B:31:0x0183->B:33:0x0189, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x01e0 A[LOOP:4: B:38:0x01da->B:40:0x01e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x022d A[LOOP:3: B:44:0x0227->B:46:0x022d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0266 A[PHI: r1 r2 r4 r5 r6
      0x0266: PHI (r1v44 java.lang.Object) = (r1v41 java.lang.Object), (r1v51 java.lang.Object) binds: [B:48:0x0264, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0266: PHI (r2v9 java.util.ArrayList) = (r2v8 java.util.ArrayList), (r2v11 java.util.ArrayList) binds: [B:48:0x0264, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0266: PHI (r4v19 java.lang.String) = (r4v17 java.lang.String), (r4v21 java.lang.String) binds: [B:48:0x0264, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0266: PHI (r5v13 java.lang.String) = (r5v11 java.lang.String), (r5v15 java.lang.String) binds: [B:48:0x0264, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0266: PHI (r6v12 int) = (r6v10 int), (r6v13 int) binds: [B:48:0x0264, B:8:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x027d A[LOOP:2: B:50:0x0277->B:52:0x027d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x02b7 A[PHI: r1 r2 r4 r5 r6 r9
      0x02b7: PHI (r1v52 java.lang.Object) = (r1v49 java.lang.Object), (r1v59 java.lang.Object) binds: [B:54:0x02b5, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x02b7: PHI (r2v12 java.util.ArrayList) = (r2v9 java.util.ArrayList), (r2v13 java.util.ArrayList) binds: [B:54:0x02b5, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x02b7: PHI (r4v22 java.lang.String) = (r4v19 java.lang.String), (r4v24 java.lang.String) binds: [B:54:0x02b5, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x02b7: PHI (r5v16 java.lang.String) = (r5v13 java.lang.String), (r5v17 java.lang.String) binds: [B:54:0x02b5, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x02b7: PHI (r6v14 int) = (r6v12 int), (r6v16 int) binds: [B:54:0x02b5, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]
      0x02b7: PHI (r9v4 java.util.ArrayList) = (r9v3 java.util.ArrayList), (r9v5 java.util.ArrayList) binds: [B:54:0x02b5, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x02ce A[LOOP:1: B:56:0x02c8->B:58:0x02ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x030d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0326 A[LOOP:0: B:64:0x0320->B:66:0x0326, LOOP_END] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [ja3, java.lang.String] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String str;
        String str2;
        int i;
        Object objM0;
        Object objM1;
        ArrayList arrayList;
        Object objM2;
        ArrayList arrayList2;
        Object objM3;
        ArrayList arrayList3;
        Object objM4;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        Object objM5;
        ArrayList arrayList8;
        Object objM6;
        ArrayList arrayList9;
        Object objM7;
        ArrayList arrayList10;
        byte b = this.C;
        ?? r7 = 0;
        w44 w44Var = this.D;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                d26.N(obj);
                w44Var.getClass();
                k3b k3bVarL = w44.l(this.E);
                str = (String) k3bVarL.q;
                str2 = (String) k3bVarL.t;
                i = this.F;
                if (str != null) {
                    w1j w1jVar = w44Var.h;
                    this.w = str;
                    this.x = str2;
                    this.B = i;
                    this.C = (byte) 1;
                    objM1 = leg.M0(this, new p1j(str, str2, i, null, (byte) 10), w1jVar.a, true, false);
                    if (objM1 != jc3Var) {
                        Iterable<l9h> iterable = (Iterable) objM1;
                        arrayList = new ArrayList(rl2.t0(iterable, 10));
                        for (l9h l9hVar : iterable) {
                            arrayList.add(new k3b(new Integer(l9hVar.a), new Integer(l9hVar.b)));
                        }
                        w1j w1jVar2 = w44Var.h;
                        this.w = str;
                        this.x = str2;
                        this.y = arrayList;
                        this.B = i;
                        this.C = (byte) 2;
                        objM2 = leg.M0(this, new p1j(str, str2, i, null, (byte) 9), w1jVar2.a, true, false);
                        if (objM2 != jc3Var) {
                            Iterable<l9h> iterable2 = (Iterable) objM2;
                            arrayList2 = new ArrayList(rl2.t0(iterable2, 10));
                            for (l9h l9hVar2 : iterable2) {
                                arrayList2.add(new k3b(new Integer(l9hVar2.a), new Integer(l9hVar2.b)));
                            }
                            w1j w1jVar3 = w44Var.h;
                            this.w = str;
                            this.x = str2;
                            this.y = arrayList;
                            this.z = arrayList2;
                            this.B = i;
                            this.C = (byte) 3;
                            r7 = 0;
                            objM3 = leg.M0(this, new xu9(str, str2, i, null, (byte) 28), w1jVar3.a, true, false);
                            if (objM3 != jc3Var) {
                                Iterable<l9h> iterable3 = (Iterable) objM3;
                                arrayList3 = new ArrayList(rl2.t0(iterable3, 10));
                                for (l9h l9hVar3 : iterable3) {
                                    arrayList3.add(new k3b(new Integer(l9hVar3.a), new Integer(l9hVar3.b)));
                                }
                                w1j w1jVar4 = w44Var.h;
                                this.w = r7;
                                this.x = r7;
                                this.y = arrayList;
                                this.z = arrayList2;
                                this.A = arrayList3;
                                this.B = i;
                                this.C = (byte) 4;
                                objM4 = leg.M0(this, new xu9(str, str2, i, r7, (byte) 27), w1jVar4.a, true, false);
                                if (objM4 != jc3Var) {
                                    arrayList4 = arrayList3;
                                    arrayList5 = arrayList2;
                                    Iterable<l9h> iterable4 = (Iterable) objM4;
                                    arrayList6 = new ArrayList(rl2.t0(iterable4, 10));
                                    for (l9h l9hVar4 : iterable4) {
                                        arrayList6.add(new k3b(new Integer(l9hVar4.a), new Integer(l9hVar4.b)));
                                    }
                                    return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
                                }
                            }
                        }
                    }
                } else {
                    mv9 mv9Var = w44Var.b;
                    this.w = str;
                    this.x = str2;
                    this.B = i;
                    this.C = (byte) 5;
                    objM0 = leg.M0(this, new xu9(str, str2, i, null, (byte) 5), mv9Var.a, true, false);
                    if (objM0 != jc3Var) {
                        Iterable<l9h> iterable5 = (Iterable) objM0;
                        arrayList7 = new ArrayList(rl2.t0(iterable5, 10));
                        for (l9h l9hVar5 : iterable5) {
                            arrayList7.add(new k3b(new Integer(l9hVar5.a), new Integer(l9hVar5.b)));
                        }
                        wu4 wu4Var = w44Var.c;
                        this.w = str;
                        this.x = str2;
                        this.y = arrayList7;
                        this.B = i;
                        this.C = (byte) 6;
                        objM5 = leg.M0(this, new b7(str, str2, i, (ja3) null, (byte) 13), wu4Var.a, true, false);
                        if (objM5 != jc3Var) {
                            Iterable<l9h> iterable6 = (Iterable) objM5;
                            arrayList8 = new ArrayList(rl2.t0(iterable6, 10));
                            for (l9h l9hVar6 : iterable6) {
                                arrayList8.add(new k3b(new Integer(l9hVar6.a), new Integer(l9hVar6.b)));
                            }
                            mv9 mv9Var2 = w44Var.b;
                            this.w = str;
                            this.x = str2;
                            this.y = arrayList7;
                            this.z = arrayList8;
                            this.B = i;
                            this.C = (byte) 7;
                            objM6 = leg.M0(this, new xu9(str, str2, i, null, (byte) 1), mv9Var2.a, true, false);
                            if (objM6 != jc3Var) {
                                Iterable<l9h> iterable7 = (Iterable) objM6;
                                arrayList9 = new ArrayList(rl2.t0(iterable7, 10));
                                for (l9h l9hVar7 : iterable7) {
                                    arrayList9.add(new k3b(new Integer(l9hVar7.a), new Integer(l9hVar7.b)));
                                }
                                wu4 wu4Var2 = w44Var.c;
                                this.w = null;
                                this.x = null;
                                this.y = arrayList7;
                                this.z = arrayList8;
                                this.A = arrayList9;
                                this.B = i;
                                this.C = (byte) 8;
                                objM7 = leg.M0(this, new b7(str, str2, i, (ja3) null, (byte) 10), wu4Var2.a, true, false);
                                if (objM7 != jc3Var) {
                                    arrayList5 = arrayList8;
                                    arrayList4 = arrayList9;
                                    Iterable<l9h> iterable8 = (Iterable) objM7;
                                    arrayList10 = new ArrayList(rl2.t0(iterable8, 10));
                                    for (l9h l9hVar8 : iterable8) {
                                        arrayList10.add(new k3b(new Integer(l9hVar8.a), new Integer(l9hVar8.b)));
                                    }
                                    arrayList = arrayList7;
                                    arrayList6 = arrayList10;
                                    return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                int i2 = this.B;
                String str3 = this.x;
                str = this.w;
                d26.N(obj);
                i = i2;
                str2 = str3;
                objM1 = obj;
                Iterable<l9h> iterable9 = (Iterable) objM1;
                arrayList = new ArrayList(rl2.t0(iterable9, 10));
                while (r1.hasNext()) {
                    arrayList.add(new k3b(new Integer(l9hVar.a), new Integer(l9hVar.b)));
                }
                w1j w1jVar5 = w44Var.h;
                this.w = str;
                this.x = str2;
                this.y = arrayList;
                this.B = i;
                this.C = (byte) 2;
                objM2 = leg.M0(this, new p1j(str, str2, i, null, (byte) 9), w1jVar5.a, true, false);
                if (objM2 != jc3Var) {
                    Iterable<l9h> iterable10 = (Iterable) objM2;
                    arrayList2 = new ArrayList(rl2.t0(iterable10, 10));
                    while (r1.hasNext()) {
                        arrayList2.add(new k3b(new Integer(l9hVar2.a), new Integer(l9hVar2.b)));
                    }
                    w1j w1jVar6 = w44Var.h;
                    this.w = str;
                    this.x = str2;
                    this.y = arrayList;
                    this.z = arrayList2;
                    this.B = i;
                    this.C = (byte) 3;
                    r7 = 0;
                    objM3 = leg.M0(this, new xu9(str, str2, i, null, (byte) 28), w1jVar6.a, true, false);
                    if (objM3 != jc3Var) {
                        Iterable<l9h> iterable11 = (Iterable) objM3;
                        arrayList3 = new ArrayList(rl2.t0(iterable11, 10));
                        while (r1.hasNext()) {
                            arrayList3.add(new k3b(new Integer(l9hVar3.a), new Integer(l9hVar3.b)));
                        }
                        w1j w1jVar7 = w44Var.h;
                        this.w = r7;
                        this.x = r7;
                        this.y = arrayList;
                        this.z = arrayList2;
                        this.A = arrayList3;
                        this.B = i;
                        this.C = (byte) 4;
                        objM4 = leg.M0(this, new xu9(str, str2, i, r7, (byte) 27), w1jVar7.a, true, false);
                        if (objM4 != jc3Var) {
                            arrayList4 = arrayList3;
                            arrayList5 = arrayList2;
                            Iterable<l9h> iterable12 = (Iterable) objM4;
                            arrayList6 = new ArrayList(rl2.t0(iterable12, 10));
                            while (r0.hasNext()) {
                                arrayList6.add(new k3b(new Integer(l9hVar4.a), new Integer(l9hVar4.b)));
                            }
                            return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
                        }
                    }
                }
                return jc3Var;
            case 2:
                int i3 = this.B;
                ArrayList arrayList11 = this.y;
                String str4 = this.x;
                String str5 = this.w;
                d26.N(obj);
                str2 = str4;
                str = str5;
                i = i3;
                arrayList = arrayList11;
                objM2 = obj;
                Iterable<l9h> iterable13 = (Iterable) objM2;
                arrayList2 = new ArrayList(rl2.t0(iterable13, 10));
                while (r1.hasNext()) {
                    arrayList2.add(new k3b(new Integer(l9hVar2.a), new Integer(l9hVar2.b)));
                }
                w1j w1jVar8 = w44Var.h;
                this.w = str;
                this.x = str2;
                this.y = arrayList;
                this.z = arrayList2;
                this.B = i;
                this.C = (byte) 3;
                r7 = 0;
                objM3 = leg.M0(this, new xu9(str, str2, i, null, (byte) 28), w1jVar8.a, true, false);
                if (objM3 != jc3Var) {
                    Iterable<l9h> iterable14 = (Iterable) objM3;
                    arrayList3 = new ArrayList(rl2.t0(iterable14, 10));
                    while (r1.hasNext()) {
                        arrayList3.add(new k3b(new Integer(l9hVar3.a), new Integer(l9hVar3.b)));
                    }
                    w1j w1jVar9 = w44Var.h;
                    this.w = r7;
                    this.x = r7;
                    this.y = arrayList;
                    this.z = arrayList2;
                    this.A = arrayList3;
                    this.B = i;
                    this.C = (byte) 4;
                    objM4 = leg.M0(this, new xu9(str, str2, i, r7, (byte) 27), w1jVar9.a, true, false);
                    if (objM4 != jc3Var) {
                        arrayList4 = arrayList3;
                        arrayList5 = arrayList2;
                        Iterable<l9h> iterable15 = (Iterable) objM4;
                        arrayList6 = new ArrayList(rl2.t0(iterable15, 10));
                        while (r0.hasNext()) {
                            arrayList6.add(new k3b(new Integer(l9hVar4.a), new Integer(l9hVar4.b)));
                        }
                        return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
                    }
                }
                return jc3Var;
            case 3:
                int i4 = this.B;
                ArrayList arrayList12 = this.z;
                ArrayList arrayList13 = this.y;
                str2 = this.x;
                String str6 = this.w;
                d26.N(obj);
                arrayList2 = arrayList12;
                arrayList = arrayList13;
                str = str6;
                i = i4;
                objM3 = obj;
                Iterable<l9h> iterable16 = (Iterable) objM3;
                arrayList3 = new ArrayList(rl2.t0(iterable16, 10));
                while (r1.hasNext()) {
                    arrayList3.add(new k3b(new Integer(l9hVar3.a), new Integer(l9hVar3.b)));
                }
                w1j w1jVar10 = w44Var.h;
                this.w = r7;
                this.x = r7;
                this.y = arrayList;
                this.z = arrayList2;
                this.A = arrayList3;
                this.B = i;
                this.C = (byte) 4;
                objM4 = leg.M0(this, new xu9(str, str2, i, r7, (byte) 27), w1jVar10.a, true, false);
                if (objM4 != jc3Var) {
                    arrayList4 = arrayList3;
                    arrayList5 = arrayList2;
                    Iterable<l9h> iterable17 = (Iterable) objM4;
                    arrayList6 = new ArrayList(rl2.t0(iterable17, 10));
                    while (r0.hasNext()) {
                        arrayList6.add(new k3b(new Integer(l9hVar4.a), new Integer(l9hVar4.b)));
                    }
                    return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
                }
                return jc3Var;
            case 4:
                arrayList4 = this.A;
                arrayList5 = this.z;
                ArrayList arrayList14 = this.y;
                d26.N(obj);
                arrayList = arrayList14;
                objM4 = obj;
                Iterable<l9h> iterable18 = (Iterable) objM4;
                arrayList6 = new ArrayList(rl2.t0(iterable18, 10));
                while (r0.hasNext()) {
                    arrayList6.add(new k3b(new Integer(l9hVar4.a), new Integer(l9hVar4.b)));
                }
                return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
            case 5:
                int i5 = this.B;
                String str7 = this.x;
                str = this.w;
                d26.N(obj);
                i = i5;
                str2 = str7;
                objM0 = obj;
                Iterable<l9h> iterable19 = (Iterable) objM0;
                arrayList7 = new ArrayList(rl2.t0(iterable19, 10));
                while (r1.hasNext()) {
                    arrayList7.add(new k3b(new Integer(l9hVar5.a), new Integer(l9hVar5.b)));
                }
                wu4 wu4Var3 = w44Var.c;
                this.w = str;
                this.x = str2;
                this.y = arrayList7;
                this.B = i;
                this.C = (byte) 6;
                objM5 = leg.M0(this, new b7(str, str2, i, (ja3) null, (byte) 13), wu4Var3.a, true, false);
                if (objM5 != jc3Var) {
                    Iterable<l9h> iterable20 = (Iterable) objM5;
                    arrayList8 = new ArrayList(rl2.t0(iterable20, 10));
                    while (r1.hasNext()) {
                        arrayList8.add(new k3b(new Integer(l9hVar6.a), new Integer(l9hVar6.b)));
                    }
                    mv9 mv9Var3 = w44Var.b;
                    this.w = str;
                    this.x = str2;
                    this.y = arrayList7;
                    this.z = arrayList8;
                    this.B = i;
                    this.C = (byte) 7;
                    objM6 = leg.M0(this, new xu9(str, str2, i, null, (byte) 1), mv9Var3.a, true, false);
                    if (objM6 != jc3Var) {
                        Iterable<l9h> iterable21 = (Iterable) objM6;
                        arrayList9 = new ArrayList(rl2.t0(iterable21, 10));
                        while (r1.hasNext()) {
                            arrayList9.add(new k3b(new Integer(l9hVar7.a), new Integer(l9hVar7.b)));
                        }
                        wu4 wu4Var4 = w44Var.c;
                        this.w = null;
                        this.x = null;
                        this.y = arrayList7;
                        this.z = arrayList8;
                        this.A = arrayList9;
                        this.B = i;
                        this.C = (byte) 8;
                        objM7 = leg.M0(this, new b7(str, str2, i, (ja3) null, (byte) 10), wu4Var4.a, true, false);
                        if (objM7 != jc3Var) {
                            arrayList5 = arrayList8;
                            arrayList4 = arrayList9;
                            Iterable<l9h> iterable22 = (Iterable) objM7;
                            arrayList10 = new ArrayList(rl2.t0(iterable22, 10));
                            while (r0.hasNext()) {
                                arrayList10.add(new k3b(new Integer(l9hVar8.a), new Integer(l9hVar8.b)));
                            }
                            arrayList = arrayList7;
                            arrayList6 = arrayList10;
                            return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
                        }
                    }
                }
                return jc3Var;
            case 6:
                int i6 = this.B;
                ArrayList arrayList15 = this.y;
                String str8 = this.x;
                String str9 = this.w;
                d26.N(obj);
                str2 = str8;
                str = str9;
                i = i6;
                arrayList7 = arrayList15;
                objM5 = obj;
                Iterable<l9h> iterable23 = (Iterable) objM5;
                arrayList8 = new ArrayList(rl2.t0(iterable23, 10));
                while (r1.hasNext()) {
                    arrayList8.add(new k3b(new Integer(l9hVar6.a), new Integer(l9hVar6.b)));
                }
                mv9 mv9Var4 = w44Var.b;
                this.w = str;
                this.x = str2;
                this.y = arrayList7;
                this.z = arrayList8;
                this.B = i;
                this.C = (byte) 7;
                objM6 = leg.M0(this, new xu9(str, str2, i, null, (byte) 1), mv9Var4.a, true, false);
                if (objM6 != jc3Var) {
                    Iterable<l9h> iterable24 = (Iterable) objM6;
                    arrayList9 = new ArrayList(rl2.t0(iterable24, 10));
                    while (r1.hasNext()) {
                        arrayList9.add(new k3b(new Integer(l9hVar7.a), new Integer(l9hVar7.b)));
                    }
                    wu4 wu4Var5 = w44Var.c;
                    this.w = null;
                    this.x = null;
                    this.y = arrayList7;
                    this.z = arrayList8;
                    this.A = arrayList9;
                    this.B = i;
                    this.C = (byte) 8;
                    objM7 = leg.M0(this, new b7(str, str2, i, (ja3) null, (byte) 10), wu4Var5.a, true, false);
                    if (objM7 != jc3Var) {
                        arrayList5 = arrayList8;
                        arrayList4 = arrayList9;
                        Iterable<l9h> iterable25 = (Iterable) objM7;
                        arrayList10 = new ArrayList(rl2.t0(iterable25, 10));
                        while (r0.hasNext()) {
                            arrayList10.add(new k3b(new Integer(l9hVar8.a), new Integer(l9hVar8.b)));
                        }
                        arrayList = arrayList7;
                        arrayList6 = arrayList10;
                        return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
                    }
                }
                return jc3Var;
            case 7:
                int i7 = this.B;
                ArrayList arrayList16 = this.z;
                ArrayList arrayList17 = this.y;
                str2 = this.x;
                String str10 = this.w;
                d26.N(obj);
                arrayList8 = arrayList16;
                arrayList7 = arrayList17;
                str = str10;
                i = i7;
                objM6 = obj;
                Iterable<l9h> iterable26 = (Iterable) objM6;
                arrayList9 = new ArrayList(rl2.t0(iterable26, 10));
                while (r1.hasNext()) {
                    arrayList9.add(new k3b(new Integer(l9hVar7.a), new Integer(l9hVar7.b)));
                }
                wu4 wu4Var6 = w44Var.c;
                this.w = null;
                this.x = null;
                this.y = arrayList7;
                this.z = arrayList8;
                this.A = arrayList9;
                this.B = i;
                this.C = (byte) 8;
                objM7 = leg.M0(this, new b7(str, str2, i, (ja3) null, (byte) 10), wu4Var6.a, true, false);
                if (objM7 != jc3Var) {
                    arrayList5 = arrayList8;
                    arrayList4 = arrayList9;
                    Iterable<l9h> iterable27 = (Iterable) objM7;
                    arrayList10 = new ArrayList(rl2.t0(iterable27, 10));
                    while (r0.hasNext()) {
                        arrayList10.add(new k3b(new Integer(l9hVar8.a), new Integer(l9hVar8.b)));
                    }
                    arrayList = arrayList7;
                    arrayList6 = arrayList10;
                    return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
                }
                return jc3Var;
            case 8:
                arrayList4 = this.A;
                arrayList5 = this.z;
                ArrayList arrayList18 = this.y;
                d26.N(obj);
                arrayList7 = arrayList18;
                objM7 = obj;
                Iterable<l9h> iterable28 = (Iterable) objM7;
                arrayList10 = new ArrayList(rl2.t0(iterable28, 10));
                while (r0.hasNext()) {
                    arrayList10.add(new k3b(new Integer(l9hVar8.a), new Integer(l9hVar8.b)));
                }
                arrayList = arrayList7;
                arrayList6 = arrayList10;
                return new x6j(z(arrayList, arrayList5), A(arrayList4, arrayList6), z(arrayList), A(arrayList4), z(arrayList5), A(arrayList6));
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
