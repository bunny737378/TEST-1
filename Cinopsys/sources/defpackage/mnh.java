package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class mnh implements b67 {
    public static final mnh a = new mnh();

    /* JADX WARN: Code duplicated, block: B:80:0x0172  */
    /* JADX WARN: Code duplicated, block: B:82:0x017b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    @Override // defpackage.b67
    public final Object a(ezc ezcVar, ja3 ja3Var) {
        String str;
        kv6 kv6VarA;
        int i;
        ol8 ol8VarD;
        Object obj;
        int i2;
        kv6 kv6Var = (kv6) ezcVar.e;
        wsf wsfVar = (wsf) ezcVar.f;
        Object obj2 = kv6Var.b;
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        s74 s74Var = wsfVar.a;
        j74 j74Var = s74Var instanceof j74 ? (j74) s74Var : null;
        Integer num = j74Var != null ? new Integer(j74Var.a) : null;
        if (str2 == null || num == null || ((Boolean) leg.p0(kv6Var, rpe.e)).booleanValue()) {
            return ezcVar.d((la3) ja3Var);
        }
        s74 s74Var2 = wsfVar.b;
        j74 j74Var2 = s74Var2 instanceof j74 ? (j74) s74Var2 : null;
        int i3 = j74Var2 != null ? j74Var2.a : 0;
        fzc fzcVarC = nsf.a(kv6Var.a).c();
        int[] iArr = fjh.a;
        int iIntValue = num.intValue();
        boolean z = kv6Var.n == vnd.q;
        if (iIntValue > 0 && !edg.w0(str2, ".svg", false) && (ol8VarD = fjh.b.d(str2)) != null) {
            String str3 = (String) ((ml8) ol8VarD.a()).get(1);
            String str4 = (String) ((ml8) ol8VarD.a()).get(2);
            String str5 = (String) ((ml8) ol8VarD.a()).get(3);
            Integer numG0 = edg.G0(10, xcg.f1(str4, "w"));
            int iIntValue2 = numG0 != null ? numG0.intValue() : Integer.MAX_VALUE;
            if (z && i3 > 0) {
                if (iIntValue2 <= 500) {
                    int i4 = i3 * 75;
                    int i5 = iIntValue * 100;
                    if (i3 * 60 <= i5 && i5 <= i4) {
                        i2 = (i3 << 1) / 3;
                    }
                    iIntValue = Math.max(iIntValue, i2);
                }
                i2 = (i3 << 4) / 9;
                iIntValue = Math.max(iIntValue, i2);
            }
            if (iIntValue > 0) {
                int[] iArr2 = fjh.a;
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < 8; i6++) {
                    int i7 = iArr2[i6];
                    if (iIntValue <= i7 && i7 < iIntValue2) {
                        arrayList.add(Integer.valueOf(i7));
                    }
                }
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj3 = arrayList.get(i8);
                    i8++;
                    arrayList2.add(str3 + "w" + ((Number) obj3).intValue() + str5);
                }
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayListG1 = ql2.g1(arrayList2, str2);
                    int size2 = arrayListG1.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size2) {
                            obj = null;
                            break;
                        }
                        Object obj4 = arrayListG1.get(i9);
                        i9++;
                        String str6 = (String) obj4;
                        str6.getClass();
                        if ((fzcVarC != null ? fzcVarC.b(new hj9(str6, np4.q)) : null) != null) {
                            obj = obj4;
                            break;
                        }
                    }
                    str = (String) obj;
                    if (str == null) {
                        str = (String) ql2.K0(arrayList2);
                    }
                }
            }
            if (e77.i(str, str2)) {
                return ezcVar.d((la3) ja3Var);
            }
            hv6 hv6VarA = kv6.a(kv6Var);
            hv6VarA.c = str;
            kv6VarA = hv6VarA.a();
            i = ezcVar.c;
            if (i > 0) {
                ezcVar.a(kv6VarA, (b67) ezcVar.b.get(i - 1));
            }
            return ezc.b(ezcVar, 0, kv6VarA, 5).d((la3) ja3Var);
        }
        str = str2;
        if (e77.i(str, str2)) {
            return ezcVar.d((la3) ja3Var);
        }
        hv6 hv6VarA2 = kv6.a(kv6Var);
        hv6VarA2.c = str;
        kv6VarA = hv6VarA2.a();
        i = ezcVar.c;
        if (i > 0) {
            ezcVar.a(kv6VarA, (b67) ezcVar.b.get(i - 1));
        }
        return ezc.b(ezcVar, 0, kv6VarA, 5).d((la3) ja3Var);
    }
}
