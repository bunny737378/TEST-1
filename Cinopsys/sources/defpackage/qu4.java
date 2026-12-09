package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class qu4 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public Object D;
    public final /* synthetic */ byte w = 2;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu4(Integer num, Double d, String str, boolean z, String str2, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = num;
        this.D = d;
        this.A = str;
        this.x = z;
        this.B = str2;
        this.z = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((qu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 1:
                return ((qu4) v((ja3) obj2, (Integer) obj)).x(woiVar);
            case 2:
                ((qu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            default:
                return ((qu4) v((ja3) obj2, (bjd) obj)).x(woiVar);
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
                qu4 qu4Var = new qu4((String) obj4, this.x, (String) obj3, (String) obj2, (List) this.D, this.z, ja3Var);
                qu4Var.y = obj;
                return qu4Var;
            case 1:
                qu4 qu4Var2 = new qu4((xx8) obj4, (cze) obj3, (g79) obj2, this.z, (ax8) this.D, ja3Var);
                qu4Var2.y = obj;
                return qu4Var2;
            case 2:
                qu4 qu4Var3 = new qu4((Integer) obj2, (Double) this.D, (String) obj4, this.x, (String) obj3, this.z, ja3Var);
                qu4Var3.y = obj;
                return qu4Var3;
            default:
                qu4 qu4Var4 = new qu4((String) obj4, this.z, (String) obj3, (String) obj2, ja3Var);
                qu4Var4.y = obj;
                return qu4Var4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v12, types: [jjd] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.AutoCloseable] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Integer num;
        Object objQ;
        byte b = this.w;
        ?? r1 = "call to 'resume' before 'invoke' with coroutine";
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        Object obj2 = this.C;
        Object obj3 = this.B;
        int iIntValue = this.z;
        Object obj4 = this.A;
        switch (b) {
            case 0:
                boolean z = this.x;
                bjd bjdVar = (bjd) this.y;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0((String) obj4);
                long j = z ? 1L : 0L;
                try {
                    jjdVarF0.e(1, j);
                    String str = (String) obj3;
                    if (str == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.A(2, str);
                    }
                    jjdVarF0.A(3, (String) obj2);
                    Iterator it = ((List) this.D).iterator();
                    int i = 4;
                    while (it.hasNext()) {
                        jjdVarF0.A(i, (String) it.next());
                        i++;
                    }
                    jjdVarF0.e(iIntValue + 4, j);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                cze czeVar = (cze) obj3;
                g79 g79Var = (g79) obj2;
                Integer num2 = (Integer) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ate ateVar = ((xx8) obj4).h;
                    String str2 = czeVar.b;
                    zs8 zs8Var = g79Var.g;
                    if (zs8Var != null && (num = zs8Var.b) != null) {
                        iIntValue = num.intValue();
                    }
                    Integer num3 = new Integer(iIntValue);
                    String str3 = g79Var.a;
                    if (str3 == null || xcg.X0(str3)) {
                        str3 = null;
                    }
                    Integer num4 = g79Var.b;
                    String str4 = g79Var.c;
                    if (str4 == null || xcg.X0(str4)) {
                        str4 = null;
                    }
                    String str5 = g79Var.e;
                    if (str5 == null || xcg.X0(str5)) {
                        str5 = null;
                    }
                    Set set = rl9.c;
                    gu3 gu3Var = gu3.a;
                    long jB = rl9.b(gu3.A(), ((ax8) this.D).a, czeVar.b);
                    this.y = null;
                    this.x = true;
                    if (ate.V(ateVar, str2, num3, str3, num4, num2, str4, str5, null, jB, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 2:
                bjd bjdVar2 = (bjd) this.y;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE seasons SET user_rating = ?, user_rating_precise = ?, rated_at = ?, rating_remote_confirmed = ? WHERE show_backend_id = ? AND season_number = ?");
                try {
                    Integer num5 = (Integer) obj2;
                    if (num5 == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.e(1, num5.intValue());
                    }
                    Double d = (Double) this.D;
                    if (d == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.h(d.doubleValue(), 2);
                    }
                    String str6 = (String) obj4;
                    if (str6 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.A(3, str6);
                    }
                    jjdVarF1.e(4, this.x ? 1L : 0L);
                    jjdVarF1.A(5, (String) obj3);
                    jjdVarF1.e(6, iIntValue);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            default:
                bjd bjdVar3 = (bjd) this.y;
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        jjd jjdVarF2 = bjdVar3.f0("\n        UPDATE smart_lists SET privacy = ?, rank = ?, updated_at = ?\n        WHERE backend_id = ?\n        ");
                        jjdVarF2.A(1, (String) obj4);
                        jjdVarF2.e(2, iIntValue);
                        jjdVarF2.A(3, (String) obj3);
                        jjdVarF2.A(4, (String) obj2);
                        jjdVarF2.Z();
                        this.y = null;
                        this.D = jjdVarF2;
                        this.x = true;
                        objQ = e9e.q(bjdVar3);
                        r1 = jjdVarF2;
                        if (objQ == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jjd jjdVar = (jjd) this.D;
                        d26.N(obj);
                        objQ = obj;
                        r1 = jjdVar;
                    }
                    return lra.l(r1, ((Number) objQ).intValue());
                } catch (Throwable th) {
                    r1.close();
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu4(xx8 xx8Var, cze czeVar, g79 g79Var, int i, ax8 ax8Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = xx8Var;
        this.B = czeVar;
        this.C = g79Var;
        this.z = i;
        this.D = ax8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu4(String str, int i, String str2, String str3, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = str;
        this.z = i;
        this.B = str2;
        this.C = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu4(String str, boolean z, String str2, String str3, List list, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = str;
        this.x = z;
        this.B = str2;
        this.C = str3;
        this.D = list;
        this.z = i;
    }
}
