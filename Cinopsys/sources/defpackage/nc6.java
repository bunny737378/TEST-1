package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nc6 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc6(Integer num, Double d, String str, String str2, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.A = num;
        this.B = d;
        this.y = str;
        this.C = str2;
        this.z = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((nc6) v(ja3Var, bjdVar)).x(woiVar);
            case 1:
                ((nc6) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 2:
                return ((nc6) v(ja3Var, bjdVar)).x(woiVar);
            default:
                return ((nc6) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        Object obj4 = this.A;
        switch (b) {
            case 0:
                nc6 nc6Var = new nc6(this.y, (List) obj4, this.z, (sc6) obj3, (wh9) obj2, ja3Var, (byte) 0);
                nc6Var.x = obj;
                return nc6Var;
            case 1:
                int i = this.z;
                nc6 nc6Var2 = new nc6((Integer) obj4, (Double) obj3, this.y, (String) obj2, i, ja3Var);
                nc6Var2.x = obj;
                return nc6Var2;
            case 2:
                nc6 nc6Var3 = new nc6(this.y, (List) obj4, (utg) obj3, this.z, (String) obj2, ja3Var);
                nc6Var3.x = obj;
                return nc6Var3;
            default:
                nc6 nc6Var4 = new nc6(this.y, (deb) obj4, this.z, (String) obj3, (String) obj2, ja3Var, (byte) 3);
                nc6Var4.x = obj;
                return nc6Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        Object obj4 = this.A;
        String str = this.y;
        int i = 1;
        int i2 = this.z;
        bjd bjdVar = (bjd) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0(str);
                try {
                    Iterator it = ((List) obj4).iterator();
                    int i3 = 1;
                    while (it.hasNext()) {
                        jjdVarF0.A(i3, (String) it.next());
                        i3++;
                    }
                    hi2 hi2Var = ((sc6) obj3).c;
                    jjdVarF0.A(i2 + 1, ((wh9) obj2).name());
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                d26.N(obj);
                jjd jjdVarF1 = bjdVar.f0("\n        UPDATE seasons SET\n            user_rating = ?,\n            user_rating_precise = ?,\n            rated_at = ?\n        WHERE show_backend_id = ? AND season_number = ?\n        ");
                try {
                    Integer num = (Integer) obj4;
                    if (num == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.e(1, num.intValue());
                    }
                    Double d = (Double) obj3;
                    if (d == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.h(d.doubleValue(), 2);
                    }
                    if (str == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str);
                    }
                    jjdVarF1.A(4, (String) obj2);
                    jjdVarF1.e(5, i2);
                    jjdVarF1.Z();
                    return woi.a;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                jjd jjdVarF2 = bjdVar.f0(str);
                try {
                    int i4 = 1;
                    for (wh9 wh9Var : (List) obj4) {
                        hi2 hi2Var2 = ((utg) obj3).c;
                        jjdVarF2.A(i4, hi2.j(wh9Var));
                        i4++;
                    }
                    jjdVarF2.A(i2 + 1, (String) obj2);
                    return lra.l(jjdVarF2, jjdVarF2.Z() ? (int) jjdVarF2.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF2.close();
                    throw th;
                }
            default:
                d26.N(obj);
                jjd jjdVarF3 = bjdVar.f0(str);
                try {
                    Iterator it2 = ((deb) obj4).iterator();
                    while (it2.hasNext()) {
                        jjdVarF3.e(i, ((Number) it2.next()).intValue());
                        i++;
                    }
                    jjdVarF3.A(i2 + 1, (String) obj3);
                    jjdVarF3.A(i2 + 2, (String) obj2);
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList2.add(new Integer((int) jjdVarF3.getLong(0)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF3.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nc6(String str, Collection collection, int i, Object obj, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.A = collection;
        this.z = i;
        this.B = obj;
        this.C = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc6(String str, List list, utg utgVar, int i, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.y = str;
        this.A = list;
        this.B = utgVar;
        this.z = i;
        this.C = str2;
    }
}
