package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class t8 {
    public static final x7 h = new x7(3, (Integer) null, "crew", "Director");
    public static final x7 i = new x7(5, (Integer) 5, "cast", (String) null);
    public static final Set j;
    public static final Set k;
    public final mv9 a;
    public final wu4 b;
    public final ate c;
    public final w1j d;
    public final k7 e;
    public final l0f f;
    public final ac3 g;

    static {
        s6 s6Var = s6.L;
        s6 s6Var2 = s6.y;
        s6 s6Var3 = s6.z;
        s6 s6Var4 = s6.M;
        s6 s6Var5 = s6.w;
        s6 s6Var6 = s6.x;
        s6 s6Var7 = s6.N;
        s6 s6Var8 = s6.C;
        j = ze0.f1(new s6[]{s6Var, s6Var2, s6Var3, s6Var4, s6Var5, s6Var6, s6Var7, s6Var8});
        k = ze0.f1(new s6[]{s6.K, s6Var4, s6.A, s6.B, s6.D, s6.E, s6Var7, s6Var8});
    }

    public t8(mv9 mv9Var, wu4 wu4Var, ate ateVar, w1j w1jVar, k7 k7Var, l0f l0fVar, ac3 ac3Var) {
        mv9Var.getClass();
        wu4Var.getClass();
        ateVar.getClass();
        w1jVar.getClass();
        k7Var.getClass();
        l0fVar.getClass();
        ac3Var.getClass();
        this.a = mv9Var;
        this.b = wu4Var;
        this.c = ateVar;
        this.d = w1jVar;
        this.e = k7Var;
        this.f = l0fVar;
        this.g = ac3Var;
    }

    public static ArrayList e(s6 s6Var, List list) {
        List list2 = s6Var.q;
        ArrayList arrayList = new ArrayList(rl2.t0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add((ku3) ql2.N0(((Number) it.next()).intValue() - 1, list));
        }
        return arrayList;
    }

    public static ArrayList f(int i2, List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Integer numValueOf = Integer.valueOf(((is4) obj).a);
            Object objV = linkedHashMap.get(numValueOf);
            if (objV == null) {
                objV = cg5.v(linkedHashMap, numValueOf);
            }
            ((List) objV).add(obj);
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            is4 is4Var = (is4) ql2.N0(i2 - 1, (List) it.next());
            if (is4Var != null) {
                arrayList.add(is4Var);
            }
        }
        List<is4> listN1 = ql2.n1(arrayList, v76.y(new k5((byte) 4), new k5((byte) 5)));
        ArrayList arrayList2 = new ArrayList(rl2.t0(listN1, 10));
        for (is4 is4Var2 : listN1) {
            arrayList2.add(new ku3(null, null, is4Var2.c, is4Var2.b));
        }
        return arrayList2;
    }

    public static List g(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((gn3) obj).a.compareTo("1971-01-01") >= 0) {
                arrayList.add(obj);
            }
        }
        return ql2.n1(arrayList, new pk5((byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(x7 x7Var, int i2, la3 la3Var) {
        p8 p8Var;
        if (la3Var instanceof p8) {
            p8Var = (p8) la3Var;
            int i3 = p8Var.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                p8Var.z = i3 - Integer.MIN_VALUE;
            } else {
                p8Var = new p8(this, la3Var);
            }
        } else {
            p8Var = new p8(this, la3Var);
        }
        Object objM0 = p8Var.x;
        int i4 = p8Var.z;
        if (i4 == 0) {
            d26.N(objM0);
            String str = (String) x7Var.b;
            String str2 = (String) x7Var.c;
            Integer num = (Integer) x7Var.d;
            byte b = x7Var.a;
            p8Var.v = x7Var;
            p8Var.w = this;
            p8Var.z = 1;
            objM0 = leg.M0(p8Var, new h7(str, str2, num, i2, b, null, (byte) 1), this.e.a, true, false);
            jc3 jc3Var = jc3.q;
            if (objM0 == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = p8Var.w;
            x7Var = p8Var.v;
            d26.N(objM0);
        }
        byte b2 = x7Var.a;
        this.getClass();
        return f(b2, (List) objM0);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0089 A[PHI: r1 r2 r4
      0x0089: PHI (r1v3 int) = (r1v1 int), (r1v7 int) binds: [B:22:0x00be, B:16:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r2v6 java.lang.Object) = (r2v4 java.lang.Object), (r2v1 java.lang.Object) binds: [B:22:0x00be, B:16:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r4v8 java.util.List) = (r4v5 java.util.List), (r4v10 java.util.List) binds: [B:22:0x00be, B:16:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:30:0x011c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0132  */
    /* JADX WARN: Code duplicated, block: B:36:0x0156  */
    /* JADX WARN: Code duplicated, block: B:37:0x0158  */
    /* JADX WARN: Code duplicated, block: B:40:0x016b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0182  */
    /* JADX WARN: Code duplicated, block: B:45:0x0187  */
    /* JADX WARN: Code duplicated, block: B:48:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:51:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:54:0x0200  */
    /* JADX WARN: Code duplicated, block: B:56:0x0206  */
    /* JADX WARN: Code duplicated, block: B:57:0x0208  */
    /* JADX WARN: Code duplicated, block: B:61:0x0240  */
    /* JADX WARN: Code duplicated, block: B:66:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(int i2, la3 la3Var, String str) {
        o8 o8Var;
        String str2;
        Object objV;
        List list;
        List list2;
        int i3;
        List list3;
        k3b[] k3bVarArr;
        s6 s6Var;
        Object objM0;
        List list4;
        byte b;
        k3b[] k3bVarArr2;
        byte b2;
        HashSet hashSet;
        ArrayList arrayList;
        Iterator it;
        Integer num;
        Integer num2;
        int iIntValue;
        s6 s6Var2;
        byte b3;
        int i4;
        k3b[] k3bVarArr3;
        t8 t8Var;
        List list5;
        k3b[] k3bVarArr4;
        int i5;
        s6 s6Var3;
        Object objM1;
        byte b4;
        List list6;
        k3b[] k3bVarArr5;
        int i6;
        s6 s6Var4;
        Object objM2;
        List list7;
        k3b[] k3bVarArr6;
        byte b5;
        k3b[] k3bVarArr7;
        t8 t8Var2 = this;
        int i7 = i2;
        if (la3Var instanceof o8) {
            o8Var = (o8) la3Var;
            int i8 = o8Var.G;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                o8Var.G = i8 - Integer.MIN_VALUE;
            } else {
                o8Var = new o8(t8Var2, la3Var);
            }
        } else {
            o8Var = new o8(t8Var2, la3Var);
        }
        Object objD = o8Var.E;
        int i9 = o8Var.G;
        String str3 = "";
        k7 k7Var = t8Var2.e;
        byte b6 = 1;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        switch (i9) {
            case 0:
                d26.N(objD);
                str2 = str;
                o8Var.x = str2;
                o8Var.v = i7;
                o8Var.G = 1;
                objV = bf3.v(t8Var2.d.A(i7), o8Var);
                if (objV != jc3Var) {
                    list = (List) objV;
                    o8Var.x = null;
                    o8Var.y = list;
                    o8Var.v = i7;
                    o8Var.G = 2;
                    objD = t8Var2.d(i7, o8Var, str2);
                    if (objD != jc3Var) {
                        list2 = list;
                        i3 = i7;
                        list3 = (List) objD;
                        k3bVarArr = new k3b[6];
                        s6Var = s6.G;
                        o8Var.x = null;
                        o8Var.y = list2;
                        o8Var.z = list3;
                        o8Var.A = k3bVarArr;
                        o8Var.B = k3bVarArr;
                        o8Var.C = s6Var;
                        o8Var.v = i3;
                        o8Var.w = (byte) 0;
                        o8Var.G = 3;
                        objM0 = leg.M0(o8Var, new c7(i3, str3, ja3Var, b6), k7Var.a, true, false);
                        if (objM0 != jc3Var) {
                            list4 = list3;
                            objD = objM0;
                            b = 0;
                            k3bVarArr2 = k3bVarArr;
                            b2 = 2;
                            k3bVarArr[b] = new k3b(s6Var, new Integer(((List) objD).size()));
                            s6 s6Var5 = s6.F;
                            List listG = g(list2);
                            hashSet = new HashSet();
                            arrayList = new ArrayList();
                            for (Object obj : listG) {
                                byte b7 = b6;
                                if (hashSet.add(xcg.x1(7, ((gn3) obj).a))) {
                                    arrayList.add(obj);
                                }
                                b6 = b7;
                            }
                            boolean z = b6;
                            k3bVarArr2[z ? 1 : 0] = new k3b(s6Var5, new Integer(arrayList.size()));
                            s6 s6Var6 = s6.x;
                            it = list4.iterator();
                            if (it.hasNext()) {
                                num = new Integer(((uf8) it.next()).b);
                                while (it.hasNext()) {
                                    num2 = new Integer(((uf8) it.next()).b);
                                    if (num.compareTo(num2) < 0) {
                                        num = num2;
                                    }
                                }
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            k3bVarArr2[2] = new k3b(s6Var6, new Integer(iIntValue));
                            s6Var2 = s6.I;
                            o8Var.x = null;
                            o8Var.y = null;
                            o8Var.z = list4;
                            o8Var.A = k3bVarArr2;
                            o8Var.B = k3bVarArr2;
                            o8Var.C = s6Var2;
                            o8Var.D = t8Var2;
                            o8Var.v = i3;
                            o8Var.w = (byte) 3;
                            o8Var.G = 4;
                            objD = leg.M0(o8Var, new c7(i3, str3, ja3Var, (byte) 6), k7Var.a, z, false);
                            if (objD != jc3Var) {
                                b3 = 3;
                                i4 = i3;
                                k3bVarArr3 = k3bVarArr2;
                                t8Var = t8Var2;
                                list5 = list4;
                                k3bVarArr4 = k3bVarArr3;
                                if (objD != null) {
                                    i5 = 1;
                                } else {
                                    i5 = 0;
                                }
                                t8Var.getClass();
                                k3bVarArr3[b3] = new k3b(s6Var2, new Integer(i5));
                                s6Var3 = s6.J;
                                o8Var.x = null;
                                o8Var.y = null;
                                o8Var.z = list5;
                                o8Var.A = k3bVarArr4;
                                o8Var.B = k3bVarArr4;
                                o8Var.C = s6Var3;
                                o8Var.D = t8Var2;
                                o8Var.v = i4;
                                o8Var.w = (byte) 4;
                                o8Var.G = 5;
                                objM1 = leg.M0(o8Var, new c7(i4, str3, ja3Var, b2), k7Var.a, true, false);
                                if (objM1 != jc3Var) {
                                    b4 = 4;
                                    objD = objM1;
                                    list6 = list5;
                                    k3bVarArr5 = k3bVarArr4;
                                    if (objD != null) {
                                        i6 = 1;
                                    } else {
                                        i6 = 0;
                                    }
                                    t8Var2.getClass();
                                    k3bVarArr5[b4] = new k3b(s6Var3, new Integer(i6));
                                    s6Var4 = s6.H;
                                    o8Var.x = null;
                                    o8Var.y = null;
                                    o8Var.z = list6;
                                    o8Var.A = k3bVarArr4;
                                    o8Var.B = k3bVarArr4;
                                    o8Var.C = s6Var4;
                                    o8Var.D = null;
                                    o8Var.v = i4;
                                    o8Var.w = (byte) 5;
                                    o8Var.G = 6;
                                    objM2 = leg.M0(o8Var, new c7(i4, str3, ja3Var, (byte) 0), k7Var.a, true, false);
                                    if (objM2 != jc3Var) {
                                        list7 = list6;
                                        k3bVarArr6 = k3bVarArr4;
                                        b5 = 5;
                                        objD = objM2;
                                        k3bVarArr7 = k3bVarArr6;
                                        k3bVarArr7[b5] = new k3b(s6Var4, objD);
                                        return new dd3(list7, jk8.S(k3bVarArr6));
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                i7 = o8Var.v;
                String str4 = o8Var.x;
                d26.N(objD);
                objV = objD;
                str2 = str4;
                list = (List) objV;
                o8Var.x = null;
                o8Var.y = list;
                o8Var.v = i7;
                o8Var.G = 2;
                objD = t8Var2.d(i7, o8Var, str2);
                if (objD != jc3Var) {
                    list2 = list;
                    i3 = i7;
                    list3 = (List) objD;
                    k3bVarArr = new k3b[6];
                    s6Var = s6.G;
                    o8Var.x = null;
                    o8Var.y = list2;
                    o8Var.z = list3;
                    o8Var.A = k3bVarArr;
                    o8Var.B = k3bVarArr;
                    o8Var.C = s6Var;
                    o8Var.v = i3;
                    o8Var.w = (byte) 0;
                    o8Var.G = 3;
                    objM0 = leg.M0(o8Var, new c7(i3, str3, ja3Var, b6), k7Var.a, true, false);
                    if (objM0 != jc3Var) {
                        list4 = list3;
                        objD = objM0;
                        b = 0;
                        k3bVarArr2 = k3bVarArr;
                        b2 = 2;
                        k3bVarArr[b] = new k3b(s6Var, new Integer(((List) objD).size()));
                        s6 s6Var7 = s6.F;
                        List listG2 = g(list2);
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        while (r2.hasNext()) {
                            byte b8 = b6;
                            if (hashSet.add(xcg.x1(7, ((gn3) obj).a))) {
                                arrayList.add(obj);
                            }
                            b6 = b8;
                        }
                        boolean z2 = b6;
                        k3bVarArr2[z2 ? 1 : 0] = new k3b(s6Var7, new Integer(arrayList.size()));
                        s6 s6Var8 = s6.x;
                        it = list4.iterator();
                        if (it.hasNext()) {
                            num = null;
                        } else {
                            num = new Integer(((uf8) it.next()).b);
                            while (it.hasNext()) {
                                num2 = new Integer(((uf8) it.next()).b);
                                if (num.compareTo(num2) < 0) {
                                    num = num2;
                                }
                            }
                        }
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        k3bVarArr2[2] = new k3b(s6Var8, new Integer(iIntValue));
                        s6Var2 = s6.I;
                        o8Var.x = null;
                        o8Var.y = null;
                        o8Var.z = list4;
                        o8Var.A = k3bVarArr2;
                        o8Var.B = k3bVarArr2;
                        o8Var.C = s6Var2;
                        o8Var.D = t8Var2;
                        o8Var.v = i3;
                        o8Var.w = (byte) 3;
                        o8Var.G = 4;
                        objD = leg.M0(o8Var, new c7(i3, str3, ja3Var, (byte) 6), k7Var.a, z2, false);
                        if (objD != jc3Var) {
                            b3 = 3;
                            i4 = i3;
                            k3bVarArr3 = k3bVarArr2;
                            t8Var = t8Var2;
                            list5 = list4;
                            k3bVarArr4 = k3bVarArr3;
                            if (objD != null) {
                                i5 = 1;
                            } else {
                                i5 = 0;
                            }
                            t8Var.getClass();
                            k3bVarArr3[b3] = new k3b(s6Var2, new Integer(i5));
                            s6Var3 = s6.J;
                            o8Var.x = null;
                            o8Var.y = null;
                            o8Var.z = list5;
                            o8Var.A = k3bVarArr4;
                            o8Var.B = k3bVarArr4;
                            o8Var.C = s6Var3;
                            o8Var.D = t8Var2;
                            o8Var.v = i4;
                            o8Var.w = (byte) 4;
                            o8Var.G = 5;
                            objM1 = leg.M0(o8Var, new c7(i4, str3, ja3Var, b2), k7Var.a, true, false);
                            if (objM1 != jc3Var) {
                                b4 = 4;
                                objD = objM1;
                                list6 = list5;
                                k3bVarArr5 = k3bVarArr4;
                                if (objD != null) {
                                    i6 = 1;
                                } else {
                                    i6 = 0;
                                }
                                t8Var2.getClass();
                                k3bVarArr5[b4] = new k3b(s6Var3, new Integer(i6));
                                s6Var4 = s6.H;
                                o8Var.x = null;
                                o8Var.y = null;
                                o8Var.z = list6;
                                o8Var.A = k3bVarArr4;
                                o8Var.B = k3bVarArr4;
                                o8Var.C = s6Var4;
                                o8Var.D = null;
                                o8Var.v = i4;
                                o8Var.w = (byte) 5;
                                o8Var.G = 6;
                                objM2 = leg.M0(o8Var, new c7(i4, str3, ja3Var, (byte) 0), k7Var.a, true, false);
                                if (objM2 != jc3Var) {
                                    list7 = list6;
                                    k3bVarArr6 = k3bVarArr4;
                                    b5 = 5;
                                    objD = objM2;
                                    k3bVarArr7 = k3bVarArr6;
                                    k3bVarArr7[b5] = new k3b(s6Var4, objD);
                                    return new dd3(list7, jk8.S(k3bVarArr6));
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                i7 = o8Var.v;
                list = o8Var.y;
                d26.N(objD);
                list2 = list;
                i3 = i7;
                list3 = (List) objD;
                k3bVarArr = new k3b[6];
                s6Var = s6.G;
                o8Var.x = null;
                o8Var.y = list2;
                o8Var.z = list3;
                o8Var.A = k3bVarArr;
                o8Var.B = k3bVarArr;
                o8Var.C = s6Var;
                o8Var.v = i3;
                o8Var.w = (byte) 0;
                o8Var.G = 3;
                objM0 = leg.M0(o8Var, new c7(i3, str3, ja3Var, b6), k7Var.a, true, false);
                if (objM0 != jc3Var) {
                    list4 = list3;
                    objD = objM0;
                    b = 0;
                    k3bVarArr2 = k3bVarArr;
                    b2 = 2;
                    k3bVarArr[b] = new k3b(s6Var, new Integer(((List) objD).size()));
                    s6 s6Var9 = s6.F;
                    List listG3 = g(list2);
                    hashSet = new HashSet();
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        byte b9 = b6;
                        if (hashSet.add(xcg.x1(7, ((gn3) obj).a))) {
                            arrayList.add(obj);
                        }
                        b6 = b9;
                    }
                    boolean z3 = b6;
                    k3bVarArr2[z3 ? 1 : 0] = new k3b(s6Var9, new Integer(arrayList.size()));
                    s6 s6Var10 = s6.x;
                    it = list4.iterator();
                    if (it.hasNext()) {
                        num = null;
                    } else {
                        num = new Integer(((uf8) it.next()).b);
                        while (it.hasNext()) {
                            num2 = new Integer(((uf8) it.next()).b);
                            if (num.compareTo(num2) < 0) {
                                num = num2;
                            }
                        }
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    k3bVarArr2[2] = new k3b(s6Var10, new Integer(iIntValue));
                    s6Var2 = s6.I;
                    o8Var.x = null;
                    o8Var.y = null;
                    o8Var.z = list4;
                    o8Var.A = k3bVarArr2;
                    o8Var.B = k3bVarArr2;
                    o8Var.C = s6Var2;
                    o8Var.D = t8Var2;
                    o8Var.v = i3;
                    o8Var.w = (byte) 3;
                    o8Var.G = 4;
                    objD = leg.M0(o8Var, new c7(i3, str3, ja3Var, (byte) 6), k7Var.a, z3, false);
                    if (objD != jc3Var) {
                        b3 = 3;
                        i4 = i3;
                        k3bVarArr3 = k3bVarArr2;
                        t8Var = t8Var2;
                        list5 = list4;
                        k3bVarArr4 = k3bVarArr3;
                        if (objD != null) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        t8Var.getClass();
                        k3bVarArr3[b3] = new k3b(s6Var2, new Integer(i5));
                        s6Var3 = s6.J;
                        o8Var.x = null;
                        o8Var.y = null;
                        o8Var.z = list5;
                        o8Var.A = k3bVarArr4;
                        o8Var.B = k3bVarArr4;
                        o8Var.C = s6Var3;
                        o8Var.D = t8Var2;
                        o8Var.v = i4;
                        o8Var.w = (byte) 4;
                        o8Var.G = 5;
                        objM1 = leg.M0(o8Var, new c7(i4, str3, ja3Var, b2), k7Var.a, true, false);
                        if (objM1 != jc3Var) {
                            b4 = 4;
                            objD = objM1;
                            list6 = list5;
                            k3bVarArr5 = k3bVarArr4;
                            if (objD != null) {
                                i6 = 1;
                            } else {
                                i6 = 0;
                            }
                            t8Var2.getClass();
                            k3bVarArr5[b4] = new k3b(s6Var3, new Integer(i6));
                            s6Var4 = s6.H;
                            o8Var.x = null;
                            o8Var.y = null;
                            o8Var.z = list6;
                            o8Var.A = k3bVarArr4;
                            o8Var.B = k3bVarArr4;
                            o8Var.C = s6Var4;
                            o8Var.D = null;
                            o8Var.v = i4;
                            o8Var.w = (byte) 5;
                            o8Var.G = 6;
                            objM2 = leg.M0(o8Var, new c7(i4, str3, ja3Var, (byte) 0), k7Var.a, true, false);
                            if (objM2 != jc3Var) {
                                list7 = list6;
                                k3bVarArr6 = k3bVarArr4;
                                b5 = 5;
                                objD = objM2;
                                k3bVarArr7 = k3bVarArr6;
                                k3bVarArr7[b5] = new k3b(s6Var4, objD);
                                return new dd3(list7, jk8.S(k3bVarArr6));
                            }
                        }
                    }
                }
                return jc3Var;
            case 3:
                b = o8Var.w;
                i3 = o8Var.v;
                s6Var = o8Var.C;
                k3bVarArr = o8Var.B;
                k3bVarArr2 = o8Var.A;
                list4 = o8Var.z;
                list2 = o8Var.y;
                d26.N(objD);
                b2 = 2;
                k3bVarArr[b] = new k3b(s6Var, new Integer(((List) objD).size()));
                s6 s6Var11 = s6.F;
                List listG4 = g(list2);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    byte b10 = b6;
                    if (hashSet.add(xcg.x1(7, ((gn3) obj).a))) {
                        arrayList.add(obj);
                    }
                    b6 = b10;
                }
                boolean z4 = b6;
                k3bVarArr2[z4 ? 1 : 0] = new k3b(s6Var11, new Integer(arrayList.size()));
                s6 s6Var12 = s6.x;
                it = list4.iterator();
                if (it.hasNext()) {
                    num = null;
                } else {
                    num = new Integer(((uf8) it.next()).b);
                    while (it.hasNext()) {
                        num2 = new Integer(((uf8) it.next()).b);
                        if (num.compareTo(num2) < 0) {
                            num = num2;
                        }
                    }
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                k3bVarArr2[2] = new k3b(s6Var12, new Integer(iIntValue));
                s6Var2 = s6.I;
                o8Var.x = null;
                o8Var.y = null;
                o8Var.z = list4;
                o8Var.A = k3bVarArr2;
                o8Var.B = k3bVarArr2;
                o8Var.C = s6Var2;
                o8Var.D = t8Var2;
                o8Var.v = i3;
                o8Var.w = (byte) 3;
                o8Var.G = 4;
                objD = leg.M0(o8Var, new c7(i3, str3, ja3Var, (byte) 6), k7Var.a, z4, false);
                if (objD != jc3Var) {
                    b3 = 3;
                    i4 = i3;
                    k3bVarArr3 = k3bVarArr2;
                    t8Var = t8Var2;
                    list5 = list4;
                    k3bVarArr4 = k3bVarArr3;
                    if (objD != null) {
                        i5 = 1;
                    } else {
                        i5 = 0;
                    }
                    t8Var.getClass();
                    k3bVarArr3[b3] = new k3b(s6Var2, new Integer(i5));
                    s6Var3 = s6.J;
                    o8Var.x = null;
                    o8Var.y = null;
                    o8Var.z = list5;
                    o8Var.A = k3bVarArr4;
                    o8Var.B = k3bVarArr4;
                    o8Var.C = s6Var3;
                    o8Var.D = t8Var2;
                    o8Var.v = i4;
                    o8Var.w = (byte) 4;
                    o8Var.G = 5;
                    objM1 = leg.M0(o8Var, new c7(i4, str3, ja3Var, b2), k7Var.a, true, false);
                    if (objM1 != jc3Var) {
                        b4 = 4;
                        objD = objM1;
                        list6 = list5;
                        k3bVarArr5 = k3bVarArr4;
                        if (objD != null) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        t8Var2.getClass();
                        k3bVarArr5[b4] = new k3b(s6Var3, new Integer(i6));
                        s6Var4 = s6.H;
                        o8Var.x = null;
                        o8Var.y = null;
                        o8Var.z = list6;
                        o8Var.A = k3bVarArr4;
                        o8Var.B = k3bVarArr4;
                        o8Var.C = s6Var4;
                        o8Var.D = null;
                        o8Var.v = i4;
                        o8Var.w = (byte) 5;
                        o8Var.G = 6;
                        objM2 = leg.M0(o8Var, new c7(i4, str3, ja3Var, (byte) 0), k7Var.a, true, false);
                        if (objM2 != jc3Var) {
                            list7 = list6;
                            k3bVarArr6 = k3bVarArr4;
                            b5 = 5;
                            objD = objM2;
                            k3bVarArr7 = k3bVarArr6;
                            k3bVarArr7[b5] = new k3b(s6Var4, objD);
                            return new dd3(list7, jk8.S(k3bVarArr6));
                        }
                    }
                }
                return jc3Var;
            case 4:
                b3 = o8Var.w;
                i4 = o8Var.v;
                t8Var = o8Var.D;
                s6Var2 = o8Var.C;
                k3bVarArr3 = o8Var.B;
                k3bVarArr4 = o8Var.A;
                list5 = o8Var.z;
                d26.N(objD);
                b2 = 2;
                if (objD != null) {
                    i5 = 1;
                } else {
                    i5 = 0;
                }
                t8Var.getClass();
                k3bVarArr3[b3] = new k3b(s6Var2, new Integer(i5));
                s6Var3 = s6.J;
                o8Var.x = null;
                o8Var.y = null;
                o8Var.z = list5;
                o8Var.A = k3bVarArr4;
                o8Var.B = k3bVarArr4;
                o8Var.C = s6Var3;
                o8Var.D = t8Var2;
                o8Var.v = i4;
                o8Var.w = (byte) 4;
                o8Var.G = 5;
                objM1 = leg.M0(o8Var, new c7(i4, str3, ja3Var, b2), k7Var.a, true, false);
                if (objM1 != jc3Var) {
                    b4 = 4;
                    objD = objM1;
                    list6 = list5;
                    k3bVarArr5 = k3bVarArr4;
                    if (objD != null) {
                        i6 = 1;
                    } else {
                        i6 = 0;
                    }
                    t8Var2.getClass();
                    k3bVarArr5[b4] = new k3b(s6Var3, new Integer(i6));
                    s6Var4 = s6.H;
                    o8Var.x = null;
                    o8Var.y = null;
                    o8Var.z = list6;
                    o8Var.A = k3bVarArr4;
                    o8Var.B = k3bVarArr4;
                    o8Var.C = s6Var4;
                    o8Var.D = null;
                    o8Var.v = i4;
                    o8Var.w = (byte) 5;
                    o8Var.G = 6;
                    objM2 = leg.M0(o8Var, new c7(i4, str3, ja3Var, (byte) 0), k7Var.a, true, false);
                    if (objM2 != jc3Var) {
                        list7 = list6;
                        k3bVarArr6 = k3bVarArr4;
                        b5 = 5;
                        objD = objM2;
                        k3bVarArr7 = k3bVarArr6;
                        k3bVarArr7[b5] = new k3b(s6Var4, objD);
                        return new dd3(list7, jk8.S(k3bVarArr6));
                    }
                }
                return jc3Var;
            case 5:
                b4 = o8Var.w;
                int i10 = o8Var.v;
                t8 t8Var3 = o8Var.D;
                s6Var3 = o8Var.C;
                k3bVarArr5 = o8Var.B;
                k3b[] k3bVarArr8 = o8Var.A;
                list6 = o8Var.z;
                d26.N(objD);
                i4 = i10;
                t8Var2 = t8Var3;
                k3bVarArr4 = k3bVarArr8;
                if (objD != null) {
                    i6 = 1;
                } else {
                    i6 = 0;
                }
                t8Var2.getClass();
                k3bVarArr5[b4] = new k3b(s6Var3, new Integer(i6));
                s6Var4 = s6.H;
                o8Var.x = null;
                o8Var.y = null;
                o8Var.z = list6;
                o8Var.A = k3bVarArr4;
                o8Var.B = k3bVarArr4;
                o8Var.C = s6Var4;
                o8Var.D = null;
                o8Var.v = i4;
                o8Var.w = (byte) 5;
                o8Var.G = 6;
                objM2 = leg.M0(o8Var, new c7(i4, str3, ja3Var, (byte) 0), k7Var.a, true, false);
                if (objM2 != jc3Var) {
                    list7 = list6;
                    k3bVarArr6 = k3bVarArr4;
                    b5 = 5;
                    objD = objM2;
                    k3bVarArr7 = k3bVarArr6;
                    k3bVarArr7[b5] = new k3b(s6Var4, objD);
                    return new dd3(list7, jk8.S(k3bVarArr6));
                }
                return jc3Var;
            case 6:
                b5 = o8Var.w;
                s6Var4 = o8Var.C;
                k3bVarArr7 = o8Var.B;
                k3bVarArr6 = o8Var.A;
                list7 = o8Var.z;
                d26.N(objD);
                k3bVarArr7[b5] = new k3b(s6Var4, objD);
                return new dd3(list7, jk8.S(k3bVarArr6));
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00de  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:30:0x010a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0123  */
    /* JADX WARN: Code duplicated, block: B:35:0x0131  */
    /* JADX WARN: Code duplicated, block: B:37:0x014a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0153  */
    /* JADX WARN: Code duplicated, block: B:41:0x016d  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x01c5 A[LOOP:1: B:47:0x01ac->B:51:0x01c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:60:0x0206  */
    /* JADX WARN: Code duplicated, block: B:62:0x0210  */
    /* JADX WARN: Code duplicated, block: B:63:0x0215  */
    /* JADX WARN: Code duplicated, block: B:66:0x021b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0264  */
    /* JADX WARN: Code duplicated, block: B:73:0x029e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x021c A[SYNTHETIC] */
    public final Serializable c(int i2, la3 la3Var, String str) {
        r8 r8Var;
        String str2;
        Object objK;
        List list;
        Object objM0;
        String str3;
        Object objM1;
        int iIntValue;
        int i3;
        int i4;
        String str4;
        List<iu9> list2;
        Object objM2;
        String str5;
        Object objM3;
        int iIntValue2;
        Object objM4;
        int i5;
        Iterator it;
        char c;
        Object next;
        sr7 sr7Var;
        int i6;
        k3b[] k3bVarArr;
        int i7;
        s6 s6Var;
        Object objM5;
        byte b;
        k3b[] k3bVarArr2;
        k3b[] k3bVarArr3;
        int i8;
        int i9;
        int i10;
        int i11;
        Integer num;
        int iIntValue3;
        int i12;
        s6 s6Var2;
        byte b2;
        Object objM6;
        k3b[] k3bVarArr4;
        int i13;
        s6 s6Var3;
        int i14;
        k3b[] k3bVarArr5;
        s6 s6Var4;
        k3b[] k3bVarArr6;
        s6 s6Var5;
        byte b3;
        HashSet hashSet;
        ArrayList arrayList;
        int i15 = i2;
        if (la3Var instanceof r8) {
            r8Var = (r8) la3Var;
            int i16 = r8Var.H;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                r8Var.H = i16 - Integer.MIN_VALUE;
            } else {
                r8Var = new r8(this, la3Var);
            }
        } else {
            r8Var = new r8(this, la3Var);
        }
        Object objM7 = r8Var.F;
        int i17 = r8Var.H;
        char c2 = 3;
        int i18 = 2;
        wu4 wu4Var = this.b;
        k7 k7Var = this.e;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        switch (i17) {
            case 0:
                d26.N(objM7);
                str2 = str;
                r8Var.A = str2;
                r8Var.v = i15;
                r8Var.H = 1;
                objK = this.a.k(i15, r8Var);
                if (objK != jc3Var) {
                    list = (List) objK;
                    if (i15 == 1) {
                        r8Var.A = str2;
                        r8Var.B = list;
                        r8Var.v = i15;
                        r8Var.H = i18;
                        objM1 = leg.M0(r8Var, new xc(ja3Var, (byte) 26), wu4Var.a, true, false);
                        if (objM1 != jc3Var) {
                            str3 = str2;
                            objM7 = objM1;
                            iIntValue = ((Number) objM7).intValue();
                            List list3 = list;
                            i3 = i15;
                            i4 = iIntValue;
                            str4 = str3;
                            list2 = list3;
                            if (i3 == 1) {
                                r8Var.A = str4;
                                r8Var.B = list2;
                                r8Var.v = i3;
                                r8Var.w = i4;
                                r8Var.H = 4;
                                objM3 = leg.M0(r8Var, new xc(ja3Var, (byte) 28), wu4Var.a, true, false);
                                if (objM3 != jc3Var) {
                                    str5 = str4;
                                    objM7 = objM3;
                                    iIntValue2 = ((Number) objM7).intValue();
                                    boolean zBooleanValue = ((Boolean) this.f.b.q.getValue()).booleanValue();
                                    r8Var.A = str5;
                                    r8Var.B = list2;
                                    r8Var.v = i3;
                                    r8Var.w = i4;
                                    r8Var.x = iIntValue2;
                                    r8Var.H = 6;
                                    objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue, null), this.c.a, true, false);
                                    if (objM4 != jc3Var) {
                                        int i19 = iIntValue2;
                                        objM7 = objM4;
                                        i5 = i19;
                                        it = ((Iterable) objM7).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                c = c2;
                                                if (!e77.i(((sr7) next).a, "finished")) {
                                                    c2 = c;
                                                }
                                            } else {
                                                c = c2;
                                                next = null;
                                            }
                                        }
                                        sr7Var = (sr7) next;
                                        if (sr7Var != null) {
                                            i6 = sr7Var.b;
                                        } else {
                                            i6 = 0;
                                        }
                                        k3bVarArr = new k3b[7];
                                        k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                                        k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                                        s6 s6Var6 = s6.M;
                                        i7 = 0;
                                        for (iu9 iu9Var : list2) {
                                            num = iu9Var.a;
                                            if (num != null) {
                                                iIntValue3 = num.intValue();
                                            } else {
                                                iIntValue3 = 0;
                                            }
                                            i12 = iu9Var.b;
                                            if (i12 < 1) {
                                                i12 = 1;
                                            }
                                            i7 += iIntValue3 * i12;
                                        }
                                        k3bVarArr[i18] = new k3b(s6Var6, new Integer(i7 + i5));
                                        k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                                        s6Var = s6.y;
                                        r8Var.A = null;
                                        r8Var.B = null;
                                        r8Var.C = k3bVarArr;
                                        r8Var.D = k3bVarArr;
                                        r8Var.E = s6Var;
                                        r8Var.v = i3;
                                        r8Var.w = i4;
                                        r8Var.x = i5;
                                        r8Var.y = i6;
                                        r8Var.z = (byte) 4;
                                        r8Var.H = 7;
                                        objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                                        if (objM5 != jc3Var) {
                                            b = 4;
                                            k3bVarArr2 = k3bVarArr;
                                            k3bVarArr3 = k3bVarArr2;
                                            i8 = i3;
                                            i9 = i4;
                                            i10 = i5;
                                            i11 = i6;
                                            objM7 = objM5;
                                            k3bVarArr3[b] = new k3b(s6Var, objM7);
                                            s6Var2 = s6.z;
                                            r8Var.A = null;
                                            r8Var.B = null;
                                            r8Var.C = k3bVarArr2;
                                            r8Var.D = k3bVarArr2;
                                            r8Var.E = s6Var2;
                                            r8Var.v = i8;
                                            r8Var.w = i9;
                                            r8Var.x = i10;
                                            r8Var.y = i11;
                                            b2 = 5;
                                            r8Var.z = (byte) 5;
                                            r8Var.H = 8;
                                            objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                            if (objM6 != jc3Var) {
                                                k3bVarArr4 = k3bVarArr2;
                                                i13 = i8;
                                                s6Var3 = s6Var2;
                                                i14 = i10;
                                                k3bVarArr5 = k3bVarArr4;
                                                k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                                s6Var4 = s6.A;
                                                r8Var.A = null;
                                                r8Var.B = null;
                                                r8Var.C = k3bVarArr5;
                                                r8Var.D = k3bVarArr5;
                                                r8Var.E = s6Var4;
                                                r8Var.v = i13;
                                                r8Var.w = i9;
                                                r8Var.x = i14;
                                                r8Var.y = i11;
                                                r8Var.z = (byte) 6;
                                                r8Var.H = 9;
                                                objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                                if (objM7 != jc3Var) {
                                                    k3bVarArr6 = k3bVarArr5;
                                                    s6Var5 = s6Var4;
                                                    b3 = 6;
                                                    hashSet = new HashSet();
                                                    arrayList = new ArrayList();
                                                    for (Object obj : (Iterable) objM7) {
                                                        if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                            arrayList.add(obj);
                                                        }
                                                    }
                                                    k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                                    return (Serializable) jk8.S(k3bVarArr6);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                r8Var.A = str4;
                                r8Var.B = list2;
                                r8Var.v = i3;
                                r8Var.w = i4;
                                r8Var.H = 5;
                                objM2 = leg.M0(r8Var, new xc(ja3Var, (byte) 27), wu4Var.a, true, false);
                                if (objM2 != jc3Var) {
                                    str5 = str4;
                                    objM7 = objM2;
                                    iIntValue2 = ((Number) objM7).intValue();
                                    boolean zBooleanValue2 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                                    r8Var.A = str5;
                                    r8Var.B = list2;
                                    r8Var.v = i3;
                                    r8Var.w = i4;
                                    r8Var.x = iIntValue2;
                                    r8Var.H = 6;
                                    objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue2, null), this.c.a, true, false);
                                    if (objM4 != jc3Var) {
                                        int i110 = iIntValue2;
                                        objM7 = objM4;
                                        i5 = i110;
                                        it = ((Iterable) objM7).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                c = c2;
                                                if (!e77.i(((sr7) next).a, "finished")) {
                                                    c2 = c;
                                                }
                                            } else {
                                                c = c2;
                                                next = null;
                                            }
                                        }
                                        sr7Var = (sr7) next;
                                        if (sr7Var != null) {
                                            i6 = sr7Var.b;
                                        } else {
                                            i6 = 0;
                                        }
                                        k3bVarArr = new k3b[7];
                                        k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                                        k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                                        s6 s6Var7 = s6.M;
                                        i7 = 0;
                                        while (r6.hasNext()) {
                                            num = iu9Var.a;
                                            if (num != null) {
                                                iIntValue3 = num.intValue();
                                            } else {
                                                iIntValue3 = 0;
                                            }
                                            i12 = iu9Var.b;
                                            if (i12 < 1) {
                                                i12 = 1;
                                            }
                                            i7 += iIntValue3 * i12;
                                        }
                                        k3bVarArr[i18] = new k3b(s6Var7, new Integer(i7 + i5));
                                        k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                                        s6Var = s6.y;
                                        r8Var.A = null;
                                        r8Var.B = null;
                                        r8Var.C = k3bVarArr;
                                        r8Var.D = k3bVarArr;
                                        r8Var.E = s6Var;
                                        r8Var.v = i3;
                                        r8Var.w = i4;
                                        r8Var.x = i5;
                                        r8Var.y = i6;
                                        r8Var.z = (byte) 4;
                                        r8Var.H = 7;
                                        objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                                        if (objM5 != jc3Var) {
                                            b = 4;
                                            k3bVarArr2 = k3bVarArr;
                                            k3bVarArr3 = k3bVarArr2;
                                            i8 = i3;
                                            i9 = i4;
                                            i10 = i5;
                                            i11 = i6;
                                            objM7 = objM5;
                                            k3bVarArr3[b] = new k3b(s6Var, objM7);
                                            s6Var2 = s6.z;
                                            r8Var.A = null;
                                            r8Var.B = null;
                                            r8Var.C = k3bVarArr2;
                                            r8Var.D = k3bVarArr2;
                                            r8Var.E = s6Var2;
                                            r8Var.v = i8;
                                            r8Var.w = i9;
                                            r8Var.x = i10;
                                            r8Var.y = i11;
                                            b2 = 5;
                                            r8Var.z = (byte) 5;
                                            r8Var.H = 8;
                                            objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                            if (objM6 != jc3Var) {
                                                k3bVarArr4 = k3bVarArr2;
                                                i13 = i8;
                                                s6Var3 = s6Var2;
                                                i14 = i10;
                                                k3bVarArr5 = k3bVarArr4;
                                                k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                                s6Var4 = s6.A;
                                                r8Var.A = null;
                                                r8Var.B = null;
                                                r8Var.C = k3bVarArr5;
                                                r8Var.D = k3bVarArr5;
                                                r8Var.E = s6Var4;
                                                r8Var.v = i13;
                                                r8Var.w = i9;
                                                r8Var.x = i14;
                                                r8Var.y = i11;
                                                r8Var.z = (byte) 6;
                                                r8Var.H = 9;
                                                objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                                if (objM7 != jc3Var) {
                                                    k3bVarArr6 = k3bVarArr5;
                                                    s6Var5 = s6Var4;
                                                    b3 = 6;
                                                    hashSet = new HashSet();
                                                    arrayList = new ArrayList();
                                                    while (r2.hasNext()) {
                                                        if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                            arrayList.add(obj);
                                                        }
                                                    }
                                                    k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                                    return (Serializable) jk8.S(k3bVarArr6);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        r8Var.A = str2;
                        r8Var.B = list;
                        r8Var.v = i15;
                        r8Var.H = 3;
                        objM0 = leg.M0(r8Var, new xc(ja3Var, (byte) 25), wu4Var.a, true, false);
                        if (objM0 != jc3Var) {
                            str3 = str2;
                            objM7 = objM0;
                            iIntValue = ((Number) objM7).intValue();
                            List list4 = list;
                            i3 = i15;
                            i4 = iIntValue;
                            str4 = str3;
                            list2 = list4;
                            if (i3 == 1) {
                                r8Var.A = str4;
                                r8Var.B = list2;
                                r8Var.v = i3;
                                r8Var.w = i4;
                                r8Var.H = 4;
                                objM3 = leg.M0(r8Var, new xc(ja3Var, (byte) 28), wu4Var.a, true, false);
                                if (objM3 != jc3Var) {
                                    str5 = str4;
                                    objM7 = objM3;
                                    iIntValue2 = ((Number) objM7).intValue();
                                    boolean zBooleanValue3 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                                    r8Var.A = str5;
                                    r8Var.B = list2;
                                    r8Var.v = i3;
                                    r8Var.w = i4;
                                    r8Var.x = iIntValue2;
                                    r8Var.H = 6;
                                    objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue3, null), this.c.a, true, false);
                                    if (objM4 != jc3Var) {
                                        int i111 = iIntValue2;
                                        objM7 = objM4;
                                        i5 = i111;
                                        it = ((Iterable) objM7).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                c = c2;
                                                if (!e77.i(((sr7) next).a, "finished")) {
                                                    c2 = c;
                                                }
                                            } else {
                                                c = c2;
                                                next = null;
                                            }
                                        }
                                        sr7Var = (sr7) next;
                                        if (sr7Var != null) {
                                            i6 = sr7Var.b;
                                        } else {
                                            i6 = 0;
                                        }
                                        k3bVarArr = new k3b[7];
                                        k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                                        k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                                        s6 s6Var8 = s6.M;
                                        i7 = 0;
                                        while (r6.hasNext()) {
                                            num = iu9Var.a;
                                            if (num != null) {
                                                iIntValue3 = num.intValue();
                                            } else {
                                                iIntValue3 = 0;
                                            }
                                            i12 = iu9Var.b;
                                            if (i12 < 1) {
                                                i12 = 1;
                                            }
                                            i7 += iIntValue3 * i12;
                                        }
                                        k3bVarArr[i18] = new k3b(s6Var8, new Integer(i7 + i5));
                                        k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                                        s6Var = s6.y;
                                        r8Var.A = null;
                                        r8Var.B = null;
                                        r8Var.C = k3bVarArr;
                                        r8Var.D = k3bVarArr;
                                        r8Var.E = s6Var;
                                        r8Var.v = i3;
                                        r8Var.w = i4;
                                        r8Var.x = i5;
                                        r8Var.y = i6;
                                        r8Var.z = (byte) 4;
                                        r8Var.H = 7;
                                        objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                                        if (objM5 != jc3Var) {
                                            b = 4;
                                            k3bVarArr2 = k3bVarArr;
                                            k3bVarArr3 = k3bVarArr2;
                                            i8 = i3;
                                            i9 = i4;
                                            i10 = i5;
                                            i11 = i6;
                                            objM7 = objM5;
                                            k3bVarArr3[b] = new k3b(s6Var, objM7);
                                            s6Var2 = s6.z;
                                            r8Var.A = null;
                                            r8Var.B = null;
                                            r8Var.C = k3bVarArr2;
                                            r8Var.D = k3bVarArr2;
                                            r8Var.E = s6Var2;
                                            r8Var.v = i8;
                                            r8Var.w = i9;
                                            r8Var.x = i10;
                                            r8Var.y = i11;
                                            b2 = 5;
                                            r8Var.z = (byte) 5;
                                            r8Var.H = 8;
                                            objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                            if (objM6 != jc3Var) {
                                                k3bVarArr4 = k3bVarArr2;
                                                i13 = i8;
                                                s6Var3 = s6Var2;
                                                i14 = i10;
                                                k3bVarArr5 = k3bVarArr4;
                                                k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                                s6Var4 = s6.A;
                                                r8Var.A = null;
                                                r8Var.B = null;
                                                r8Var.C = k3bVarArr5;
                                                r8Var.D = k3bVarArr5;
                                                r8Var.E = s6Var4;
                                                r8Var.v = i13;
                                                r8Var.w = i9;
                                                r8Var.x = i14;
                                                r8Var.y = i11;
                                                r8Var.z = (byte) 6;
                                                r8Var.H = 9;
                                                objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                                if (objM7 != jc3Var) {
                                                    k3bVarArr6 = k3bVarArr5;
                                                    s6Var5 = s6Var4;
                                                    b3 = 6;
                                                    hashSet = new HashSet();
                                                    arrayList = new ArrayList();
                                                    while (r2.hasNext()) {
                                                        if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                            arrayList.add(obj);
                                                        }
                                                    }
                                                    k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                                    return (Serializable) jk8.S(k3bVarArr6);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                r8Var.A = str4;
                                r8Var.B = list2;
                                r8Var.v = i3;
                                r8Var.w = i4;
                                r8Var.H = 5;
                                objM2 = leg.M0(r8Var, new xc(ja3Var, (byte) 27), wu4Var.a, true, false);
                                if (objM2 != jc3Var) {
                                    str5 = str4;
                                    objM7 = objM2;
                                    iIntValue2 = ((Number) objM7).intValue();
                                    boolean zBooleanValue4 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                                    r8Var.A = str5;
                                    r8Var.B = list2;
                                    r8Var.v = i3;
                                    r8Var.w = i4;
                                    r8Var.x = iIntValue2;
                                    r8Var.H = 6;
                                    objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue4, null), this.c.a, true, false);
                                    if (objM4 != jc3Var) {
                                        int i112 = iIntValue2;
                                        objM7 = objM4;
                                        i5 = i112;
                                        it = ((Iterable) objM7).iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                c = c2;
                                                if (!e77.i(((sr7) next).a, "finished")) {
                                                    c2 = c;
                                                }
                                            } else {
                                                c = c2;
                                                next = null;
                                            }
                                        }
                                        sr7Var = (sr7) next;
                                        if (sr7Var != null) {
                                            i6 = sr7Var.b;
                                        } else {
                                            i6 = 0;
                                        }
                                        k3bVarArr = new k3b[7];
                                        k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                                        k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                                        s6 s6Var9 = s6.M;
                                        i7 = 0;
                                        while (r6.hasNext()) {
                                            num = iu9Var.a;
                                            if (num != null) {
                                                iIntValue3 = num.intValue();
                                            } else {
                                                iIntValue3 = 0;
                                            }
                                            i12 = iu9Var.b;
                                            if (i12 < 1) {
                                                i12 = 1;
                                            }
                                            i7 += iIntValue3 * i12;
                                        }
                                        k3bVarArr[i18] = new k3b(s6Var9, new Integer(i7 + i5));
                                        k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                                        s6Var = s6.y;
                                        r8Var.A = null;
                                        r8Var.B = null;
                                        r8Var.C = k3bVarArr;
                                        r8Var.D = k3bVarArr;
                                        r8Var.E = s6Var;
                                        r8Var.v = i3;
                                        r8Var.w = i4;
                                        r8Var.x = i5;
                                        r8Var.y = i6;
                                        r8Var.z = (byte) 4;
                                        r8Var.H = 7;
                                        objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                                        if (objM5 != jc3Var) {
                                            b = 4;
                                            k3bVarArr2 = k3bVarArr;
                                            k3bVarArr3 = k3bVarArr2;
                                            i8 = i3;
                                            i9 = i4;
                                            i10 = i5;
                                            i11 = i6;
                                            objM7 = objM5;
                                            k3bVarArr3[b] = new k3b(s6Var, objM7);
                                            s6Var2 = s6.z;
                                            r8Var.A = null;
                                            r8Var.B = null;
                                            r8Var.C = k3bVarArr2;
                                            r8Var.D = k3bVarArr2;
                                            r8Var.E = s6Var2;
                                            r8Var.v = i8;
                                            r8Var.w = i9;
                                            r8Var.x = i10;
                                            r8Var.y = i11;
                                            b2 = 5;
                                            r8Var.z = (byte) 5;
                                            r8Var.H = 8;
                                            objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                            if (objM6 != jc3Var) {
                                                k3bVarArr4 = k3bVarArr2;
                                                i13 = i8;
                                                s6Var3 = s6Var2;
                                                i14 = i10;
                                                k3bVarArr5 = k3bVarArr4;
                                                k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                                s6Var4 = s6.A;
                                                r8Var.A = null;
                                                r8Var.B = null;
                                                r8Var.C = k3bVarArr5;
                                                r8Var.D = k3bVarArr5;
                                                r8Var.E = s6Var4;
                                                r8Var.v = i13;
                                                r8Var.w = i9;
                                                r8Var.x = i14;
                                                r8Var.y = i11;
                                                r8Var.z = (byte) 6;
                                                r8Var.H = 9;
                                                objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                                if (objM7 != jc3Var) {
                                                    k3bVarArr6 = k3bVarArr5;
                                                    s6Var5 = s6Var4;
                                                    b3 = 6;
                                                    hashSet = new HashSet();
                                                    arrayList = new ArrayList();
                                                    while (r2.hasNext()) {
                                                        if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                            arrayList.add(obj);
                                                        }
                                                    }
                                                    k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                                    return (Serializable) jk8.S(k3bVarArr6);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                i15 = r8Var.v;
                String str6 = r8Var.A;
                d26.N(objM7);
                objK = objM7;
                str2 = str6;
                list = (List) objK;
                if (i15 == 1) {
                    r8Var.A = str2;
                    r8Var.B = list;
                    r8Var.v = i15;
                    r8Var.H = i18;
                    objM1 = leg.M0(r8Var, new xc(ja3Var, (byte) 26), wu4Var.a, true, false);
                    if (objM1 != jc3Var) {
                        str3 = str2;
                        objM7 = objM1;
                        iIntValue = ((Number) objM7).intValue();
                        List list5 = list;
                        i3 = i15;
                        i4 = iIntValue;
                        str4 = str3;
                        list2 = list5;
                        if (i3 == 1) {
                            r8Var.A = str4;
                            r8Var.B = list2;
                            r8Var.v = i3;
                            r8Var.w = i4;
                            r8Var.H = 4;
                            objM3 = leg.M0(r8Var, new xc(ja3Var, (byte) 28), wu4Var.a, true, false);
                            if (objM3 != jc3Var) {
                                str5 = str4;
                                objM7 = objM3;
                                iIntValue2 = ((Number) objM7).intValue();
                                boolean zBooleanValue5 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                                r8Var.A = str5;
                                r8Var.B = list2;
                                r8Var.v = i3;
                                r8Var.w = i4;
                                r8Var.x = iIntValue2;
                                r8Var.H = 6;
                                objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue5, null), this.c.a, true, false);
                                if (objM4 != jc3Var) {
                                    int i113 = iIntValue2;
                                    objM7 = objM4;
                                    i5 = i113;
                                    it = ((Iterable) objM7).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            c = c2;
                                            if (!e77.i(((sr7) next).a, "finished")) {
                                                c2 = c;
                                            }
                                        } else {
                                            c = c2;
                                            next = null;
                                        }
                                    }
                                    sr7Var = (sr7) next;
                                    if (sr7Var != null) {
                                        i6 = sr7Var.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    k3bVarArr = new k3b[7];
                                    k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                                    k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                                    s6 s6Var10 = s6.M;
                                    i7 = 0;
                                    while (r6.hasNext()) {
                                        num = iu9Var.a;
                                        if (num != null) {
                                            iIntValue3 = num.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                        i12 = iu9Var.b;
                                        if (i12 < 1) {
                                            i12 = 1;
                                        }
                                        i7 += iIntValue3 * i12;
                                    }
                                    k3bVarArr[i18] = new k3b(s6Var10, new Integer(i7 + i5));
                                    k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                                    s6Var = s6.y;
                                    r8Var.A = null;
                                    r8Var.B = null;
                                    r8Var.C = k3bVarArr;
                                    r8Var.D = k3bVarArr;
                                    r8Var.E = s6Var;
                                    r8Var.v = i3;
                                    r8Var.w = i4;
                                    r8Var.x = i5;
                                    r8Var.y = i6;
                                    r8Var.z = (byte) 4;
                                    r8Var.H = 7;
                                    objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                                    if (objM5 != jc3Var) {
                                        b = 4;
                                        k3bVarArr2 = k3bVarArr;
                                        k3bVarArr3 = k3bVarArr2;
                                        i8 = i3;
                                        i9 = i4;
                                        i10 = i5;
                                        i11 = i6;
                                        objM7 = objM5;
                                        k3bVarArr3[b] = new k3b(s6Var, objM7);
                                        s6Var2 = s6.z;
                                        r8Var.A = null;
                                        r8Var.B = null;
                                        r8Var.C = k3bVarArr2;
                                        r8Var.D = k3bVarArr2;
                                        r8Var.E = s6Var2;
                                        r8Var.v = i8;
                                        r8Var.w = i9;
                                        r8Var.x = i10;
                                        r8Var.y = i11;
                                        b2 = 5;
                                        r8Var.z = (byte) 5;
                                        r8Var.H = 8;
                                        objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                        if (objM6 != jc3Var) {
                                            k3bVarArr4 = k3bVarArr2;
                                            i13 = i8;
                                            s6Var3 = s6Var2;
                                            i14 = i10;
                                            k3bVarArr5 = k3bVarArr4;
                                            k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                            s6Var4 = s6.A;
                                            r8Var.A = null;
                                            r8Var.B = null;
                                            r8Var.C = k3bVarArr5;
                                            r8Var.D = k3bVarArr5;
                                            r8Var.E = s6Var4;
                                            r8Var.v = i13;
                                            r8Var.w = i9;
                                            r8Var.x = i14;
                                            r8Var.y = i11;
                                            r8Var.z = (byte) 6;
                                            r8Var.H = 9;
                                            objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                            if (objM7 != jc3Var) {
                                                k3bVarArr6 = k3bVarArr5;
                                                s6Var5 = s6Var4;
                                                b3 = 6;
                                                hashSet = new HashSet();
                                                arrayList = new ArrayList();
                                                while (r2.hasNext()) {
                                                    if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                        arrayList.add(obj);
                                                    }
                                                }
                                                k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                                return (Serializable) jk8.S(k3bVarArr6);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            r8Var.A = str4;
                            r8Var.B = list2;
                            r8Var.v = i3;
                            r8Var.w = i4;
                            r8Var.H = 5;
                            objM2 = leg.M0(r8Var, new xc(ja3Var, (byte) 27), wu4Var.a, true, false);
                            if (objM2 != jc3Var) {
                                str5 = str4;
                                objM7 = objM2;
                                iIntValue2 = ((Number) objM7).intValue();
                                boolean zBooleanValue6 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                                r8Var.A = str5;
                                r8Var.B = list2;
                                r8Var.v = i3;
                                r8Var.w = i4;
                                r8Var.x = iIntValue2;
                                r8Var.H = 6;
                                objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue6, null), this.c.a, true, false);
                                if (objM4 != jc3Var) {
                                    int i114 = iIntValue2;
                                    objM7 = objM4;
                                    i5 = i114;
                                    it = ((Iterable) objM7).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            c = c2;
                                            if (!e77.i(((sr7) next).a, "finished")) {
                                                c2 = c;
                                            }
                                        } else {
                                            c = c2;
                                            next = null;
                                        }
                                    }
                                    sr7Var = (sr7) next;
                                    if (sr7Var != null) {
                                        i6 = sr7Var.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    k3bVarArr = new k3b[7];
                                    k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                                    k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                                    s6 s6Var11 = s6.M;
                                    i7 = 0;
                                    while (r6.hasNext()) {
                                        num = iu9Var.a;
                                        if (num != null) {
                                            iIntValue3 = num.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                        i12 = iu9Var.b;
                                        if (i12 < 1) {
                                            i12 = 1;
                                        }
                                        i7 += iIntValue3 * i12;
                                    }
                                    k3bVarArr[i18] = new k3b(s6Var11, new Integer(i7 + i5));
                                    k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                                    s6Var = s6.y;
                                    r8Var.A = null;
                                    r8Var.B = null;
                                    r8Var.C = k3bVarArr;
                                    r8Var.D = k3bVarArr;
                                    r8Var.E = s6Var;
                                    r8Var.v = i3;
                                    r8Var.w = i4;
                                    r8Var.x = i5;
                                    r8Var.y = i6;
                                    r8Var.z = (byte) 4;
                                    r8Var.H = 7;
                                    objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                                    if (objM5 != jc3Var) {
                                        b = 4;
                                        k3bVarArr2 = k3bVarArr;
                                        k3bVarArr3 = k3bVarArr2;
                                        i8 = i3;
                                        i9 = i4;
                                        i10 = i5;
                                        i11 = i6;
                                        objM7 = objM5;
                                        k3bVarArr3[b] = new k3b(s6Var, objM7);
                                        s6Var2 = s6.z;
                                        r8Var.A = null;
                                        r8Var.B = null;
                                        r8Var.C = k3bVarArr2;
                                        r8Var.D = k3bVarArr2;
                                        r8Var.E = s6Var2;
                                        r8Var.v = i8;
                                        r8Var.w = i9;
                                        r8Var.x = i10;
                                        r8Var.y = i11;
                                        b2 = 5;
                                        r8Var.z = (byte) 5;
                                        r8Var.H = 8;
                                        objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                        if (objM6 != jc3Var) {
                                            k3bVarArr4 = k3bVarArr2;
                                            i13 = i8;
                                            s6Var3 = s6Var2;
                                            i14 = i10;
                                            k3bVarArr5 = k3bVarArr4;
                                            k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                            s6Var4 = s6.A;
                                            r8Var.A = null;
                                            r8Var.B = null;
                                            r8Var.C = k3bVarArr5;
                                            r8Var.D = k3bVarArr5;
                                            r8Var.E = s6Var4;
                                            r8Var.v = i13;
                                            r8Var.w = i9;
                                            r8Var.x = i14;
                                            r8Var.y = i11;
                                            r8Var.z = (byte) 6;
                                            r8Var.H = 9;
                                            objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                            if (objM7 != jc3Var) {
                                                k3bVarArr6 = k3bVarArr5;
                                                s6Var5 = s6Var4;
                                                b3 = 6;
                                                hashSet = new HashSet();
                                                arrayList = new ArrayList();
                                                while (r2.hasNext()) {
                                                    if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                        arrayList.add(obj);
                                                    }
                                                }
                                                k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                                return (Serializable) jk8.S(k3bVarArr6);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    r8Var.A = str2;
                    r8Var.B = list;
                    r8Var.v = i15;
                    r8Var.H = 3;
                    objM0 = leg.M0(r8Var, new xc(ja3Var, (byte) 25), wu4Var.a, true, false);
                    if (objM0 != jc3Var) {
                        str3 = str2;
                        objM7 = objM0;
                        iIntValue = ((Number) objM7).intValue();
                        List list6 = list;
                        i3 = i15;
                        i4 = iIntValue;
                        str4 = str3;
                        list2 = list6;
                        if (i3 == 1) {
                            r8Var.A = str4;
                            r8Var.B = list2;
                            r8Var.v = i3;
                            r8Var.w = i4;
                            r8Var.H = 4;
                            objM3 = leg.M0(r8Var, new xc(ja3Var, (byte) 28), wu4Var.a, true, false);
                            if (objM3 != jc3Var) {
                                str5 = str4;
                                objM7 = objM3;
                                iIntValue2 = ((Number) objM7).intValue();
                                boolean zBooleanValue7 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                                r8Var.A = str5;
                                r8Var.B = list2;
                                r8Var.v = i3;
                                r8Var.w = i4;
                                r8Var.x = iIntValue2;
                                r8Var.H = 6;
                                objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue7, null), this.c.a, true, false);
                                if (objM4 != jc3Var) {
                                    int i115 = iIntValue2;
                                    objM7 = objM4;
                                    i5 = i115;
                                    it = ((Iterable) objM7).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            c = c2;
                                            if (!e77.i(((sr7) next).a, "finished")) {
                                                c2 = c;
                                            }
                                        } else {
                                            c = c2;
                                            next = null;
                                        }
                                    }
                                    sr7Var = (sr7) next;
                                    if (sr7Var != null) {
                                        i6 = sr7Var.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    k3bVarArr = new k3b[7];
                                    k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                                    k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                                    s6 s6Var12 = s6.M;
                                    i7 = 0;
                                    while (r6.hasNext()) {
                                        num = iu9Var.a;
                                        if (num != null) {
                                            iIntValue3 = num.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                        i12 = iu9Var.b;
                                        if (i12 < 1) {
                                            i12 = 1;
                                        }
                                        i7 += iIntValue3 * i12;
                                    }
                                    k3bVarArr[i18] = new k3b(s6Var12, new Integer(i7 + i5));
                                    k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                                    s6Var = s6.y;
                                    r8Var.A = null;
                                    r8Var.B = null;
                                    r8Var.C = k3bVarArr;
                                    r8Var.D = k3bVarArr;
                                    r8Var.E = s6Var;
                                    r8Var.v = i3;
                                    r8Var.w = i4;
                                    r8Var.x = i5;
                                    r8Var.y = i6;
                                    r8Var.z = (byte) 4;
                                    r8Var.H = 7;
                                    objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                                    if (objM5 != jc3Var) {
                                        b = 4;
                                        k3bVarArr2 = k3bVarArr;
                                        k3bVarArr3 = k3bVarArr2;
                                        i8 = i3;
                                        i9 = i4;
                                        i10 = i5;
                                        i11 = i6;
                                        objM7 = objM5;
                                        k3bVarArr3[b] = new k3b(s6Var, objM7);
                                        s6Var2 = s6.z;
                                        r8Var.A = null;
                                        r8Var.B = null;
                                        r8Var.C = k3bVarArr2;
                                        r8Var.D = k3bVarArr2;
                                        r8Var.E = s6Var2;
                                        r8Var.v = i8;
                                        r8Var.w = i9;
                                        r8Var.x = i10;
                                        r8Var.y = i11;
                                        b2 = 5;
                                        r8Var.z = (byte) 5;
                                        r8Var.H = 8;
                                        objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                        if (objM6 != jc3Var) {
                                            k3bVarArr4 = k3bVarArr2;
                                            i13 = i8;
                                            s6Var3 = s6Var2;
                                            i14 = i10;
                                            k3bVarArr5 = k3bVarArr4;
                                            k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                            s6Var4 = s6.A;
                                            r8Var.A = null;
                                            r8Var.B = null;
                                            r8Var.C = k3bVarArr5;
                                            r8Var.D = k3bVarArr5;
                                            r8Var.E = s6Var4;
                                            r8Var.v = i13;
                                            r8Var.w = i9;
                                            r8Var.x = i14;
                                            r8Var.y = i11;
                                            r8Var.z = (byte) 6;
                                            r8Var.H = 9;
                                            objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                            if (objM7 != jc3Var) {
                                                k3bVarArr6 = k3bVarArr5;
                                                s6Var5 = s6Var4;
                                                b3 = 6;
                                                hashSet = new HashSet();
                                                arrayList = new ArrayList();
                                                while (r2.hasNext()) {
                                                    if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                        arrayList.add(obj);
                                                    }
                                                }
                                                k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                                return (Serializable) jk8.S(k3bVarArr6);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            r8Var.A = str4;
                            r8Var.B = list2;
                            r8Var.v = i3;
                            r8Var.w = i4;
                            r8Var.H = 5;
                            objM2 = leg.M0(r8Var, new xc(ja3Var, (byte) 27), wu4Var.a, true, false);
                            if (objM2 != jc3Var) {
                                str5 = str4;
                                objM7 = objM2;
                                iIntValue2 = ((Number) objM7).intValue();
                                boolean zBooleanValue8 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                                r8Var.A = str5;
                                r8Var.B = list2;
                                r8Var.v = i3;
                                r8Var.w = i4;
                                r8Var.x = iIntValue2;
                                r8Var.H = 6;
                                objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue8, null), this.c.a, true, false);
                                if (objM4 != jc3Var) {
                                    int i116 = iIntValue2;
                                    objM7 = objM4;
                                    i5 = i116;
                                    it = ((Iterable) objM7).iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            c = c2;
                                            if (!e77.i(((sr7) next).a, "finished")) {
                                                c2 = c;
                                            }
                                        } else {
                                            c = c2;
                                            next = null;
                                        }
                                    }
                                    sr7Var = (sr7) next;
                                    if (sr7Var != null) {
                                        i6 = sr7Var.b;
                                    } else {
                                        i6 = 0;
                                    }
                                    k3bVarArr = new k3b[7];
                                    k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                                    k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                                    s6 s6Var13 = s6.M;
                                    i7 = 0;
                                    while (r6.hasNext()) {
                                        num = iu9Var.a;
                                        if (num != null) {
                                            iIntValue3 = num.intValue();
                                        } else {
                                            iIntValue3 = 0;
                                        }
                                        i12 = iu9Var.b;
                                        if (i12 < 1) {
                                            i12 = 1;
                                        }
                                        i7 += iIntValue3 * i12;
                                    }
                                    k3bVarArr[i18] = new k3b(s6Var13, new Integer(i7 + i5));
                                    k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                                    s6Var = s6.y;
                                    r8Var.A = null;
                                    r8Var.B = null;
                                    r8Var.C = k3bVarArr;
                                    r8Var.D = k3bVarArr;
                                    r8Var.E = s6Var;
                                    r8Var.v = i3;
                                    r8Var.w = i4;
                                    r8Var.x = i5;
                                    r8Var.y = i6;
                                    r8Var.z = (byte) 4;
                                    r8Var.H = 7;
                                    objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                                    if (objM5 != jc3Var) {
                                        b = 4;
                                        k3bVarArr2 = k3bVarArr;
                                        k3bVarArr3 = k3bVarArr2;
                                        i8 = i3;
                                        i9 = i4;
                                        i10 = i5;
                                        i11 = i6;
                                        objM7 = objM5;
                                        k3bVarArr3[b] = new k3b(s6Var, objM7);
                                        s6Var2 = s6.z;
                                        r8Var.A = null;
                                        r8Var.B = null;
                                        r8Var.C = k3bVarArr2;
                                        r8Var.D = k3bVarArr2;
                                        r8Var.E = s6Var2;
                                        r8Var.v = i8;
                                        r8Var.w = i9;
                                        r8Var.x = i10;
                                        r8Var.y = i11;
                                        b2 = 5;
                                        r8Var.z = (byte) 5;
                                        r8Var.H = 8;
                                        objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                        if (objM6 != jc3Var) {
                                            k3bVarArr4 = k3bVarArr2;
                                            i13 = i8;
                                            s6Var3 = s6Var2;
                                            i14 = i10;
                                            k3bVarArr5 = k3bVarArr4;
                                            k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                            s6Var4 = s6.A;
                                            r8Var.A = null;
                                            r8Var.B = null;
                                            r8Var.C = k3bVarArr5;
                                            r8Var.D = k3bVarArr5;
                                            r8Var.E = s6Var4;
                                            r8Var.v = i13;
                                            r8Var.w = i9;
                                            r8Var.x = i14;
                                            r8Var.y = i11;
                                            r8Var.z = (byte) 6;
                                            r8Var.H = 9;
                                            objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                            if (objM7 != jc3Var) {
                                                k3bVarArr6 = k3bVarArr5;
                                                s6Var5 = s6Var4;
                                                b3 = 6;
                                                hashSet = new HashSet();
                                                arrayList = new ArrayList();
                                                while (r2.hasNext()) {
                                                    if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                        arrayList.add(obj);
                                                    }
                                                }
                                                k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                                return (Serializable) jk8.S(k3bVarArr6);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                i15 = r8Var.v;
                list = r8Var.B;
                str3 = r8Var.A;
                d26.N(objM7);
                iIntValue = ((Number) objM7).intValue();
                List list7 = list;
                i3 = i15;
                i4 = iIntValue;
                str4 = str3;
                list2 = list7;
                if (i3 == 1) {
                    r8Var.A = str4;
                    r8Var.B = list2;
                    r8Var.v = i3;
                    r8Var.w = i4;
                    r8Var.H = 4;
                    objM3 = leg.M0(r8Var, new xc(ja3Var, (byte) 28), wu4Var.a, true, false);
                    if (objM3 != jc3Var) {
                        str5 = str4;
                        objM7 = objM3;
                        iIntValue2 = ((Number) objM7).intValue();
                        boolean zBooleanValue9 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                        r8Var.A = str5;
                        r8Var.B = list2;
                        r8Var.v = i3;
                        r8Var.w = i4;
                        r8Var.x = iIntValue2;
                        r8Var.H = 6;
                        objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue9, null), this.c.a, true, false);
                        if (objM4 != jc3Var) {
                            int i117 = iIntValue2;
                            objM7 = objM4;
                            i5 = i117;
                            it = ((Iterable) objM7).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    c = c2;
                                    if (!e77.i(((sr7) next).a, "finished")) {
                                        c2 = c;
                                    }
                                } else {
                                    c = c2;
                                    next = null;
                                }
                            }
                            sr7Var = (sr7) next;
                            if (sr7Var != null) {
                                i6 = sr7Var.b;
                            } else {
                                i6 = 0;
                            }
                            k3bVarArr = new k3b[7];
                            k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                            k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                            s6 s6Var14 = s6.M;
                            i7 = 0;
                            while (r6.hasNext()) {
                                num = iu9Var.a;
                                if (num != null) {
                                    iIntValue3 = num.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                i12 = iu9Var.b;
                                if (i12 < 1) {
                                    i12 = 1;
                                }
                                i7 += iIntValue3 * i12;
                            }
                            k3bVarArr[i18] = new k3b(s6Var14, new Integer(i7 + i5));
                            k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                            s6Var = s6.y;
                            r8Var.A = null;
                            r8Var.B = null;
                            r8Var.C = k3bVarArr;
                            r8Var.D = k3bVarArr;
                            r8Var.E = s6Var;
                            r8Var.v = i3;
                            r8Var.w = i4;
                            r8Var.x = i5;
                            r8Var.y = i6;
                            r8Var.z = (byte) 4;
                            r8Var.H = 7;
                            objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                            if (objM5 != jc3Var) {
                                b = 4;
                                k3bVarArr2 = k3bVarArr;
                                k3bVarArr3 = k3bVarArr2;
                                i8 = i3;
                                i9 = i4;
                                i10 = i5;
                                i11 = i6;
                                objM7 = objM5;
                                k3bVarArr3[b] = new k3b(s6Var, objM7);
                                s6Var2 = s6.z;
                                r8Var.A = null;
                                r8Var.B = null;
                                r8Var.C = k3bVarArr2;
                                r8Var.D = k3bVarArr2;
                                r8Var.E = s6Var2;
                                r8Var.v = i8;
                                r8Var.w = i9;
                                r8Var.x = i10;
                                r8Var.y = i11;
                                b2 = 5;
                                r8Var.z = (byte) 5;
                                r8Var.H = 8;
                                objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                if (objM6 != jc3Var) {
                                    k3bVarArr4 = k3bVarArr2;
                                    i13 = i8;
                                    s6Var3 = s6Var2;
                                    i14 = i10;
                                    k3bVarArr5 = k3bVarArr4;
                                    k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                    s6Var4 = s6.A;
                                    r8Var.A = null;
                                    r8Var.B = null;
                                    r8Var.C = k3bVarArr5;
                                    r8Var.D = k3bVarArr5;
                                    r8Var.E = s6Var4;
                                    r8Var.v = i13;
                                    r8Var.w = i9;
                                    r8Var.x = i14;
                                    r8Var.y = i11;
                                    r8Var.z = (byte) 6;
                                    r8Var.H = 9;
                                    objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                    if (objM7 != jc3Var) {
                                        k3bVarArr6 = k3bVarArr5;
                                        s6Var5 = s6Var4;
                                        b3 = 6;
                                        hashSet = new HashSet();
                                        arrayList = new ArrayList();
                                        while (r2.hasNext()) {
                                            if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                        return (Serializable) jk8.S(k3bVarArr6);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    r8Var.A = str4;
                    r8Var.B = list2;
                    r8Var.v = i3;
                    r8Var.w = i4;
                    r8Var.H = 5;
                    objM2 = leg.M0(r8Var, new xc(ja3Var, (byte) 27), wu4Var.a, true, false);
                    if (objM2 != jc3Var) {
                        str5 = str4;
                        objM7 = objM2;
                        iIntValue2 = ((Number) objM7).intValue();
                        boolean zBooleanValue10 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                        r8Var.A = str5;
                        r8Var.B = list2;
                        r8Var.v = i3;
                        r8Var.w = i4;
                        r8Var.x = iIntValue2;
                        r8Var.H = 6;
                        objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue10, null), this.c.a, true, false);
                        if (objM4 != jc3Var) {
                            int i118 = iIntValue2;
                            objM7 = objM4;
                            i5 = i118;
                            it = ((Iterable) objM7).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    c = c2;
                                    if (!e77.i(((sr7) next).a, "finished")) {
                                        c2 = c;
                                    }
                                } else {
                                    c = c2;
                                    next = null;
                                }
                            }
                            sr7Var = (sr7) next;
                            if (sr7Var != null) {
                                i6 = sr7Var.b;
                            } else {
                                i6 = 0;
                            }
                            k3bVarArr = new k3b[7];
                            k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                            k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                            s6 s6Var15 = s6.M;
                            i7 = 0;
                            while (r6.hasNext()) {
                                num = iu9Var.a;
                                if (num != null) {
                                    iIntValue3 = num.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                i12 = iu9Var.b;
                                if (i12 < 1) {
                                    i12 = 1;
                                }
                                i7 += iIntValue3 * i12;
                            }
                            k3bVarArr[i18] = new k3b(s6Var15, new Integer(i7 + i5));
                            k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                            s6Var = s6.y;
                            r8Var.A = null;
                            r8Var.B = null;
                            r8Var.C = k3bVarArr;
                            r8Var.D = k3bVarArr;
                            r8Var.E = s6Var;
                            r8Var.v = i3;
                            r8Var.w = i4;
                            r8Var.x = i5;
                            r8Var.y = i6;
                            r8Var.z = (byte) 4;
                            r8Var.H = 7;
                            objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                            if (objM5 != jc3Var) {
                                b = 4;
                                k3bVarArr2 = k3bVarArr;
                                k3bVarArr3 = k3bVarArr2;
                                i8 = i3;
                                i9 = i4;
                                i10 = i5;
                                i11 = i6;
                                objM7 = objM5;
                                k3bVarArr3[b] = new k3b(s6Var, objM7);
                                s6Var2 = s6.z;
                                r8Var.A = null;
                                r8Var.B = null;
                                r8Var.C = k3bVarArr2;
                                r8Var.D = k3bVarArr2;
                                r8Var.E = s6Var2;
                                r8Var.v = i8;
                                r8Var.w = i9;
                                r8Var.x = i10;
                                r8Var.y = i11;
                                b2 = 5;
                                r8Var.z = (byte) 5;
                                r8Var.H = 8;
                                objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                if (objM6 != jc3Var) {
                                    k3bVarArr4 = k3bVarArr2;
                                    i13 = i8;
                                    s6Var3 = s6Var2;
                                    i14 = i10;
                                    k3bVarArr5 = k3bVarArr4;
                                    k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                    s6Var4 = s6.A;
                                    r8Var.A = null;
                                    r8Var.B = null;
                                    r8Var.C = k3bVarArr5;
                                    r8Var.D = k3bVarArr5;
                                    r8Var.E = s6Var4;
                                    r8Var.v = i13;
                                    r8Var.w = i9;
                                    r8Var.x = i14;
                                    r8Var.y = i11;
                                    r8Var.z = (byte) 6;
                                    r8Var.H = 9;
                                    objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                    if (objM7 != jc3Var) {
                                        k3bVarArr6 = k3bVarArr5;
                                        s6Var5 = s6Var4;
                                        b3 = 6;
                                        hashSet = new HashSet();
                                        arrayList = new ArrayList();
                                        while (r2.hasNext()) {
                                            if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                        return (Serializable) jk8.S(k3bVarArr6);
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 3:
                i15 = r8Var.v;
                list = r8Var.B;
                str3 = r8Var.A;
                d26.N(objM7);
                iIntValue = ((Number) objM7).intValue();
                List list8 = list;
                i3 = i15;
                i4 = iIntValue;
                str4 = str3;
                list2 = list8;
                if (i3 == 1) {
                    r8Var.A = str4;
                    r8Var.B = list2;
                    r8Var.v = i3;
                    r8Var.w = i4;
                    r8Var.H = 4;
                    objM3 = leg.M0(r8Var, new xc(ja3Var, (byte) 28), wu4Var.a, true, false);
                    if (objM3 != jc3Var) {
                        str5 = str4;
                        objM7 = objM3;
                        iIntValue2 = ((Number) objM7).intValue();
                        boolean zBooleanValue11 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                        r8Var.A = str5;
                        r8Var.B = list2;
                        r8Var.v = i3;
                        r8Var.w = i4;
                        r8Var.x = iIntValue2;
                        r8Var.H = 6;
                        objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue11, null), this.c.a, true, false);
                        if (objM4 != jc3Var) {
                            int i119 = iIntValue2;
                            objM7 = objM4;
                            i5 = i119;
                            it = ((Iterable) objM7).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    c = c2;
                                    if (!e77.i(((sr7) next).a, "finished")) {
                                        c2 = c;
                                    }
                                } else {
                                    c = c2;
                                    next = null;
                                }
                            }
                            sr7Var = (sr7) next;
                            if (sr7Var != null) {
                                i6 = sr7Var.b;
                            } else {
                                i6 = 0;
                            }
                            k3bVarArr = new k3b[7];
                            k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                            k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                            s6 s6Var16 = s6.M;
                            i7 = 0;
                            while (r6.hasNext()) {
                                num = iu9Var.a;
                                if (num != null) {
                                    iIntValue3 = num.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                i12 = iu9Var.b;
                                if (i12 < 1) {
                                    i12 = 1;
                                }
                                i7 += iIntValue3 * i12;
                            }
                            k3bVarArr[i18] = new k3b(s6Var16, new Integer(i7 + i5));
                            k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                            s6Var = s6.y;
                            r8Var.A = null;
                            r8Var.B = null;
                            r8Var.C = k3bVarArr;
                            r8Var.D = k3bVarArr;
                            r8Var.E = s6Var;
                            r8Var.v = i3;
                            r8Var.w = i4;
                            r8Var.x = i5;
                            r8Var.y = i6;
                            r8Var.z = (byte) 4;
                            r8Var.H = 7;
                            objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                            if (objM5 != jc3Var) {
                                b = 4;
                                k3bVarArr2 = k3bVarArr;
                                k3bVarArr3 = k3bVarArr2;
                                i8 = i3;
                                i9 = i4;
                                i10 = i5;
                                i11 = i6;
                                objM7 = objM5;
                                k3bVarArr3[b] = new k3b(s6Var, objM7);
                                s6Var2 = s6.z;
                                r8Var.A = null;
                                r8Var.B = null;
                                r8Var.C = k3bVarArr2;
                                r8Var.D = k3bVarArr2;
                                r8Var.E = s6Var2;
                                r8Var.v = i8;
                                r8Var.w = i9;
                                r8Var.x = i10;
                                r8Var.y = i11;
                                b2 = 5;
                                r8Var.z = (byte) 5;
                                r8Var.H = 8;
                                objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                if (objM6 != jc3Var) {
                                    k3bVarArr4 = k3bVarArr2;
                                    i13 = i8;
                                    s6Var3 = s6Var2;
                                    i14 = i10;
                                    k3bVarArr5 = k3bVarArr4;
                                    k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                    s6Var4 = s6.A;
                                    r8Var.A = null;
                                    r8Var.B = null;
                                    r8Var.C = k3bVarArr5;
                                    r8Var.D = k3bVarArr5;
                                    r8Var.E = s6Var4;
                                    r8Var.v = i13;
                                    r8Var.w = i9;
                                    r8Var.x = i14;
                                    r8Var.y = i11;
                                    r8Var.z = (byte) 6;
                                    r8Var.H = 9;
                                    objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                    if (objM7 != jc3Var) {
                                        k3bVarArr6 = k3bVarArr5;
                                        s6Var5 = s6Var4;
                                        b3 = 6;
                                        hashSet = new HashSet();
                                        arrayList = new ArrayList();
                                        while (r2.hasNext()) {
                                            if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                        return (Serializable) jk8.S(k3bVarArr6);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    r8Var.A = str4;
                    r8Var.B = list2;
                    r8Var.v = i3;
                    r8Var.w = i4;
                    r8Var.H = 5;
                    objM2 = leg.M0(r8Var, new xc(ja3Var, (byte) 27), wu4Var.a, true, false);
                    if (objM2 != jc3Var) {
                        str5 = str4;
                        objM7 = objM2;
                        iIntValue2 = ((Number) objM7).intValue();
                        boolean zBooleanValue12 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                        r8Var.A = str5;
                        r8Var.B = list2;
                        r8Var.v = i3;
                        r8Var.w = i4;
                        r8Var.x = iIntValue2;
                        r8Var.H = 6;
                        objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue12, null), this.c.a, true, false);
                        if (objM4 != jc3Var) {
                            int i1110 = iIntValue2;
                            objM7 = objM4;
                            i5 = i1110;
                            it = ((Iterable) objM7).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    c = c2;
                                    if (!e77.i(((sr7) next).a, "finished")) {
                                        c2 = c;
                                    }
                                } else {
                                    c = c2;
                                    next = null;
                                }
                            }
                            sr7Var = (sr7) next;
                            if (sr7Var != null) {
                                i6 = sr7Var.b;
                            } else {
                                i6 = 0;
                            }
                            k3bVarArr = new k3b[7];
                            k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                            k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                            s6 s6Var17 = s6.M;
                            i7 = 0;
                            while (r6.hasNext()) {
                                num = iu9Var.a;
                                if (num != null) {
                                    iIntValue3 = num.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                i12 = iu9Var.b;
                                if (i12 < 1) {
                                    i12 = 1;
                                }
                                i7 += iIntValue3 * i12;
                            }
                            k3bVarArr[i18] = new k3b(s6Var17, new Integer(i7 + i5));
                            k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                            s6Var = s6.y;
                            r8Var.A = null;
                            r8Var.B = null;
                            r8Var.C = k3bVarArr;
                            r8Var.D = k3bVarArr;
                            r8Var.E = s6Var;
                            r8Var.v = i3;
                            r8Var.w = i4;
                            r8Var.x = i5;
                            r8Var.y = i6;
                            r8Var.z = (byte) 4;
                            r8Var.H = 7;
                            objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                            if (objM5 != jc3Var) {
                                b = 4;
                                k3bVarArr2 = k3bVarArr;
                                k3bVarArr3 = k3bVarArr2;
                                i8 = i3;
                                i9 = i4;
                                i10 = i5;
                                i11 = i6;
                                objM7 = objM5;
                                k3bVarArr3[b] = new k3b(s6Var, objM7);
                                s6Var2 = s6.z;
                                r8Var.A = null;
                                r8Var.B = null;
                                r8Var.C = k3bVarArr2;
                                r8Var.D = k3bVarArr2;
                                r8Var.E = s6Var2;
                                r8Var.v = i8;
                                r8Var.w = i9;
                                r8Var.x = i10;
                                r8Var.y = i11;
                                b2 = 5;
                                r8Var.z = (byte) 5;
                                r8Var.H = 8;
                                objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                                if (objM6 != jc3Var) {
                                    k3bVarArr4 = k3bVarArr2;
                                    i13 = i8;
                                    s6Var3 = s6Var2;
                                    i14 = i10;
                                    k3bVarArr5 = k3bVarArr4;
                                    k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                                    s6Var4 = s6.A;
                                    r8Var.A = null;
                                    r8Var.B = null;
                                    r8Var.C = k3bVarArr5;
                                    r8Var.D = k3bVarArr5;
                                    r8Var.E = s6Var4;
                                    r8Var.v = i13;
                                    r8Var.w = i9;
                                    r8Var.x = i14;
                                    r8Var.y = i11;
                                    r8Var.z = (byte) 6;
                                    r8Var.H = 9;
                                    objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                                    if (objM7 != jc3Var) {
                                        k3bVarArr6 = k3bVarArr5;
                                        s6Var5 = s6Var4;
                                        b3 = 6;
                                        hashSet = new HashSet();
                                        arrayList = new ArrayList();
                                        while (r2.hasNext()) {
                                            if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                        return (Serializable) jk8.S(k3bVarArr6);
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 4:
                i4 = r8Var.w;
                i3 = r8Var.v;
                list2 = r8Var.B;
                str5 = r8Var.A;
                d26.N(objM7);
                i18 = i18;
                iIntValue2 = ((Number) objM7).intValue();
                boolean zBooleanValue13 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                r8Var.A = str5;
                r8Var.B = list2;
                r8Var.v = i3;
                r8Var.w = i4;
                r8Var.x = iIntValue2;
                r8Var.H = 6;
                objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue13, null), this.c.a, true, false);
                if (objM4 != jc3Var) {
                    int i1111 = iIntValue2;
                    objM7 = objM4;
                    i5 = i1111;
                    it = ((Iterable) objM7).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            c = c2;
                            if (!e77.i(((sr7) next).a, "finished")) {
                                c2 = c;
                            }
                        } else {
                            c = c2;
                            next = null;
                        }
                    }
                    sr7Var = (sr7) next;
                    if (sr7Var != null) {
                        i6 = sr7Var.b;
                    } else {
                        i6 = 0;
                    }
                    k3bVarArr = new k3b[7];
                    k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                    k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                    s6 s6Var18 = s6.M;
                    i7 = 0;
                    while (r6.hasNext()) {
                        num = iu9Var.a;
                        if (num != null) {
                            iIntValue3 = num.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        i12 = iu9Var.b;
                        if (i12 < 1) {
                            i12 = 1;
                        }
                        i7 += iIntValue3 * i12;
                    }
                    k3bVarArr[i18] = new k3b(s6Var18, new Integer(i7 + i5));
                    k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                    s6Var = s6.y;
                    r8Var.A = null;
                    r8Var.B = null;
                    r8Var.C = k3bVarArr;
                    r8Var.D = k3bVarArr;
                    r8Var.E = s6Var;
                    r8Var.v = i3;
                    r8Var.w = i4;
                    r8Var.x = i5;
                    r8Var.y = i6;
                    r8Var.z = (byte) 4;
                    r8Var.H = 7;
                    objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                    if (objM5 != jc3Var) {
                        b = 4;
                        k3bVarArr2 = k3bVarArr;
                        k3bVarArr3 = k3bVarArr2;
                        i8 = i3;
                        i9 = i4;
                        i10 = i5;
                        i11 = i6;
                        objM7 = objM5;
                        k3bVarArr3[b] = new k3b(s6Var, objM7);
                        s6Var2 = s6.z;
                        r8Var.A = null;
                        r8Var.B = null;
                        r8Var.C = k3bVarArr2;
                        r8Var.D = k3bVarArr2;
                        r8Var.E = s6Var2;
                        r8Var.v = i8;
                        r8Var.w = i9;
                        r8Var.x = i10;
                        r8Var.y = i11;
                        b2 = 5;
                        r8Var.z = (byte) 5;
                        r8Var.H = 8;
                        objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                        if (objM6 != jc3Var) {
                            k3bVarArr4 = k3bVarArr2;
                            i13 = i8;
                            s6Var3 = s6Var2;
                            i14 = i10;
                            k3bVarArr5 = k3bVarArr4;
                            k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                            s6Var4 = s6.A;
                            r8Var.A = null;
                            r8Var.B = null;
                            r8Var.C = k3bVarArr5;
                            r8Var.D = k3bVarArr5;
                            r8Var.E = s6Var4;
                            r8Var.v = i13;
                            r8Var.w = i9;
                            r8Var.x = i14;
                            r8Var.y = i11;
                            r8Var.z = (byte) 6;
                            r8Var.H = 9;
                            objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                            if (objM7 != jc3Var) {
                                k3bVarArr6 = k3bVarArr5;
                                s6Var5 = s6Var4;
                                b3 = 6;
                                hashSet = new HashSet();
                                arrayList = new ArrayList();
                                while (r2.hasNext()) {
                                    if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                        arrayList.add(obj);
                                    }
                                }
                                k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                return (Serializable) jk8.S(k3bVarArr6);
                            }
                        }
                    }
                }
                return jc3Var;
            case 5:
                i4 = r8Var.w;
                i3 = r8Var.v;
                list2 = r8Var.B;
                str5 = r8Var.A;
                d26.N(objM7);
                i18 = i18;
                iIntValue2 = ((Number) objM7).intValue();
                boolean zBooleanValue14 = ((Boolean) this.f.b.q.getValue()).booleanValue();
                r8Var.A = str5;
                r8Var.B = list2;
                r8Var.v = i3;
                r8Var.w = i4;
                r8Var.x = iIntValue2;
                r8Var.H = 6;
                objM4 = leg.M0(r8Var, new f7(str5, zBooleanValue14, null), this.c.a, true, false);
                if (objM4 != jc3Var) {
                    int i1112 = iIntValue2;
                    objM7 = objM4;
                    i5 = i1112;
                    it = ((Iterable) objM7).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            c = c2;
                            if (!e77.i(((sr7) next).a, "finished")) {
                                c2 = c;
                            }
                        } else {
                            c = c2;
                            next = null;
                        }
                    }
                    sr7Var = (sr7) next;
                    if (sr7Var != null) {
                        i6 = sr7Var.b;
                    } else {
                        i6 = 0;
                    }
                    k3bVarArr = new k3b[7];
                    k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                    k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                    s6 s6Var19 = s6.M;
                    i7 = 0;
                    while (r6.hasNext()) {
                        num = iu9Var.a;
                        if (num != null) {
                            iIntValue3 = num.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        i12 = iu9Var.b;
                        if (i12 < 1) {
                            i12 = 1;
                        }
                        i7 += iIntValue3 * i12;
                    }
                    k3bVarArr[i18] = new k3b(s6Var19, new Integer(i7 + i5));
                    k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                    s6Var = s6.y;
                    r8Var.A = null;
                    r8Var.B = null;
                    r8Var.C = k3bVarArr;
                    r8Var.D = k3bVarArr;
                    r8Var.E = s6Var;
                    r8Var.v = i3;
                    r8Var.w = i4;
                    r8Var.x = i5;
                    r8Var.y = i6;
                    r8Var.z = (byte) 4;
                    r8Var.H = 7;
                    objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                    if (objM5 != jc3Var) {
                        b = 4;
                        k3bVarArr2 = k3bVarArr;
                        k3bVarArr3 = k3bVarArr2;
                        i8 = i3;
                        i9 = i4;
                        i10 = i5;
                        i11 = i6;
                        objM7 = objM5;
                        k3bVarArr3[b] = new k3b(s6Var, objM7);
                        s6Var2 = s6.z;
                        r8Var.A = null;
                        r8Var.B = null;
                        r8Var.C = k3bVarArr2;
                        r8Var.D = k3bVarArr2;
                        r8Var.E = s6Var2;
                        r8Var.v = i8;
                        r8Var.w = i9;
                        r8Var.x = i10;
                        r8Var.y = i11;
                        b2 = 5;
                        r8Var.z = (byte) 5;
                        r8Var.H = 8;
                        objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                        if (objM6 != jc3Var) {
                            k3bVarArr4 = k3bVarArr2;
                            i13 = i8;
                            s6Var3 = s6Var2;
                            i14 = i10;
                            k3bVarArr5 = k3bVarArr4;
                            k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                            s6Var4 = s6.A;
                            r8Var.A = null;
                            r8Var.B = null;
                            r8Var.C = k3bVarArr5;
                            r8Var.D = k3bVarArr5;
                            r8Var.E = s6Var4;
                            r8Var.v = i13;
                            r8Var.w = i9;
                            r8Var.x = i14;
                            r8Var.y = i11;
                            r8Var.z = (byte) 6;
                            r8Var.H = 9;
                            objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                            if (objM7 != jc3Var) {
                                k3bVarArr6 = k3bVarArr5;
                                s6Var5 = s6Var4;
                                b3 = 6;
                                hashSet = new HashSet();
                                arrayList = new ArrayList();
                                while (r2.hasNext()) {
                                    if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                        arrayList.add(obj);
                                    }
                                }
                                k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                                return (Serializable) jk8.S(k3bVarArr6);
                            }
                        }
                    }
                }
                return jc3Var;
            case 6:
                i5 = r8Var.x;
                i4 = r8Var.w;
                i3 = r8Var.v;
                list2 = r8Var.B;
                str5 = r8Var.A;
                d26.N(objM7);
                i18 = i18;
                it = ((Iterable) objM7).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        c = c2;
                        if (!e77.i(((sr7) next).a, "finished")) {
                            c2 = c;
                        }
                    } else {
                        c = c2;
                        next = null;
                    }
                }
                sr7Var = (sr7) next;
                if (sr7Var != null) {
                    i6 = sr7Var.b;
                } else {
                    i6 = 0;
                }
                k3bVarArr = new k3b[7];
                k3bVarArr[0] = new k3b(s6.K, new Integer(list2.size()));
                k3bVarArr[1] = new k3b(s6.L, new Integer(i4));
                s6 s6Var110 = s6.M;
                i7 = 0;
                while (r6.hasNext()) {
                    num = iu9Var.a;
                    if (num != null) {
                        iIntValue3 = num.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    i12 = iu9Var.b;
                    if (i12 < 1) {
                        i12 = 1;
                    }
                    i7 += iIntValue3 * i12;
                }
                k3bVarArr[i18] = new k3b(s6Var110, new Integer(i7 + i5));
                k3bVarArr[c] = new k3b(s6.w, new Integer(i6));
                s6Var = s6.y;
                r8Var.A = null;
                r8Var.B = null;
                r8Var.C = k3bVarArr;
                r8Var.D = k3bVarArr;
                r8Var.E = s6Var;
                r8Var.v = i3;
                r8Var.w = i4;
                r8Var.x = i5;
                r8Var.y = i6;
                r8Var.z = (byte) 4;
                r8Var.H = 7;
                objM5 = leg.M0(r8Var, new c7(str5, i3, ja3Var, (byte) 5), k7Var.a, true, false);
                if (objM5 != jc3Var) {
                    b = 4;
                    k3bVarArr2 = k3bVarArr;
                    k3bVarArr3 = k3bVarArr2;
                    i8 = i3;
                    i9 = i4;
                    i10 = i5;
                    i11 = i6;
                    objM7 = objM5;
                    k3bVarArr3[b] = new k3b(s6Var, objM7);
                    s6Var2 = s6.z;
                    r8Var.A = null;
                    r8Var.B = null;
                    r8Var.C = k3bVarArr2;
                    r8Var.D = k3bVarArr2;
                    r8Var.E = s6Var2;
                    r8Var.v = i8;
                    r8Var.w = i9;
                    r8Var.x = i10;
                    r8Var.y = i11;
                    b2 = 5;
                    r8Var.z = (byte) 5;
                    r8Var.H = 8;
                    objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                    if (objM6 != jc3Var) {
                        k3bVarArr4 = k3bVarArr2;
                        i13 = i8;
                        s6Var3 = s6Var2;
                        i14 = i10;
                        k3bVarArr5 = k3bVarArr4;
                        k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                        s6Var4 = s6.A;
                        r8Var.A = null;
                        r8Var.B = null;
                        r8Var.C = k3bVarArr5;
                        r8Var.D = k3bVarArr5;
                        r8Var.E = s6Var4;
                        r8Var.v = i13;
                        r8Var.w = i9;
                        r8Var.x = i14;
                        r8Var.y = i11;
                        r8Var.z = (byte) 6;
                        r8Var.H = 9;
                        objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                        if (objM7 != jc3Var) {
                            k3bVarArr6 = k3bVarArr5;
                            s6Var5 = s6Var4;
                            b3 = 6;
                            hashSet = new HashSet();
                            arrayList = new ArrayList();
                            while (r2.hasNext()) {
                                if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                    arrayList.add(obj);
                                }
                            }
                            k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                            return (Serializable) jk8.S(k3bVarArr6);
                        }
                    }
                }
                return jc3Var;
            case 7:
                b = r8Var.z;
                i11 = r8Var.y;
                i10 = r8Var.x;
                i9 = r8Var.w;
                i8 = r8Var.v;
                s6Var = r8Var.E;
                k3bVarArr3 = r8Var.D;
                k3bVarArr2 = r8Var.C;
                d26.N(objM7);
                k3bVarArr3[b] = new k3b(s6Var, objM7);
                s6Var2 = s6.z;
                r8Var.A = null;
                r8Var.B = null;
                r8Var.C = k3bVarArr2;
                r8Var.D = k3bVarArr2;
                r8Var.E = s6Var2;
                r8Var.v = i8;
                r8Var.w = i9;
                r8Var.x = i10;
                r8Var.y = i11;
                b2 = 5;
                r8Var.z = (byte) 5;
                r8Var.H = 8;
                objM6 = leg.M0(r8Var, new a7(i8, ja3Var, (byte) 10), k7Var.a, true, false);
                if (objM6 != jc3Var) {
                    k3bVarArr4 = k3bVarArr2;
                    i13 = i8;
                    s6Var3 = s6Var2;
                    i14 = i10;
                    k3bVarArr5 = k3bVarArr4;
                    k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                    s6Var4 = s6.A;
                    r8Var.A = null;
                    r8Var.B = null;
                    r8Var.C = k3bVarArr5;
                    r8Var.D = k3bVarArr5;
                    r8Var.E = s6Var4;
                    r8Var.v = i13;
                    r8Var.w = i9;
                    r8Var.x = i14;
                    r8Var.y = i11;
                    r8Var.z = (byte) 6;
                    r8Var.H = 9;
                    objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                    if (objM7 != jc3Var) {
                        k3bVarArr6 = k3bVarArr5;
                        s6Var5 = s6Var4;
                        b3 = 6;
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        while (r2.hasNext()) {
                            if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                                arrayList.add(obj);
                            }
                        }
                        k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                        return (Serializable) jk8.S(k3bVarArr6);
                    }
                }
                return jc3Var;
            case 8:
                byte b4 = r8Var.z;
                i11 = r8Var.y;
                int i20 = r8Var.x;
                i9 = r8Var.w;
                i13 = r8Var.v;
                s6Var3 = r8Var.E;
                k3bVarArr4 = r8Var.D;
                k3b[] k3bVarArr7 = r8Var.C;
                d26.N(objM7);
                b2 = b4;
                objM6 = objM7;
                i14 = i20;
                k3bVarArr5 = k3bVarArr7;
                k3bVarArr4[b2] = new k3b(s6Var3, objM6);
                s6Var4 = s6.A;
                r8Var.A = null;
                r8Var.B = null;
                r8Var.C = k3bVarArr5;
                r8Var.D = k3bVarArr5;
                r8Var.E = s6Var4;
                r8Var.v = i13;
                r8Var.w = i9;
                r8Var.x = i14;
                r8Var.y = i11;
                r8Var.z = (byte) 6;
                r8Var.H = 9;
                objM7 = leg.M0(r8Var, new a7(i13, ja3Var, (byte) 13), k7Var.a, true, false);
                if (objM7 != jc3Var) {
                    k3bVarArr6 = k3bVarArr5;
                    s6Var5 = s6Var4;
                    b3 = 6;
                    hashSet = new HashSet();
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                            arrayList.add(obj);
                        }
                    }
                    k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                    return (Serializable) jk8.S(k3bVarArr6);
                }
                return jc3Var;
            case 9:
                b3 = r8Var.z;
                s6Var5 = r8Var.E;
                k3bVarArr5 = r8Var.D;
                k3bVarArr6 = r8Var.C;
                d26.N(objM7);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (hashSet.add(new Integer(((Number) obj).intValue() / 10))) {
                        arrayList.add(obj);
                    }
                }
                k3bVarArr5[b3] = new k3b(s6Var5, new Integer(arrayList.size()));
                return (Serializable) jk8.S(k3bVarArr6);
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable d(int i2, la3 la3Var, String str) {
        s8 s8Var;
        if (la3Var instanceof s8) {
            s8Var = (s8) la3Var;
            int i3 = s8Var.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                s8Var.x = i3 - Integer.MIN_VALUE;
            } else {
                s8Var = new s8(this, la3Var);
            }
        } else {
            s8Var = new s8(this, la3Var);
        }
        Object objM0 = s8Var.v;
        int i4 = s8Var.x;
        if (i4 == 0) {
            d26.N(objM0);
            boolean zBooleanValue = ((Boolean) this.f.b.q.getValue()).booleanValue();
            s8Var.x = 1;
            objM0 = leg.M0(s8Var, new e7(zBooleanValue, str, i2, (ja3) null), this.e.a, true, false);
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
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objM0) {
            uf8 uf8Var = (uf8) obj;
            if (uf8Var.c * 10 >= uf8Var.b) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
